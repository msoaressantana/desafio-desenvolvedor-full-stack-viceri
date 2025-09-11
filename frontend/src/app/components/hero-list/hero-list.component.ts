import { Component, OnInit } from '@angular/core';
import { HeroService } from '../../service/hero.service';
import { Hero } from '../../models/hero.model';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { HttpClientModule } from '@angular/common/http';

declare const bootstrap: any;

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
    heroSelecionado: Hero | null = null;
    mensagemSucesso: string = '';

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

    abrirModalExclusao(hero: Hero) {
        this.heroSelecionado = hero;
        const modal = new bootstrap.Modal(document.getElementById('modalExclusao')!);
        modal.show();
    }

    confirmarExclusao() {
        if (!this.heroSelecionado?.id) return;

        this.heroService.excluir(this.heroSelecionado.id).subscribe({
            next: () => {
                const nomeHeroi = this.heroSelecionado?.nomeHeroi;
                this.heroSelecionado = null;

                this.fecharModal('modalExclusao');

                this.mensagemSucesso = `Herói "${nomeHeroi}" excluído com sucesso!`;
                this.abrirModalSucesso();
                this.carregarHeroes();
            },
            error: () => {
                this.error = 'Erro ao excluir o herói.';
            }
        });
    }

    abrirModalSucesso() {
        const modalEl = document.getElementById('modalSucesso');
        if (modalEl) {
            let modal = bootstrap.Modal.getInstance(modalEl);
            if (!modal) modal = new bootstrap.Modal(modalEl);
            modal.show();

            modalEl.addEventListener(
                'hidden.bs.modal',
                () => {
                    document.querySelectorAll('.modal-backdrop').forEach(el => el.remove());
                },
                { once: true }
            );
        }
    }

    fecharModal(id: string) {
        const modalEl = document.getElementById(id);
        if (modalEl) {
            const modal = bootstrap.Modal.getInstance(modalEl);
            modal?.hide();
        }
    }
}
