import { Injectable, signal, computed } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class LoadingService {

  private counter = signal(0);

  isLoading = computed(() => this.counter() > 0);

  show(): void {
    this.counter.update(count => count + 1);
  }

  hide(): void {
    this.counter.update(count => Math.max(0, count - 1));
  }

  hideAll(): void {
    this.counter.set(0);
  }
}
