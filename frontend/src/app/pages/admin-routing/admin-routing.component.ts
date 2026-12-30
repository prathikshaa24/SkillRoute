import { CommonModule } from '@angular/common';
import { Component, OnInit } from '@angular/core';
import { RouterModule } from '@angular/router';
import { HttpClientModule } from '@angular/common/http';
import { RoutingDataService } from '../../routing-data/routing-data.service';

@Component({
  selector: 'app-admin-routing',
  standalone: true,
  templateUrl: './admin-routing.component.html',
  styleUrls: ['./admin-routing.component.css'],
  imports: [CommonModule, RouterModule, HttpClientModule]
})
export class AdminRoutingComponent implements OnInit {
  techbeeList: any[] = [];
  viewMode: 'default' | 'bench' | 'active' | 'open'= 'default';

  constructor(private routingService: RoutingDataService) {}

  ngOnInit(): void {
    this.loadDefaultView();
  }

  loadDefaultView(): void {
    this.viewMode = 'default';
    this.routingService.getAllTechbeeStatus().subscribe({
      next: (data) => {
        this.techbeeList = data;
        console.log('✅ Default view loaded:', data);
      },
      error: (err) => {
        console.error('❌ Default view error:', err);
      }
    });
    console.log('📦 Loaded techbeeList:', this.techbeeList);

  }

  showTechHive(): void {
    this.viewMode = 'bench';
    this.routingService.getBenchMatches().subscribe({
      next: (data) => {
        this.techbeeList = data;
        console.log('✅ TechHive loaded:', data);
      },
      error: (err) => {
        console.error('❌ TechHive error:', err);
      }
    });
  }

  showBuzzingBees(): void {
    this.viewMode = 'active';
    this.routingService.getActiveAssignments().subscribe({
      next: (data) => {
        this.techbeeList = data;
        console.log('✅ Buzzing Bees loaded:', data);
      },
      error: (err) => {
        console.error('❌ Buzzing Bees error:', err);
      }
    });
  }
  openProjects: any[] = [];

showOpenProjects(): void {
  this.viewMode = 'open';
  this.routingService.getOpenProjects().subscribe({
    next: (data) => {
      this.openProjects = data;
      console.log('✅ Open projects loaded:', data);
    },
    error: (err) => {
      console.error('❌ Open projects error:', err);
    }
  });
}
  
  downloadData(): void {
  const headers = Object.keys(this.techbeeList[0]);
  const csvRows = this.techbeeList.map(obj =>
    headers.map(header => `"${obj[header] || ''}"`).join(',')
  );
  const csvContent = [headers.join(','), ...csvRows].join('\n');

  const blob = new Blob([csvContent], { type: 'text/csv' });
  const url = window.URL.createObjectURL(blob);
  const a = document.createElement('a');
  a.href = url;
  a.download = 'skillroute_export.csv';
  a.click();
  window.URL.revokeObjectURL(url);
 }

}
