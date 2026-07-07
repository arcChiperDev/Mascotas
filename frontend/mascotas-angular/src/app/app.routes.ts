import { Routes } from '@angular/router';
import { LoginComponent } from './components/login/login.component';
import { MascotasComponent } from './components/mascotas/mascotas.component';
import { VeterinariosComponent } from './components/veterinarios/veterinarios.component';
import { CitasComponent } from './components/citas/citas.component';
import { authGuard } from './guards/auth.guard';

export const routes: Routes = [
  { path: 'login', component: LoginComponent },
  { path: 'mascotas', component: MascotasComponent, canActivate: [authGuard] },
  { path: 'veterinarios', component: VeterinariosComponent, canActivate: [authGuard] },
  { path: 'citas', component: CitasComponent, canActivate: [authGuard] },
  { path: '', redirectTo: 'mascotas', pathMatch: 'full' },
  { path: '**', redirectTo: 'mascotas' }
];
