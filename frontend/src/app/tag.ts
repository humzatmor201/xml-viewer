export class Tag {
    tipoTag!: string;

    constructor(tipoTag: string){
        this.tipoTag = tipoTag === null ? this.tipoTag = "Información no disponible" : tipoTag;
    }
}
