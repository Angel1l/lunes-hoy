import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-busqueda',
  imports: [FormsModule],
  templateUrl: './busqueda.html',
  styleUrl: './busqueda.scss'
})
export class Busqueda {
  busqueda= signal("")

}
