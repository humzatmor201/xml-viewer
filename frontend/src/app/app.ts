import { Component } from '@angular/core';
import { TagsLista } from './tags-lista/tags-lista';

@Component({
  selector: 'app-root',
  imports: [TagsLista],
  templateUrl: './app.html',
  styleUrl: './app.css'
})
export class App {
  protected title = 'visualizador-xml';
}
