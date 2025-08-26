import { Component } from '@angular/core';
import { Nav } from '../componets/nav/nav';
import { Footer } from '../componets/footer/footer';
import { RouterOutlet } from '@angular/router';

@Component({
  selector: 'app-admin',
  imports: [Nav, Footer, RouterOutlet],
  templateUrl: './admin.html',
  styleUrl: './admin.scss'
})
export class Admin {
  

}
