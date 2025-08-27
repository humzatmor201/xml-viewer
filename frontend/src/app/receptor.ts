import { Emisor } from "./emisor";
import { Tag } from "./tag";

export class Receptor extends Tag{
    rfc!: string;
    nombre!: string;
    regimenFiscal!: string;
    usoCFDI!: string;
    domicilioFiscal!: string;

    constructor(json: any){
        //Validación sencilla de contenido de atributos
        //Cada atributo tiene un operador ternario que verifica si el valor que recibe del backend es nulo o no
        //Si es así, le asigna una cadena genérica "Información no disponible"
    
    super(json.tipoTag);
    this.rfc = json.rfc === null ? "Información no disponible" : json.rfc;
    this.nombre = json.nombre === null ? "Información no disponible" : json.nombre;
    this.usoCFDI = json.usoCFDI === null ? "Información no disponible" : json.usoCFDI;
    this.regimenFiscal = json.regimenFiscal === null ? "Información no disponible" : json.regimenFiscal;
    this.domicilioFiscal = json.domicilioFiscal === null ? "Información no disponible" : json.domicilioFiscal;
    }
}
