import { Component, inject } from '@angular/core';
import { LoadingService } from '../../services/loading.service';

@Component({
  selector: 'app-loading-overlay',
  standalone: true,
  template: `
    @if (loadingService.isLoading()) {
      <div class="loading-overlay">
        <div class="spinner" role="status" aria-label="Loading"></div>
      </div>
    }
  `,
  styleUrl: './loading-overlay.component.css'
})
export class LoadingOverlayComponent {
  loadingService = inject(LoadingService);
}
