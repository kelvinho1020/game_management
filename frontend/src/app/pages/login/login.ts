import { Component } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';

@Component({
  selector: 'app-login',
  imports: [FormsModule],
  templateUrl: './login.html',
  styleUrl: './login.css',
})
export class Login {
  email = 'testuser@test.com';
  password = '';

  constructor(private router: Router) {}

  // UI only for now: later this will call POST /auth/login
  onSubmit() {
    this.router.navigate(['/games']);
  }
}
