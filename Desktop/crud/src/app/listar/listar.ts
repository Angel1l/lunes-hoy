import { Component } from '@angular/core';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatTableModule} from '@angular/material/table';
import { RouterModule } from '@angular/router';

@Component({
  selector: 'app-listar',
  imports: [MatCardModule, 
    MatButtonModule, 
    MatTableModule,
    RouterModule
  ],
  templateUrl: './listar.html',
  styleUrl: './listar.scss'
})
export class Listar {
  Editar(){

  }
  Eliminar(){
    
  }

}
