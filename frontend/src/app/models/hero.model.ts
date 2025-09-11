import { Superpoder } from './superpoder.model';

export interface Hero {
  id?: number;
  nome: string;
  nomeHeroi: string;
  altura: number | null;
  peso: number | null;
  dataNascimento: string;
  superpoderIds: number[];
  superpoderes?: Superpoder[];
}
