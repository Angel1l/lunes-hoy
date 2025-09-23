import { HttpClient, HttpClientModule } from '@angular/common/http';
import { Component, signal, inject, afterNextRender } from '@angular/core';
import { CommonModule } from '@angular/common';
import { firstValueFrom } from 'rxjs';

type Usuario = {
  email: string;
  name: {
    first: string;
    last: string;
  };
  picture: {
    large: string;
    medium: string;
  };
};

@Component({
  selector: 'app-consumo-api',
  standalone: true,
  imports: [CommonModule, HttpClientModule],
  templateUrl: './consumo-api.html',
  styleUrl: './consumo-api.scss',
})
export class ConsumoApi {
  user = signal<Usuario | null>(null);
  cargando = signal(false);
  error = signal<string | null>(null);

  httpClient = inject(HttpClient);

  constructor() {
    afterNextRender(() => {
      this.fetchData();
    });
  }

  async fetchData() {
    this.cargando.set(true);
    this.error.set(null);

    try {
      const res = await firstValueFrom(
        this.httpClient.get<{ results: Usuario[] }>('https://randomuser.me/api')
      );
      this.user.set(res.results[0]);
    } catch (err: any) {
      this.error.set(err.message || 'Error en cargar datos');
      this.user.set(null);
    } finally {
      this.cargando.set(false);
    }
  }
}
