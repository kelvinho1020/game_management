import { Component, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Game, GameRequest } from '../../models/game';
import { GameService } from '../../services/game.service';
import { AuthService } from '../../services/auth.service';
import { errorMessage } from '../../utils/error-message';

@Component({
  selector: 'app-games',
  imports: [FormsModule],
  templateUrl: './games.html',
  styleUrl: './games.css',
})
export class Games implements OnInit {
  games = signal<Game[]>([]);
  loading = signal(true);
  error = signal('');

  // Playtime per game id, loaded on demand from GET /api/games/{id}
  playtime = signal<Record<string, number | null>>({});

  // Form state. editingId is null when adding a new game
  showForm = signal(false);
  saving = signal(false);
  editingId: string | null = null;
  form: GameRequest = { title: '', played: false, score: null, comment: '' };

  constructor(
    private gameService: GameService,
    private auth: AuthService,
  ) {}

  // Runs once when the page opens
  ngOnInit() {
    this.loadGames();
  }

  loadGames() {
    this.loading.set(true);
    this.gameService.getGames().subscribe({
      next: (games) => {
        this.games.set(games);
        this.loading.set(false);
      },
      error: (err: HttpErrorResponse) => {
        this.error.set(errorMessage(err));
        this.loading.set(false);
      },
    });
  }

  openAdd() {
    this.editingId = null;
    this.form = { title: '', played: false, score: null, comment: '' };
    this.error.set('');
    this.showForm.set(true);
  }

  openEdit(game: Game) {
    this.editingId = game.id;
    this.form = {
      title: game.title,
      played: game.played,
      score: game.score,
      comment: game.comment ?? '',
    };
    this.error.set('');
    this.showForm.set(true);
  }

  save() {
    const request: Observable<Game> =
      this.editingId === null
        ? this.gameService.createGame(this.form)
        : this.gameService.updateGame(this.editingId, this.form);

    this.saving.set(true);
    request.subscribe({
      next: (saved) => {
        // Replace the edited game, or add the new one at the end
        this.games.update((list) =>
          list.some((g) => g.id === saved.id)
            ? list.map((g) => (g.id === saved.id ? saved : g))
            : [...list, saved],
        );
        this.saving.set(false);
        this.showForm.set(false);
      },
      error: (err: HttpErrorResponse) => {
        this.error.set(errorMessage(err));
        this.saving.set(false);
      },
    });
  }

  remove(game: Game) {
    if (!confirm(`Delete "${game.title}"?`)) {
      return;
    }

    this.gameService.deleteGame(game.id).subscribe({
      next: () => this.games.update((list) => list.filter((g) => g.id !== game.id)),
      error: (err: HttpErrorResponse) => this.error.set(errorMessage(err)),
    });
  }

  showPlaytime(game: Game) {
    this.gameService.getGame(game.id).subscribe({
      next: (detail) =>
        this.playtime.update((map) => ({ ...map, [game.id]: detail.playtimeMinutes ?? null })),
      error: (err: HttpErrorResponse) => this.error.set(errorMessage(err)),
    });
  }

  logout() {
    this.auth.logout();
  }
}
