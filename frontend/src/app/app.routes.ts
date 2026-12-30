import { Routes } from '@angular/router';
import { provideRouter } from '@angular/router';

import { HomeComponent } from './pages/home/home.component';
import { LoginAdminComponent } from './pages/login-admin/login-admin.component';
import { LoginUserComponent } from './pages/login-user/login-user.component';
import { AdminDashboardComponent } from './pages/admin-dashboard/admin-dashboard.component';
import { UserDashboardComponent } from './pages/user-dashboard/user-dashboard.component';
import { AdminRoutingComponent } from './pages/admin-routing/admin-routing.component';

export const routes: Routes = [
  { path: '', redirectTo: 'home', pathMatch: 'full' },

  { path: 'home', component: HomeComponent },

  { path: 'login-admin', component: LoginAdminComponent },
  { path: 'login-user', component: LoginUserComponent },

  { path: 'admin-dashboard', component: AdminDashboardComponent },
  { path: 'user-dashboard', component: UserDashboardComponent },
  {
  path: 'admin-routing',
  loadComponent: () =>
    import('./pages/admin-routing/admin-routing.component').then(m => m.AdminRoutingComponent)
},

  { path: '**', redirectTo: 'home' } // wildcard fallback
];
export const appRouter = provideRouter(routes);
