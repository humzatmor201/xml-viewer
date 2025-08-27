import { Tag } from "./tag";

export class Emisor extends Tag{
    rfc!: string;
    nombre!: string;
    regimenFiscal!: string;

    constructor(json: any){

    super(json.tipoTag);
    this.nombre = json.nombre === null ? "Información no disponible" : json.nombre;
    this.rfc = json.rfc === null ? "Información no disponible" : json.rfc;
    this.regimenFiscal = json.regimenFiscal === null ? "Información no disponible" : json.regimenFiscal;
    }
}
