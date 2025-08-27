import { Tag } from "./tag";

export class Traslados extends Tag{
    base!: string;
    importe!: string;
    impuesto!: string;
    tasaOCuota!: string;
    tipoFactor!: string;

    constructor(json: any){
        //Validación sencilla de contenido de atributos
        //Cada atributo tiene un operador ternario que verifica si el valor que recibe del backend es nulo o no
        //Si es así, le asigna una cadena genérica "Información no disponible"
    
        super(json.tipoTag);
        this.base = json.base === null ? "Información no disponible" : "$" + json.base;
        this.importe = json.importe === null ? "Información no disponible" : "$" + json.importe;
        this.impuesto = json.impuesto === null ? "Información no disponible" : json.impuesto;
        this.tasaOCuota = json.tasaOCuota === null ? "Información no disponible" : json.tasaOCuota + "%";
        this.tipoFactor = json.tipoFactor === null ? "Información no disponible" : json.tipoFactor;
    }
}
