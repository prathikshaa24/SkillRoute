import {Component, inject } from '@angular/core';
import {FormsModule} from '@angular/forms';
import { CommonModule } from '@angular/common';
import {MatCardModule} from '@angular/material/card';
import {MatInputModule} from '@angular/material/input';
import {MatButtonModule} from '@angular/material/button';
import{MatIconModule} from '@angular/material/icon';
import {MatFormFieldModule} from '@angular/material/form-field';
import { Router } from '@angular/router';
import { RouterModule } from '@angular/router';
@Component({
  selector: 'login-admin',
  standalone: true,
  imports: [CommonModule, FormsModule, MatCardModule, MatInputModule, MatButtonModule, MatIconModule, MatFormFieldModule,RouterModule],
  templateUrl: './login-admin.component.html',
  styleUrls: ['./login-admin.component.css']
})

export class LoginAdminComponent {
  user={
    email:'',
    password:'',
  };
  storedUser={
    email:'admin@skillroute.com',
    password:'admin123',
  };
  loginValid:boolean = true;


  router=inject(Router);
  validateLogin(email:string, password:string):boolean {
return email === this.storedUser.email && password === this.storedUser.password;
  }
  login(){
    if(this.validateLogin(this.user.email, this.user.password)){
    localStorage.setItem('loggedAdmin',JSON.stringify(this.user.email));
    this.router.navigate(['/admin-dashboard']).then(success =>{
      console.log('Navigation successful', success);
    }).catch(err=>{
      console.error('Navigation error', err);
    });  
  }else{
    this.loginValid = false;
 
  }
}
}