import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { HttpClient, HttpClientModule } from '@angular/common/http';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [CommonModule, RouterModule, HttpClientModule],
  templateUrl: './admin-dashboard.component.html',
  styleUrls: ['./admin-dashboard.component.css']
})
export class AdminDashboardComponent implements OnInit {
  totalTechBees = 0;
  techbeesInProject = 0;
  techbeesInBench = 0;
  openProjects: any[] = [];

  constructor(private http: HttpClient) {}

  ngOnInit(): void {
    // 📊 Fetch overall TechBee stats
    this.http.get<any>('http://localhost:8080/api/admin/techbee/stats')
      .subscribe({
        next: (stats) => {
          this.totalTechBees = stats.total;
          this.techbeesInProject = stats.inProject;
          this.techbeesInBench = stats.inBench;
        },
        error: (err) => {
          console.error('❌ Failed to fetch admin stats:', err);
        }
      });

    // 📦 Fetch number of open projects
    this.http.get<any[]>('http://localhost:8080/api/projects/open')
      .subscribe({
        next: (projects) => {
          this.openProjects = projects;
        },
        error: (err) => {
          console.error('❌ Failed to fetch open projects:', err);
        }
      });
  }

  get benchPercentage(): number {
  return this.totalTechBees > 0
    ? Math.round((this.techbeesInBench / this.totalTechBees) * 100)
    : 0;
}

}
