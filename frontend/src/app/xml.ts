import { Complemento } from "./complemento";
import { Comprobante } from "./comprobante";
import { Concepto } from "./concepto";
import { Emisor } from "./emisor";
import { Receptor } from "./receptor";
import { Traslados } from "./traslados";

//Clase que instancia al XML como objeto, con sus atributos siendo las tags y características del mismo, como el nombre
export class Xml {
    nombreArchivo!: string;
    tags: any[] = [];
    comprobante!: Comprobante;
    complemento!: Complemento;
    concepto!: Concepto;
    emisor!: Emisor;
    receptor!: Receptor;
    traslados!: Traslados;

    //Constructor que recorre el array "tags" e instancia las clases correspondientes según el contenido que encuentre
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
