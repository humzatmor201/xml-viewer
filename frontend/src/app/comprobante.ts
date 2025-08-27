import { Tag } from "./tag";

export class Comprobante extends Tag{
    certificado!: string;
    condPago!: string;
    exportacion!: string;
    fecha!: string;
    folio!: string;
    formaPago!: string;
    lugarExpedicion!: string;
    metodoPago!: string;
    moneda!: string;
    noCertificado!: string;
    sello!: string;
    serie!: string;
    subTotal!: string;
    tipoComp!: string;
    total!: string;
    version!:string;

    constructor(json: any){
        //Validación sencilla de contenido de atributos
        //Cada atributo tiene un operador ternario que verifica si el valor que recibe del backend es nulo o no
        //Si es así, le asigna una cadena genérica "Información no disponible"
    super(json.tipoTag);
    this.certificado = json.certificado === null ? "Información no disponible" : json.certificado;
    this.condPago = json.condPago === null ? "Información no disponible" : json.condPago;
    this.exportacion = json.exportacion === null ? "Información no disponible" : json.exportacion;
    this.fecha = json.fecha === null ? "Información no disponible" : json.fecha;
    this.folio = json.folio === null ? "Información no disponible" : json.folio;
    this.formaPago = json.formaPago === null ? "Información no disponible" : json.formaPago;
    this.lugarExpedicion = json.lugarExpedicion === null ? "Información no disponible" : json.lugarExpedicion;
    this.metodoPago = json.metodoPago === null ? "Información no disponible" : json.metodoPago;
    this.moneda = json.moneda === null ? "Información no disponible" : json.moneda;
    this.noCertificado = json.noCertificado === null ? "Información no disponible" : json.noCertificado;
    this.sello = json.sello === null ? "Información no disponible" : json.sello;
    this.serie = json.serie === null ? "Información no disponible" : json.serie;
    this.subTotal = json.subTotal === null ? "Información no disponible" : "$" + json.subTotal;
    this.tipoComp = json.tipoComp === null ? "Información no disponible" : json.tipoComp;
    this.total = json.total === null ? "Información no disponible" : "$" + json.total;
    this.version = json.version === null ? "Información no disponible" : json.version;
    }
}
