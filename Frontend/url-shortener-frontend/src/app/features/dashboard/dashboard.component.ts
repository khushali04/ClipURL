import { CommonModule } from '@angular/common';
import { Component, inject } from '@angular/core';
import { FormBuilder, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { UrlService } from '../../core/services/url.service';
import { NavbarComponent } from '../../shared/components/navbar/navbar.component';
import { ToastrService } from 'ngx-toastr';
import { LoadingService } from '../../shared/services/loading.service';
import { finalize } from 'rxjs';
import { MatIconModule } from '@angular/material/icon';
import { MatSlideToggleModule } from '@angular/material/slide-toggle';


@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule, NavbarComponent, MatIconModule, MatSlideToggleModule],
  templateUrl: './dashboard.component.html',
  styleUrl: './dashboard.component.css'
})
export class DashboardComponent {

  private urlService = inject(UrlService)
  private toastr = inject(ToastrService)
  private loadingService = inject(LoadingService)
  private fb = inject(FormBuilder)

  savedUrl: any = '';
  urls: any[] = [];
  baseUrl: string = 'http://localhost/4200/'

  form = this.fb.group({
      ogLink: ['', [Validators.required, Validators.pattern(/^https?:\/\/\S+$/i)]],
      alias: ['', ]
  });
    
  ngOnInit() {
    this.loadUrls()
  }

  onSubmit() {
    if (this.form.invalid) return;

    const {ogLink , alias} = this.form.value;
    this.loadingService.show();
    this.urlService.createShortUrl({ogLink: ogLink!, alias: alias!})
    .pipe(
           finalize(() => this.loadingService.hide())
    )
    .subscribe({
      next: (res: any) => {
        this.savedUrl = res;
        this.loadUrls()
        this.toastr.success('Short URL created successfully !!')
        this.resetForm()
      },
      error: (err) => {
        this.toastr.error(err.error?.message || 'Something went wrong !')
      }
    });
  }

  resetForm() {
    this.form.reset();
  }

  loadUrls() {
    this.loadingService.show();
    this.urlService.loadUrls()
    .pipe(
           finalize(() => this.loadingService.hide())
    )
    .subscribe({
      next: (res: any) => {
        this.urls = res
      },
      error: (err) => {
        this.toastr.error(err.error?.message || 'Something went wrong !')
      }
    });
  }

  copyToClipboard(url: any) {
    this.toastr.success('Copied the short URL !!')
    navigator.clipboard.writeText(url)
  }

  toggleStatus(url: any) {
    this.loadingService.show();
    this.urlService.toggleStatus(url.id)
    .pipe(
           finalize(() => this.loadingService.hide())
    )
    .subscribe({
      next: () => {
        if(!url.isActive) {
          this.toastr.success('Link Activated successfully')
        }
        if(url.isActive)
        {
          this.toastr.success('Link Deactivated successfully')
        }
        this.loadUrls();
      }, 
      error: (err: any) => {
        this.toastr.error(err.error?.message || 'Something went wrong !')
      }
    });
  }

  deleteUrl(url: any) {

    const confirmDelete = confirm(
      "Are you sure you want to permanently delete this link? This action cannot be undone."
    );

    if(!confirmDelete) return;

    this.loadingService.show();
    this.urlService.deleteUrl(url.id)
    .pipe(
           finalize(() => this.loadingService.hide())
    )
    .subscribe({
      next: () => {
        this.toastr.success('Link deleted permanently')
        this.loadUrls()
      },
      error: (err:any) => {
        this.toastr.error(err.error?.message || 'Something went wrong !')
      }
    })
  }
}
