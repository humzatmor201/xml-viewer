import { Tag } from "./tag";

export class Concepto extends Tag{
    cantidad!: string;
    claveProdServ!: string;
    claveUnidad!: string;
    descripcion!: string;
    importe!: string;
    noID!: string;
    objetoImp!: string;
    valorUnitario!: string;
    unidad!: string;

    constructor(json: any){
        //Validación sencilla de contenido de atributos
        //Cada atributo tiene un operador ternario que verifica si el valor que recibe del backend es nulo o no
        //Si es así, le asigna una cadena genérica "Información no disponible"
        
        super(json.tipoTag);
        this.cantidad = json.cantidad === null ? "Información no disponible" : json.cantidad;
        this.claveProdServ = json.claveProdServ === null ? "Información no disponible" : json.claveProdServ;
        this.claveUnidad = json.claveUnidad === null ? "Información no disponible" : json.claveUnidad;
        this.descripcion = json.descripcion === null ? "Información no disponible" : json.descripcion;
        this.importe = json.importe === null ? "Información no disponible" : "$" + json.importe;
        this.noID = json.noID === null ? "Información no disponible" : json.noID;
        this.objetoImp = json.objetoImp === null ? "Información no disponible" : json.objetoImp;
        this.valorUnitario = json.valorUnitario === null ? "Información no disponible" : "$" + json.valorUnitario;
        this.unidad = json.unidad === null ? "Información no disponible" : json.unidad;
    }
}
