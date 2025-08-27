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

  //Método que le hace un procesamiento previo a información recibida del observable de endpoint GET de obtenerTagsLista():
  //Se suscribe a obtenerTagsLista() para ejecutarse en cuanto este reciba información del backend
  //Este recibe la información en formato JSON pero como un string puro:

  //.split("},{") separa cada instancia de clase con regex "},{" (secuencia que se repite cada vez que termina e inicia un JSON) en un array,
  //pero con el JSON incompleto, ya que .split separa los elementos pero elimina los caracteres que se introdujeron.

  //.slice(1, -1) elimina los caracteres "[]" al inicio y final de la cadena JSON, ya que estos quedan separados en un elemento del array
  //al inicio y al final, respectivamente.

  //JSON.stringify() es un método estático que, justamente, convierte a string las entidades JSON para darle un tratamiento más adecuado

  //format2Json() le devuelve el formato JSON a cada instancia para que puedan ser manipuladas por el proyecto

  //Finalmente, instancia una clase Xml y añade el resultado al array "xmls"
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

  //Este método le da un formato adecuado a los JSON ya separados por los métodos .split() y .slice() para un mejor tratamiento
  private format2Json(string2format: string[]): string[]{
        var stringJsonFormated: string[] = [];
        for(var str of string2format){
            //Caso 1: Empieza con { pero no acaba con } (primer JSON de la estructura)
            if(str.startsWith("{") && !str.endsWith("}")){
                stringJsonFormated.push(str.concat("}"));
            }
            //Caso 2: No empieza ni termina con {} (JSON centrales)
            else if(!str.startsWith("{") && str.endsWith("}")){
                stringJsonFormated.push("{".concat(str));
            }
            //Caso 3: No empieza con { pero sí acaba con } (último JSON de la estructura)
            else if(!str.startsWith("{") && !str.endsWith("}")){
                stringJsonFormated.push("{".concat(str,"}"));
            }
        }
        return stringJsonFormated;
  }

  //Método ligado a tag "input" de HTML que recibe el archivo y separa su información en un array
  //Al solo estar interesados en el nombre, se extrae únicamente el elemento 0 del array
  extraerNombreArchivo(event: any): void {
    const file: File = event.target.files[0];

    //Si el archivo existe, extraer el nombre y enviarlo mediante el método del endpoint
    if (file) {
      this.fileName = file.name;
      this.tagServicio.enviarNombreArchivo(this.fileName).subscribe(
        data => {data = this.obtenerTags()}
      );
    }
  }

  //Métodos ligados a botones HTML

  //Método que utiliza librería jsPDF para generar un PDF con la información del XML en una tabla
  //el cual está ligado a un botón HTML usado para exportar la información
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

  //Método ligado a botón HTML que elimina el elemento específico tanto del frontend como del array "xmls"
  eliminarFactura(idx: number): void{
    this.xmls.splice(idx, 1);
  }

  //Método ligado a botón HTML para expandir y colapsar contenido en vista
  //Este extrae el ID dinámico de cada elemento y, conforme a lo que reciba,
  //estará ligado a tal o cual elemento de "xmls"
  //y simplemente invertirá el atributo de .open de la tag de HTML
  colapsarContenido(idx: number): void{
    const details = document.getElementById("detalles-" + idx.toString()) as HTMLDetailsElement;
    details.open = !details.open;
  }
}

