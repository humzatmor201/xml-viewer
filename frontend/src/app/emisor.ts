import { Tag } from "./tag";

export class Emisor extends Tag{
    rfc!: string;
    nombre!: string;
    regimenFiscal!: string;

    constructor(json: any){
        //Validación sencilla de contenido de atributos
        //Cada atributo tiene un operador ternario que verifica si el valor que recibe del backend es nulo o no
        //Si es así, le asigna una cadena genérica "Información no disponible"

    super(json.tipoTag);
    this.nombre = json.nombre === null ? "Información no disponible" : json.nombre;
    this.rfc = json.rfc === null ? "Información no disponible" : json.rfc;
    this.regimenFiscal = json.regimenFiscal === null ? "Información no disponible" : json.regimenFiscal;
    }
}
