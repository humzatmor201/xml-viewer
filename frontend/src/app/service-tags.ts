import { HttpClient } from '@angular/common/http';
import { inject, Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ServiceTag {

  private urlBase = "http://localhost:8080/visualizador-xml/tags";
  private clienteHttp = inject(HttpClient);


  obtenerTagsLista(): Observable<any>{
    return this.clienteHttp.get<any>(this.urlBase);
  }

  enviarNombreArchivo(nombreArchivo: string): Observable<any> {
    return this.clienteHttp.post(this.urlBase, {nombreArchivo: nombreArchivo} );
  }
}


