import { Component, inject } from '@angular/core';
import { FormBuilder, ReactiveFormsModule, Validators } from '@angular/forms';
import { AuthService } from '../../../core/services/auth.service';
import { LoadingService } from '../../../shared/services/loading.service';
import { finalize } from 'rxjs';

@Component({
  selector: 'app-forgot-password',
  standalone: true,
  imports: [
    ReactiveFormsModule  ],
  templateUrl: './forgot-password.component.html',
  styleUrl: './forgot-password.component.css'
})
export class ForgotPasswordComponent {

  private fb = inject(FormBuilder)
  private authService = inject(AuthService)
  private loadingService = inject(LoadingService);

  message = ''
  errorMessage = ''
  isButtonDisabled = false;
  hasError = false;

  form = this.fb.group({
    email: ['', [Validators.required, Validators.email]]
  });

  onSubmit() {

    if(this.form.invalid) return

    const email = this.form.value.email!;
    
    this.loadingService.show();
    this.authService.forgotPassword(email)
    .pipe(
        finalize(() => this.loadingService.hide())
    )
    .subscribe({
      next: () => {
        this.hasError = false
        this.message =
          'Reset link has been sent.';
        this.isButtonDisabled = true;
      },
      error: (err) => {
        this.hasError = true
        if(err.error.message) this.errorMessage = err.error.message;
        else {
          this.errorMessage =
            'Something went wrong. Please try again.';
        }
      }
    })

  }

}
