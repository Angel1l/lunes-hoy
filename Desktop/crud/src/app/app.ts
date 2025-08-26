import { Component, computed, DOCUMENT, effect, signal, inject } from '@angular/core';
import { RouterOutlet } from '@angular/router';
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatButtonModule } from "@angular/material/button";
import { MatIconModule } from '@angular/material/icon';
import { MatSidenavModule } from '@angular/material/sidenav';
import { Menu } from "./componets/menu/menu";


@Component({
  selector: 'app-root',
  imports: [RouterOutlet,
    MatToolbarModule,
    MatButtonModule,
    MatIconModule,
    MatSidenavModule, Menu],
  templateUrl: './app.html',
  styleUrl: './app.scss'
})
export class App {
collapsed = signal(false)
sidenavwidth =computed(
()=>this.collapsed()?'65':'250px'
)
isDarkMode =signal(false)

private _document= inject(DOCUMENT)
constructor(){
  effect(()=>{
    this._document.body.classList.toggle('dark', this.isDarkMode())
  })
}
}
