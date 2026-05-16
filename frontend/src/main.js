import { createApp } from 'vue';
import { createRouter, createWebHistory } from 'vue-router';
import App from './App.vue';
import LoginPage from './pages/LoginPage.vue';
import DashboardPage from './pages/DashboardPage.vue';
import CrudPage from './pages/CrudPage.vue';
import MovementPage from './pages/MovementPage.vue';
import './styles.css';

const routes = [
  { path: '/', redirect: '/dashboard' },
  { path: '/login', component: LoginPage },
  { path: '/dashboard', component: DashboardPage },
  { path: '/warehouses', component: CrudPage, props: { moduleKey: 'warehouses' } },
  { path: '/products', component: CrudPage, props: { moduleKey: 'products' } },
  { path: '/categories', component: CrudPage, props: { moduleKey: 'categories' } },
  { path: '/suppliers', component: CrudPage, props: { moduleKey: 'suppliers' } },
  { path: '/customers', component: CrudPage, props: { moduleKey: 'customers' } },
  { path: '/users', component: CrudPage, props: { moduleKey: 'users' } },
  { path: '/roles', component: CrudPage, props: { moduleKey: 'roles' } },
  { path: '/stock-ins', component: CrudPage, props: { moduleKey: 'stockIns' } },
  { path: '/stock-outs', component: CrudPage, props: { moduleKey: 'stockOuts' } },
  { path: '/stock-transfers', component: CrudPage, props: { moduleKey: 'stockTransfers' } },
  { path: '/stock-adjustments', component: CrudPage, props: { moduleKey: 'stockAdjustments' } },
  { path: '/stock-opnames', component: CrudPage, props: { moduleKey: 'stockOpnames' } },
  { path: '/inventory-movements', component: MovementPage },
  { path: '/low-stock', component: CrudPage, props: { moduleKey: 'lowStock', readonly: true } }
];

const router = createRouter({
  history: createWebHistory(),
  routes
});

router.beforeEach((to) => {
  const token = localStorage.getItem('token');
  if (to.path !== '/login' && !token) {
    return '/login';
  }
  if (to.path === '/login' && token) {
    return '/dashboard';
  }
});

createApp(App).use(router).mount('#app');
