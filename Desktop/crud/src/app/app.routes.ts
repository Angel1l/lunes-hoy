import { Routes } from '@angular/router';
import { Listar } from './listar/listar';
import { Agregar } from './agregar/agregar';

export const routes: Routes = [
    {
        path:"",
        component:Listar
    },
    {
        path:"agregar",
        component:Agregar
    }
];
