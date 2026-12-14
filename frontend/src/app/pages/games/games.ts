import { Component, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { Game } from '../../models/game';

// Fake data for building the UI. Later this comes from GET /api/games
const MOCK_GAMES: Game[] = [
  {
    id: '1',
    title: 'Persona 5',
    played: true,
    score: 5,
    comment: 'god',
    updatedDate: '2026-12-13T10:00:00',
  },
  {
    id: '2',
    title: 'Zelda',
    played: false,
    score: null,
    comment: '',
    updatedDate: '2026-12-12T18:30:00',
  },
];

@Component({
  selector: 'app-games',
  imports: [FormsModule],
  templateUrl: './games.html',
  styleUrl: './games.css',
})
export class Games {
  games = signal<Game[]>(MOCK_GAMES);

  // Form state. editingId is null when adding a new game
  showForm = signal(false);
  editingId: string | null = null;
  form = { title: '', played: false, score: null as number | null, comment: '' };

  constructor(private router: Router) {}

  openAdd() {
    this.editingId = null;
    this.form = { title: '', played: false, score: null, comment: '' };
    this.showForm.set(true);
  }

  openEdit(game: Game) {
    this.editingId = game.id;
    this.form = {
      title: game.title,
      played: game.played,
      score: game.score,
      comment: game.comment,
    };
    this.showForm.set(true);
  }

  // UI only for now: changes the local list. Later this will call the API
  save() {
    const now = new Date().toISOString();

    if (this.editingId === null) {
      const newGame: Game = { id: crypto.randomUUID(), ...this.form, updatedDate: now };
      this.games.update((list) => [...list, newGame]);
    } else {
      const id = this.editingId;
      this.games.update((list) =>
        list.map((g) => (g.id === id ? { ...g, ...this.form, updatedDate: now } : g)),
      );
    }

    this.showForm.set(false);
  }

  remove(game: Game) {
    this.games.update((list) => list.filter((g) => g.id !== game.id));
  }

  logout() {
    this.router.navigate(['/login']);
  }
}
