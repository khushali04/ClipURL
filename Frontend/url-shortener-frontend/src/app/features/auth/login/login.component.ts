import { Component, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../../core/services/auth.service';
import { Router, RouterLink } from '@angular/router';
import { LoginRequest } from '../../../core/models/login';
import { LoadingService } from '../../../shared/services/loading.service';
import { finalize } from 'rxjs';

@Component({
  selector: 'app-login',
  standalone: true,
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './login.component.html',
  styleUrl: './login.component.css'
})
export class LoginComponent {

  private fb = inject(FormBuilder)
  private authService = inject(AuthService)
  private router = inject(Router)
  private loadingService = inject(LoadingService)

  errorMessage = ''
  hasError = false;

  loginForm = this.fb.group({
    email: ['', [Validators.required, Validators.email]],
    password: ['', Validators.required]
  })

  ngOnInit() {
    const token = localStorage.getItem('token');

    if (token) {
      this.router.navigate(['/dashboard']);
    }
  }

  onLogin() {
    if(this.loginForm.invalid) {      
      if(!this.loginForm.get('password')?.touched && !this.loginForm.get('email')?.touched){
        this.loginForm.get('password')?.markAsTouched()
        this.loginForm.get('email')?.markAsTouched()        
      }
      return
    };

    const formValue = this.loginForm.getRawValue() as LoginRequest;

    this.loadingService.show()
    this.authService.login(formValue)
    .pipe(
       finalize(() => this.loadingService.hide())
      )
    .subscribe({
      next: (res:any) => {
        this.hasError = false        
        localStorage.setItem('token', res.token);

        this.router.navigate(['/dashboard']);
      },
      error: () => {
        this.hasError = true
        this.errorMessage = 'Invalid username or password'
      }
    });
  }
}
