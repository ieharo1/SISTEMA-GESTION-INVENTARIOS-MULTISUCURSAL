import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: 'dashboard', pathMatch: 'full' },
  { path: 'dashboard', loadComponent: () => import('./pages/dashboard.page').then(m => m.DashboardPage) },
  { path: 'login', loadComponent: () => import('./pages/login.page').then(m => m.LoginPage) },
  { path: 'sucursal', loadComponent: () => import('./pages/sucursal.page').then(m => m.SucursalPage) },
  { path: 'producto', loadComponent: () => import('./pages/producto.page').then(m => m.ProductoPage) },
  { path: 'inventario', loadComponent: () => import('./pages/inventario.page').then(m => m.InventarioPage) },
  { path: 'transferencia', loadComponent: () => import('./pages/transferencia.page').then(m => m.TransferenciaPage) },
  { path: 'venta', loadComponent: () => import('./pages/venta.page').then(m => m.VentaPage) },
  { path: 'venta_detalle', loadComponent: () => import('./pages/venta_detalle.page').then(m => m.VentaDetallePage) },
  { path: 'usuario', loadComponent: () => import('./pages/usuario.page').then(m => m.UsuarioPage) },
  { path: '**', redirectTo: 'dashboard' }
];
