import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Game, GameRequest } from '../models/game';

// All calls go to api-gateway (/api/games), which checks the JWT and adds X-User-Id
@Injectable({ providedIn: 'root' })
export class GameService {
  private readonly url = '/api/games';

  constructor(private http: HttpClient) {}

  getGames(): Observable<Game[]> {
    return this.http.get<Game[]>(this.url);
  }

  // Detail includes playtimeMinutes from playtime-service (gRPC)
  getGame(id: string): Observable<Game> {
    return this.http.get<Game>(`${this.url}/${id}`);
  }

  createGame(game: GameRequest): Observable<Game> {
    return this.http.post<Game>(this.url, game);
  }

  updateGame(id: string, game: GameRequest): Observable<Game> {
    return this.http.put<Game>(`${this.url}/${id}`, game);
  }

  deleteGame(id: string): Observable<void> {
    return this.http.delete<void>(`${this.url}/${id}`);
  }
}
