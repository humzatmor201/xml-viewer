import { Component, inject, ElementRef, OnChanges, ChangeDetectionStrategy } from '@angular/core';
import { ServiceTag } from '../service-tags';
import { Xml } from '../xml';
import { jsPDF } from 'jspdf';
import { autoTable } from 'jspdf-autotable';

@Component({
  selector: 'app-tags-lista',
  imports: [],
  templateUrl: './tags-lista.html',
  styleUrl: './tags-lista.css'
})
export class TagsLista {
  xmls: any[] = [];
  fileName!: string;

  private tagServicio = inject(ServiceTag);

  ngOnInit(){}

  private obtenerTags(): void{
    this.tagServicio.obtenerTagsLista().subscribe({
      next: (datos) => {
        this.xmls.push(new Xml(this.fileName, this.format2Json(JSON.stringify(datos).slice(1, -1).split("},{"))));
      },
      error: (error) => {
        console.error(error);
      }
    });
  }

  private format2Json(string2format: string[]): string[]{
        var stringJsonFormated: string[] = [];
        for(var str of string2format){
            if(str.startsWith("{") && !str.endsWith("}")){
                stringJsonFormated.push(str.concat("}"));
            }
            else if(!str.startsWith("{") && str.endsWith("}")){
                stringJsonFormated.push("{".concat(str));
            }
            else if(!str.startsWith("{") && !str.endsWith("}")){
                stringJsonFormated.push("{".concat(str,"}"));
            }
        }
        return stringJsonFormated;
  }

  extraerNombreArchivo(event: any): void {
    const file: File = event.target.files[0];
    if (file) {
      this.fileName = file.name;
      this.tagServicio.enviarNombreArchivo(this.fileName).subscribe(
        data => {data = this.obtenerTags()}
      );
    }
  }

  generarPdf(idx: number): void{
    const pdf = new jsPDF('p', 'pt', 'letter');
    var y = 25;
    pdf.setFontSize(14);
    pdf.text(this.xmls[idx].nombreArchivo.slice(0, -4), 30, y);
    for(var tag of this.xmls[idx].tags){
      if(tag.tipoTag === "Comprobante"){
        autoTable(pdf, {
        head: [[tag.tipoTag, ""]],
        body: [
               ["Condiciones de pago", tag.condPago],
               ["Exportación", tag.exportacion],
               ["Fecha y hora", tag.fecha],
               ["Folio", tag.folio],
               ["Forma de pago", tag.formaPago],
               ["Lugar de expedición", tag.lugarExpedicion],
               ["Método de pago", tag.metodoPago],
               ["Moneda", tag.moneda],
               ["No. de certificado", tag.noCertificado],
               ["SubTotal", tag.subTotal],
               ["Tipo de comprobante", tag.tipoComp],
               ["Total", tag.total],
               ["Versión", tag.version]
        ],
      });
      }
      else if(tag.tipoTag === "Complemento"){
        autoTable(pdf, {
          head: [[tag.tipoTag, ""]],
          body:[
                ["Fecha y hora de timbrado", tag.fechaTimbrado],
                ["No. de cert. SAT", tag.noCertSAT],
                ["RFC Prov. Cert.", tag.rfcprovCert],
                ["UUID", tag.uuid],
                ["Versión", tag.version]
        ],
        });
      }
      else if(tag.tipoTag === "Concepto"){
        autoTable(pdf, {
          head: [[tag.tipoTag, ""]],
          body: [
                 ["Cantidad", tag.cantidad],
                 ["Clave Prod. Serv.", tag.claveProdServ],
                 ["Clave Unidad", tag.claveUnidad],
                 ["Descripción", tag.descripcion],
                 ["Importe", tag.importe],
                 ["No. de ID", tag.noID],
                 ["Objeto imp.", tag.objetoImp],
                 ["Valor unitario", tag.valorUnitario],
                 ["Unidad", tag.unidad]
                ],
        })
      }
      else if(tag.tipoTag === "Emisor"){
        autoTable(pdf, {
          head: [[tag.tipoTag, ""]],
          body: [
                 ["RFC", tag.rfc],
                 ["Nombre", tag.nombre],
                 ["Régimen fiscal", tag.regimenFiscal]
                ],
        });
      }
      else if(tag.tipoTag === "Receptor"){
        autoTable(pdf, {
          head: [[tag.tipoTag, ""]],
          body: [
                 ["RFC", tag.rfc],
                 ["Nombre", tag.nombre],
                 ["Régimen fiscal", tag.regimenFiscal],
                 ["Uso de CFDI", tag.usoCFDI],
                 ["Domicilio fiscal", tag.domicilioFiscal]
                ],
        });
      }
      else if(tag.tipoTag === "Traslados"){
        autoTable(pdf, {
          head: [[tag.tipoTag, ""]],
          body: [
                 ["Base", tag.base],
                 ["Importe", tag.importe],
                 ["Impuesto", tag.impuesto],
                 ["Tasa o cuota", tag.tasaOCuota],
                 ["Tipo de factor", tag.tipoFactor]
                ],
        });
      }
    }
    pdf.save(this.xmls[idx].nombreArchivo.slice(0, -4) + '.pdf');
  }

  eliminarFactura(idx: number): void{
    this.xmls.splice(idx, 1);
  }

  colapsarContenido(idx: number): void{
    const details = document.getElementById("detalles-" + idx.toString()) as HTMLDetailsElement;
    details.open = !details.open;
  }
}

