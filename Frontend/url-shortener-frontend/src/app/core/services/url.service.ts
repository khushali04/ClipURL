import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class UrlService {

  private baseUrl = `${environment.apiUrl}/links`;

  constructor(private http: HttpClient) { }

  createShortUrl(data: {ogLink : String, alias : string}){
    return this.http.post(`${this.baseUrl}/save`, data)
  }

  loadUrls(){
    return this.http.get(`${this.baseUrl}/user`)
  }

  toggleStatus(id: number) {
    return this.http.put(`${this.baseUrl}/toggleActive?id=${id}`,{})
  }

  deleteUrl(id: number) {
    return this.http.delete(`${this.baseUrl}/remove?id=${id}`);
  }

}
