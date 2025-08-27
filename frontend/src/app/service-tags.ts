import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ServiceTag {

  //URL de donde el frontend podrá recibir requests
  private urlBase = "http://localhost:8080/visualizador-xml/tags";
  private clienteHttp = inject(HttpClient);

  //Endpoint GET que recibirá la lista de tags en JSON del backend
  obtenerTagsLista(): Observable<any>{
    return this.clienteHttp.get<any>(this.urlBase);
  }

  //Endpoint que enviará el nombre del archivo
  enviarNombreArchivo(nombreArchivo: string): Observable<any> {
    return this.clienteHttp.post(this.urlBase, {nombreArchivo: nombreArchivo} );
  }
}


