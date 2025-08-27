import { Tag } from "./tag";

export class Complemento extends Tag{
    fechaTimbrado!: string;
    noCertSAT!: string;
    rfcprovCert!: string;
    selloCFD!: string;
    selloSAT!: string;
    uuid!: string;
    version!: string;

    constructor(json: any){
        //Validación sencilla de contenido de atributos
        //Cada atributo tiene un operador ternario que verifica si el valor que recibe del backend es nulo o no
        //Si es así, le asigna una cadena genérica "Información no disponible"
        super(json.tipoTag);
        this.tipoTag = json.tipoTag === null ? "Información no disponible" : json.tipoTag;
        this.fechaTimbrado = json.fechaTimbrado === null ? "Información no disponible" : json.fechaTimbrado;
        this.noCertSAT = json.noCertSAT === null ? "Información no disponible" : json.noCertSAT;
        this.rfcprovCert = json.rfcprovCert === null ? "Información no disponible" : json.rfcprovCert;
        this.selloCFD = json.selloCFD === null ? "Información no disponible" : json.selloCFD;
        this.selloSAT = json.selloSAT === null ? "Información no disponible" : json.selloSAT;
        this.uuid = json.uuid === null ? "Información no disponible" : json.uuid;
        this.version = json.version === null ? "Información no disponible" : json.version;
    }
}
