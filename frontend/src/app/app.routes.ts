import { Routes } from '@angular/router';
import { Login } from './pages/login/login';
import { Games } from './pages/games/games';
import { authGuard } from './guards/auth.guard';

export const routes: Routes = [
  { path: '', redirectTo: 'login', pathMatch: 'full' },
  { path: 'login', component: Login },
  { path: 'games', component: Games, canActivate: [authGuard] },
];
