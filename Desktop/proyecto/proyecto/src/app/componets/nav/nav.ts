import { Component } from '@angular/core';
import { MatToolbarModule} from '@angular/material/toolbar'
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule} from '@angular/material/button';
import { MatMenuModule } from '@angular/material/menu';
import { RouterLink, Routes } from '@angular/router';
import { Ejercicio1 } from '../../ejercicio1/ejercicio1';
import { Ejercicio2 } from '../../ejercicio2/ejercicio2';

const routes:Routes=[
  {path:'', component:Ejercicio1},
  { path:"/ejercicio2", component:Ejercicio2}
]

@Component({
  selector: 'app-nav',
  imports: [
    MatToolbarModule,
    MatIconModule,
    MatButtonModule,
    MatMenuModule,
    RouterLink,
],
  templateUrl: './nav.html',
  styleUrl: './nav.scss'
})
export class Nav {
  menu1=[
    "ejercicio1",
    "ejercicio2"
  ]
  
  menu2 =[
    {nombre:"Ejercicio1", link: "/"},
    {nombre:"Ejercicio2", link: "/ejercicio2"}
  ]
  submenu=[
    "submenu",
    "submenu2",
    "submenu3",
  ]
}
