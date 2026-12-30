import { Component } from '@angular/core';
import { HttpClient, HttpClientModule } from '@angular/common/http';
import { FormsModule } from '@angular/forms';
import { CommonModule } from '@angular/common';
import { Router } from '@angular/router';
import { RouterModule } from '@angular/router';

import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatButtonModule } from '@angular/material/button';
import { MatIconModule } from '@angular/material/icon';

@Component({
  selector: 'app-login-user',
  standalone: true,
  imports: [
    CommonModule,
    FormsModule,
    HttpClientModule,
    MatFormFieldModule,
    MatInputModule,
    MatButtonModule,
    MatIconModule,
    RouterModule
  ],
  templateUrl: './login-user.component.html',
  styleUrls: ['./login-user.component.css']
})
export class LoginUserComponent {
  loginData = {
    username: '',
    password: '',
    role: 'user'
  };

  errorMsg: string = '';

  constructor(private http: HttpClient, private router: Router) {}

  onSubmit() {
    this.http.post<any>('http://localhost:8080/api/login', this.loginData).subscribe({
      next: (response) => {
        console.log('✅ Backend response:', response);

        if (response.status === 'success') {
          localStorage.setItem('loggedUser', JSON.stringify(response));
          this.router.navigate(['/user-dashboard']);
        } else {
          this.errorMsg = response.role || 'Login failed';
        }
      },
      error: () => {
        this.errorMsg = 'Invalid credentials or server issue';
      }
    });
  }
}
