import { Component, Input, signal } from '@angular/core';
import { MatIconModule } from '@angular/material/icon';
import { MatListModule } from '@angular/material/list';
export type MenuItem={
  icon: string;
  label: string;
  route: string;
}

@Component({
  selector: 'app-menu',
  imports: [MatListModule, MatIconModule],
  templateUrl: './menu.html',
  styleUrl: './menu.scss'
})
export class Menu {
  sideNavCollapsed = signal(false);
  @Input() set collapsed(val:boolean){
    this.sideNavCollapsed.set(val)
  }
  menuItems= signal<MenuItem[]>([
    {
    icon: 'dashboard',
    label: 'Dashboard',
    route: 'dashboard'
  },
  {
     icon: 'video_library',
    label: 'Dashboard',
    route: 'dashboard'
  }
  ])
 
}
