import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { LoginRequest } from '../models/login';
import { jwtDecode } from 'jwt-decode';
import { RegisterRequest } from '../models/register';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AuthService {

  private baseUrl = `${environment.apiUrl}/auth`;

  constructor(private http: HttpClient) { }

  login(data: LoginRequest) {
    return this.http.post(`${this.baseUrl}/login`, data)
  }

  logout() {
    localStorage.removeItem('token');
  }

  isLoggedIn(): boolean {
    const token = this.getToken();
    if(!token) return false;

    try {
      const decoded: any = jwtDecode(token);
      // console.log(decoded);
      
      const currentTime = Math.floor(Date.now() /1000)

      //exp is in seconds
      if (decoded.exp < currentTime) {
        this.logout();
        return false;
      }
      return true;
    } catch (e) {
      this.logout();
      return false;
    }

  }

  getToken(): string | null {
    return localStorage.getItem('token');
  }
  
  register(data: RegisterRequest) {
    return this.http.post(`${this.baseUrl}/register`, data)
  }

  forgotPassword(email: string) {
    return this.http.post(
      `${this.baseUrl}/forgot-password`,
      { email }
    );
  }

  resetPassword(data: {token: string, newPassword: string}) {
    return this.http.post(`${this.baseUrl}/reset-password`, data);
  }
  
}
