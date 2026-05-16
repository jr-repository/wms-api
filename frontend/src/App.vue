<template>
  <div>
    <aside v-if="isLoggedIn" class="sidebar">
      <div class="brand">
        <span class="brand-mark">W</span>
        <div>
          <strong>WMS API</strong>
          <small>{{ userRole }}</small>
        </div>
      </div>
      <nav>
        <RouterLink v-for="item in menu" :key="item.path" :to="item.path">{{ item.label }}</RouterLink>
      </nav>
      <button class="logout" @click="logout">Logout</button>
    </aside>
    <main :class="isLoggedIn ? 'main' : 'auth-main'">
      <RouterView />
    </main>
  </div>
</template>

<script>
export default {
  data() {
    return {
      menu: [
        { label: 'Dashboard', path: '/dashboard' },
        { label: 'Warehouses', path: '/warehouses' },
        { label: 'Products', path: '/products' },
        { label: 'Categories', path: '/categories' },
        { label: 'Suppliers', path: '/suppliers' },
        { label: 'Customers', path: '/customers' },
        { label: 'Users', path: '/users' },
        { label: 'Roles', path: '/roles' },
        { label: 'Stock In', path: '/stock-ins' },
        { label: 'Stock Out', path: '/stock-outs' },
        { label: 'Transfers', path: '/stock-transfers' },
        { label: 'Adjustments', path: '/stock-adjustments' },
        { label: 'Opname', path: '/stock-opnames' },
        { label: 'Movements', path: '/inventory-movements' },
        { label: 'Low Stock', path: '/low-stock' }
      ]
    };
  },
  computed: {
    isLoggedIn() {
      return Boolean(localStorage.getItem('token'));
    },
    userRole() {
      const user = JSON.parse(localStorage.getItem('user') || '{}');
      return user.roleName || 'Warehouse';
    }
  },
  methods: {
    logout() {
      localStorage.removeItem('token');
      localStorage.removeItem('user');
      this.$router.push('/login');
    }
  }
};
</script>
