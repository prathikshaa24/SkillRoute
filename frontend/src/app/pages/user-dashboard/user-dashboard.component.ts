import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule, Router } from '@angular/router';
import { HttpClient } from '@angular/common/http';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule } from '@angular/material/button';

@Component({
  selector: 'app-user-dashboard',
  standalone: true,
  imports: [CommonModule, RouterModule, MatIconModule, MatButtonModule],
  templateUrl: './user-dashboard.component.html',
  styleUrls: ['./user-dashboard.component.css']
})
export class UserDashboardComponent {
  user = {
    name: '',
    email: '',
    experience: 0,
    status: '',
    skills: [] as string[],
    employeeID: '',
    projectId: '',
    matchedProjects: [] as string[],
    enrichedProjects: [] as any[]
  };

  constructor(private router: Router, private http: HttpClient) {}
isBrowser = typeof window !== 'undefined';

ngOnInit() {
  if (typeof window !== 'undefined' && window.localStorage) {
    const response = localStorage.getItem('loggedUser');

    if (response) {
      try {
        const parsed = JSON.parse(response);

        this.user = {
          name: parsed.name || '',
          email: parsed.username || parsed.email || '',
          experience: parsed.experience || 0,
          status: parsed.projectStatus || '',
          skills: parsed.skills || [],
          employeeID: parsed.employeeID || '',
          projectId: parsed.projectId || '',
          matchedProjects: parsed.matchedProjects || [],
          enrichedProjects: []
        };

      } catch (err) {
        console.error('❌ Failed to parse loggedUser:', err);
      }
    }
  }
}

  fetchProjectDetails() {
    if (!this.user.employeeID) return;
    const url = `/api/user/project-details/${this.user.employeeID}`;
    this.http.get<any[]>(url).subscribe({
      next: (data) => this.user.enrichedProjects = data,
      error: () => console.error('❌ Couldn’t load enriched project info')
    });
  }

  loadProjectInfo() {
  this.http.get(`/api/user/profile/${this.user.employeeID}`).subscribe({
    next: (freshUser: any) => {
      this.user = { ...this.user, ...freshUser };
      localStorage.setItem('loggedUser', JSON.stringify(freshUser));
      this.fetchProjectDetails(); 
    },
    error: () => alert('❌ Could not load project info.')
  });
}

  refreshUserData() {
    if (!this.user.employeeID) return;
    this.http.get(`/api/user/profile/${this.user.employeeID}`).subscribe({
      next: (freshUser: any) => {
        this.user.name = freshUser.name || '';
        this.user.email = freshUser.username || freshUser.email || '';
        this.user.experience = freshUser.experience || 0;
        this.user.status = freshUser.projectStatus || '';
        this.user.skills = freshUser.skills || [];
        this.user.employeeID = freshUser.employeeID;
        this.user.projectId = freshUser.projectId || '';

        localStorage.setItem('loggedUser', JSON.stringify(freshUser));
      },
      error: () => alert('❌ Failed to refresh user after skill update.')
    });
  }

  addSkill() {
    const newSkill = prompt('Enter skill to add:');
    if (!newSkill || !newSkill.trim()) {
      alert('⚠️ Skill cannot be empty.');
      return;
    }

    const trimmedSkill = newSkill.trim();
    if (this.user.skills.includes(trimmedSkill)) {
      alert('⚠️ Skill already exists.');
      return;
    }

    if (this.user.skills.length >= 10) {
      alert('⚠️ You can only have up to 10 skills.');
      return;
    }

    const updatedSkills = [...this.user.skills, trimmedSkill];
    const employeeID = this.user.employeeID?.toString().trim();

    this.http.post('/api/manual-skill-write', {
      employeeID,
      skills: updatedSkills
    }).subscribe({
      next: () => {
        alert('✅ Skill added and saved!');
        this.refreshUserData();
      },
      error: () => alert('❌ Skill add failed — check backend logs.')
    });
  }

  deleteSkill() {
    const skillToRemove = prompt('Enter skill to delete:');
    if (!skillToRemove || !skillToRemove.trim()) return;

    const trimmedSkill = skillToRemove.trim();
    if (!this.user.skills.includes(trimmedSkill)) {
      alert('⚠️ Skill not found.');
      return;
    }

    if (this.user.skills.length <= 4) {
      alert('🚫 Minimum 4 skills required.');
      return;
    }

    const body = { employeeID: this.user.employeeID, skill: trimmedSkill };
    this.http.post('/api/user/skill/delete', body).subscribe({
      next: () => {
        alert('🗑️ Skill deleted!');
        this.refreshUserData();
      },
      error: () => alert('❌ Skill delete failed — check backend.')
    });
  }

  overwriteSkillList(newSkills: string[]) {
    const body = {
      employeeID: this.user.employeeID,
      skills: newSkills
    };
    this.http.post('/api/manual-skill-write', body).subscribe({
      next: () => {
        alert('✅ Skill list overwritten!');
        this.refreshUserData();
      },
      error: () => alert('❌ Skill overwrite failed.')
    });
  }

  logout() {
    localStorage.removeItem('loggedUser');
    this.router.navigate(['/login-user']);
  }
}
