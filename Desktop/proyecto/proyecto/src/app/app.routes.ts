import { Routes } from '@angular/router';
import { Ejercicio2 } from './ejercicio2/ejercicio2';
import { Ejercicio1 } from './ejercicio1/ejercicio1';

export const routes: Routes = [
    {
        path: "",
        component: Ejercicio1
    },
    {
        path:"ejercicio2",
        component: Ejercicio2
    }
];
