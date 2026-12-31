import { CommonModule } from '@angular/common';
import { Component, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { Router, RouterLink } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';
import { ToastrService } from 'ngx-toastr';
import { LoadingService } from '../../../shared/services/loading.service';
import { finalize } from 'rxjs';

@Component({
    selector: 'app-register',
    imports: [
        CommonModule,
        ReactiveFormsModule,
        RouterLink
    ],
    templateUrl: './register.component.html',
    styleUrl: './register.component.css'
})
export class RegisterComponent {

  private fb = inject(FormBuilder);
  private authService = inject(AuthService);
  private router = inject(Router);
  private toastr = inject(ToastrService);
  private loadingService = inject(LoadingService);

  errorMessage = '';
  successMessage = '';
  hasError = false;

  registerForm = this.fb.group({
    firstName: ['', Validators.required],
    lastName: ['', Validators.required],
    email: ['', [Validators.required, Validators.email]],
    password: ['', [Validators.required, Validators.minLength(6)]],
    confirmPassword: ['', Validators.required],
  });

  onRegister() {
    if(this.registerForm.invalid) return;

    const {
      firstName,
      lastName,
      email,
      password,
      confirmPassword
    } = this.registerForm.getRawValue();

    if(password != confirmPassword) {
      this.hasError = true
      this.errorMessage = 'Passwords do not match';
      return;
    }

    this.hasError = false
    this.loadingService.show();
    this.authService.register({
      firstName: firstName!,
      lastName: lastName!,
      email: email!,
      password: password!
    })
    .pipe(
            finalize(() => this.loadingService.hide())
          )
    .subscribe({
      next: () => {
        this.hasError=false
        this.toastr.success('Account created successfully. Redirecting you to login page.')
        setTimeout(() => {
          this.router.navigate(['/login']);
        }, 2000);
      },
      error: (err) => {
        this.hasError = true
        this.errorMessage = err.error?.message || err.error;
      }
    })
  }

}
