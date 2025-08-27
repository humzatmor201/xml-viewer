//Clase genérica tag para encapsular a todas las tags en un solo tipo por herencia.
//El único atributo que comparten todos es el de tipoTag para identificar a cada una.

export class Tag {
    tipoTag!: string;

    constructor(tipoTag: string){
        //Validación sencilla de contenido de atributos
        //Cada atributo tiene un operador ternario que verifica si el valor que recibe del backend es nulo o no
        //Si es así, le asigna una cadena genérica "Información no disponible"
        this.tipoTag = tipoTag === null ? this.tipoTag = "Información no disponible" : tipoTag;
    }
}
