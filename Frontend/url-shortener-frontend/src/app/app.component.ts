import { Component, inject } from '@angular/core';
import { Router, RouterOutlet } from '@angular/router';
import { AuthService } from './core/services/auth.service';
import { LoadingOverlayComponent } from './shared/components/loading-overlay/loading-overlay.component';
import { MatIconModule } from '@angular/material/icon';

@Component({
  selector: 'app-root',
  standalone: true,
  imports: [RouterOutlet,
    LoadingOverlayComponent
  ],
  templateUrl: './app.component.html',
  styleUrl: './app.component.css'
})
export class AppComponent {
  // title = 'url-shortener-frontend';

  private router = inject(Router)
  private authService = inject(AuthService)

  ngOnInit() {
    if(!this.authService.isLoggedIn) {
      this.router.navigate(['/login'])
    }
  }
}
