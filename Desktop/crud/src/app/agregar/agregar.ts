import { Component } from '@angular/core';
import { MatCard } from "@angular/material/card";
import { MatCardModule } from '@angular/material/card';
import { MatInputModule } from '@angular/material/input';
import { MatCheckboxModule } from '@angular/material/checkbox';
import { MatButtonModule } from '@angular/material/button';
import { RouterLink } from '@angular/router';

@Component({
  selector: 'app-agregar',
  imports: [MatCard, MatInputModule, MatCardModule, MatCheckboxModule, MatButtonModule, RouterLink],
  templateUrl: './agregar.html',
  styleUrl: './agregar.scss'
})
export class Agregar {
  close(){

  }
}
