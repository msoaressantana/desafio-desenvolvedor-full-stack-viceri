import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Hero } from '../models/hero.model';
import { Observable } from 'rxjs';
import { Superpoder } from '../models/superpoder.model';

@Injectable({
    providedIn: 'root'
})
export class HeroService {
    private http = inject(HttpClient);
    private baseUrl = 'http://localhost:8080/api/herois';
    private superpoderUrl = 'http://localhost:8080/api/superpoderes';

    listar(): Observable<Hero[]> {
        return this.http.get<Hero[]>(this.baseUrl);
    }

    buscarPorId(id: number): Observable<Hero> {
        return this.http.get<Hero>(`${this.baseUrl}/${id}`);
    }

    criar(hero: Hero): Observable<Hero> {
        return this.http.post<Hero>(this.baseUrl, hero);
    }

    atualizar(id: number, hero: Hero): Observable<Hero> {
        return this.http.put<Hero>(`${this.baseUrl}/${id}`, hero);
    }

    excluir(id: number): Observable<void> {
        return this.http.delete<void>(`${this.baseUrl}/${id}`);
    }

    listarSuperpoderes(): Observable<Superpoder[]> {
        return this.http.get<Superpoder[]>(this.superpoderUrl);
    }

}