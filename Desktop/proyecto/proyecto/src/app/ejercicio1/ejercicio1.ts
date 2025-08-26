import { Component } from '@angular/core';
import { MatRadioModule } from '@angular/material/radio';
import { MatCardModule } from '@angular/material/card';
import { MatButtonModule } from '@angular/material/button';
import { MatTooltip } from '@angular/material/tooltip';
import { MatMenuModule } from "@angular/material/menu";
import { MatCheckboxModule, MatCheckbox } from '@angular/material/checkbox';
import { MatDrawer, MatDrawerContainer } from '@angular/material/sidenav';

import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInput, MatInputModule } from '@angular/material/input';
import { MatIconModule } from '@angular/material/icon';


@Component({
  selector: 'app-ejercicio1',
  imports: [MatRadioModule,
    MatCardModule,
    MatButtonModule,
    MatTooltip,
    MatMenuModule,
    MatButtonModule,
    MatCheckbox,
    MatDrawerContainer, 
    MatDrawer,
    MatFormFieldModule,
    MatInputModule,
    MatIconModule
  ],
  templateUrl: './ejercicio1.html',
  styleUrl: './ejercicio1.scss'
})
export class Ejercicio1 {

}
