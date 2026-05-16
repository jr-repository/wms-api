<template>
  <section class="login-page">
    <form class="login-card" @submit.prevent="login">
      <h1>WMS API</h1>
      <p>Warehouse dashboard login</p>
      <label>
        Username
        <input v-model="form.username" required />
      </label>
      <label>
        Password
        <input v-model="form.password" type="password" required />
      </label>
      <button type="submit" :disabled="loading">{{ loading ? 'Signing in...' : 'Login' }}</button>
      <span v-if="error" class="error">{{ error }}</span>
    </form>
  </section>
</template>

<script>
import { ApiService } from '../services/ApiService';

export default {
  data() {
    return {
      form: { username: 'admin', password: 'admin123' },
      loading: false,
      error: ''
    };
  },
  methods: {
    async login() {
      this.loading = true;
      this.error = '';
      try {
        const data = await ApiService.login(this.form);
        localStorage.setItem('token', data.token);
        localStorage.setItem('user', JSON.stringify(data.user));
        this.$router.push('/dashboard');
      } catch (error) {
        this.error = error.message;
      } finally {
        this.loading = false;
      }
    }
  }
};
</script>
