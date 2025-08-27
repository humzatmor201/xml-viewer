import { Complemento } from "./complemento";
import { Comprobante } from "./comprobante";
import { Concepto } from "./concepto";
import { Emisor } from "./emisor";
import { Receptor } from "./receptor";
import { Traslados } from "./traslados";

export class Xml {
    nombreArchivo!: string;
    tags: any[] = [];
    comprobante!: Comprobante;
    complemento!: Complemento;
    concepto!: Concepto;
    emisor!: Emisor;
    receptor!: Receptor;
    traslados!: Traslados;

    constructor(nombreArchivo: string,
                tags: any[])
    {   
        this.nombreArchivo = nombreArchivo;

        for(var tag of tags){
                if(tag.includes("Comprobante")){
                    this.tags.push(new Comprobante(JSON.parse(tag)));
                }
                else if(tag.includes("Complemento")){
                    this.tags.push(new Complemento(JSON.parse(tag)));
                }
                else if(tag.includes("Concepto")){
                    this.tags.push(new Concepto(JSON.parse(tag)));
                }
                else if(tag.includes("Emisor")){
                    this.tags.push(new Emisor(JSON.parse(tag)));
                }
                else if(tag.includes("Receptor")){
                    this.tags.push(new Receptor(JSON.parse(tag)));
                }
                else if(tag.includes("Traslados")){
                    this.tags.push(new Traslados(JSON.parse(tag)));
                }
            }

    }
}
