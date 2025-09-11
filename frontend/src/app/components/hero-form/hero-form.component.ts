// hero-form.component.ts
import { Component, OnInit } from '@angular/core';
import { HeroService } from '../../service/hero.service';
import { Hero } from '../../models/hero.model';
import { Superpoder } from '../../models/superpoder.model';
import { ActivatedRoute, Router, RouterModule } from '@angular/router';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { HttpClientModule } from '@angular/common/http';

declare const bootstrap: any;

@Component({
    selector: 'app-hero-form',
    standalone: true,
    imports: [CommonModule, RouterModule, FormsModule, HttpClientModule],
    providers: [HeroService],
    templateUrl: './hero-form.component.html'
})
export class HeroFormComponent implements OnInit {
    hero: Hero = { nome: '', nomeHeroi: '', altura: null, peso: null, dataNascimento: '', superpoderIds: [] };
    superpoderes: Superpoder[] = [];
    error = '';
    mensagemSucesso = '';

    constructor(
        private heroService: HeroService,
        private route: ActivatedRoute,
        public router: Router
    ) { }

    ngOnInit() {
        this.carregarSuperpoderes();
        const id = this.route.snapshot.params['id'];
        if (id) {
            this.heroService.buscarPorId(id).subscribe({
                next: data => this.hero = data,
                error: () => this.error = 'Herói não encontrado.'
            });
        }
    }

   carregarSuperpoderes(): void {
    this.heroService.listarSuperpoderes().subscribe({
        next: (res: Superpoder[]) => {
            console.log('Superpoderes carregados:', res);
            this.superpoderes = res;
        },
        error: (err) => {
            console.error(err);
            this.error = 'Erro ao carregar superpoderes';
        }
    });
}

    onToggleSuperpoder(id: number, event: Event): void {
        const checked = (event.target as HTMLInputElement).checked;
        if (checked) {
            this.hero.superpoderIds.push(id);
        } else {
            this.hero.superpoderIds = this.hero.superpoderIds.filter(spId => spId !== id);
        }
    }

    salvar() {
    if (this.hero.id) {
      this.heroService.atualizar(this.hero.id, this.hero).subscribe({
        next: () => {
          this.mensagemSucesso = 'Herói atualizado com sucesso!';
          this.abrirModalSucesso();
        },
        error: () => this.error = 'Erro ao atualizar herói.'
      });
    } else {
      this.heroService.criar(this.hero).subscribe({
        next: () => {
          this.mensagemSucesso = 'Herói criado com sucesso!';
          this.abrirModalSucesso();
        },
        error: () => this.error = 'Erro ao criar herói.'
      });
    }
  }

    abrirModalSucesso() {
    const modalEl = document.getElementById('modalSucesso');
    if (modalEl) {
      let modal = bootstrap.Modal.getInstance(modalEl);
      if (!modal) modal = new bootstrap.Modal(modalEl);
      modal.show();

      modalEl.addEventListener('hidden.bs.modal', () => {
        document.querySelectorAll('.modal-backdrop').forEach(el => el.remove());
      }, { once: true });
    }
  }
}
