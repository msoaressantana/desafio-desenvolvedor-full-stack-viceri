import { RouterModule, Routes } from '@angular/router';
import { HeroListComponent } from './components/hero-list/hero-list.component';
import { HeroFormComponent } from './components/hero-form/hero-form.component';
import { NgModule } from '@angular/core';

export const routes: Routes = [
  { path: 'herois', component: HeroListComponent },
  { path: 'novo', component: HeroFormComponent },
  { path: 'editar/:id', component: HeroFormComponent },
  { path: '', redirectTo: '/herois', pathMatch: 'full' }
];

@NgModule({
  imports: [RouterModule.forRoot(routes)],
  exports: [RouterModule]
})
export class AppRoutingModule {}
