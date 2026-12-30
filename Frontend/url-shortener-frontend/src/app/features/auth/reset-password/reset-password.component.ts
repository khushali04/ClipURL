import { Component, inject } from '@angular/core';
import {
  FormBuilder,
  ReactiveFormsModule,
  Validators
} from '@angular/forms';
import { ActivatedRoute, Router, RouterLink } from '@angular/router';
import { AuthService } from '../../../core/services/auth.service';
import { ToastrService } from 'ngx-toastr';
import { LoadingService } from '../../../shared/services/loading.service';
import { finalize } from 'rxjs';

@Component({
  selector: 'app-reset-password',
  standalone: true,
  imports: [ReactiveFormsModule, RouterLink],
  templateUrl: './reset-password.component.html',
  styleUrl: './reset-password.component.css'
})
export class ResetPasswordComponent {

  private fb = inject(FormBuilder);
  private route = inject(ActivatedRoute);
  private authService = inject(AuthService);
  private router = inject(Router);
  private toastr = inject(ToastrService);
  private loadingService = inject(LoadingService);

  message = '';
  errorMessage = '';
  hasError = false;

  token = '';

  form = this.fb.group({
    newPassword: ['', [Validators.required, Validators.minLength(6)]],
    confirmPassword: ['', Validators.required]
  });

  ngOnInit() {
    this.token = this.route.snapshot.queryParamMap.get('token') || '';
  }

  onSubmit() {
    if (this.form.invalid) return;

    const { newPassword, confirmPassword } = this.form.value;

    if (newPassword !== confirmPassword) {
      this.hasError = true
      this.errorMessage = 'Passwords do not match';
      return;
    }
    this.hasError = false

    this.loadingService.show();
    this.authService.resetPassword({
      token: this.token,
      newPassword: newPassword!
    })
    .pipe(
        finalize(() => this.loadingService.hide())
      )
    .subscribe({
      next: () => {
        this.hasError = false
        this.toastr.success('Password updated successfully. Redirecting you to login page.')
        setTimeout(() => {
          this.router.navigate(['/login']);
        }, 2000);
      },
      error: () => {
        this.hasError = true
        this.errorMessage = 'Invalid or expired token';
      }
    });
  }
}