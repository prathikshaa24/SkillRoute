import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class RoutingDataService {
  private apiBase = 'http://localhost:8080/api';

  constructor(private http: HttpClient) {}

  getBenchMatches(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiBase}/bench-matches`);
  }

  getActiveAssignments(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiBase}/active-assignments`);
  }

  getAllTechbeeStatus(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiBase}/admin/techbees/status`);
  }
  getOpenProjects(): Observable<any[]> {
  return this.http.get<any[]>('/api/projects/open');
}


}
