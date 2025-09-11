import { Component, OnInit } from '@angular/core';
import { HeroService } from '../../service/hero.service';
import { Hero } from '../../models/hero.model';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { HttpClientModule } from '@angular/common/http';

@Component({
    selector: 'app-hero-list',
    standalone: true,
    imports: [CommonModule, RouterModule, HttpClientModule],
    templateUrl: './hero-list.component.html',
    providers: [HeroService]
})
export class HeroListComponent implements OnInit {

    heroes: Hero[] = [];
    error: string = '';

    constructor(private heroService: HeroService) { }

    ngOnInit() {
        this.carregarHeroes();
    }


    carregarHeroes() {
        this.heroService.listar().subscribe({
            next: data => this.heroes = data,
            error: () => this.error = 'Não foi possível carregar os heróis.'
        });
    }

    excluirHeroi(id: number) {
        if (!confirm('Deseja realmente excluir este herói?')) return;
        this.heroService.excluir(id).subscribe({
            next: () => this.carregarHeroes(),
            error: () => this.error = 'Erro ao excluir o herói.'
        });
    }
}

