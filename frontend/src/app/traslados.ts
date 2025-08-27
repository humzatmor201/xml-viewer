import { Tag } from "./tag";

export class Traslados extends Tag{
    base!: string;
    importe!: string;
    impuesto!: string;
    tasaOCuota!: string;
    tipoFactor!: string;

    constructor(json: any){
    
        super(json.tipoTag);
        this.base = json.base === null ? "Información no disponible" : "$" + json.base;
        this.importe = json.importe === null ? "Información no disponible" : "$" + json.importe;
        this.impuesto = json.impuesto === null ? "Información no disponible" : json.impuesto;
        this.tasaOCuota = json.tasaOCuota === null ? "Información no disponible" : json.tasaOCuota + "%";
        this.tipoFactor = json.tipoFactor === null ? "Información no disponible" : json.tipoFactor;
    }
}
