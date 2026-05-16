<template>
  <section>
    <div class="page-header">
      <div>
        <h1>Dashboard Summary</h1>
        <p>Warehouse operation snapshot</p>
      </div>
      <button @click="loadSummary">Refresh</button>
    </div>

    <div class="summary-grid">
      <article v-for="card in cards" :key="card.label" class="summary-card">
        <span>{{ card.label }}</span>
        <strong>{{ card.value }}</strong>
      </article>
    </div>

    <section class="panel">
      <h2>Low Stock Alert</h2>
      <table>
        <thead>
          <tr>
            <th>SKU</th>
            <th>Name</th>
            <th>Warehouse</th>
            <th>Qty</th>
            <th>Minimum</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="item in lowStock" :key="item.id">
            <td>{{ item.sku }}</td>
            <td>{{ item.name }}</td>
            <td>{{ item.warehouseName }}</td>
            <td>{{ item.quantity }}</td>
            <td>{{ item.minimumStock }}</td>
          </tr>
        </tbody>
      </table>
    </section>
  </section>
</template>

<script>
import { ApiService } from '../services/ApiService';

export default {
  data() {
    return {
      summary: {},
      lowStock: []
    };
  },
  computed: {
    cards() {
      return [
        { label: 'Products', value: this.summary.totalProducts || 0 },
        { label: 'Warehouses', value: this.summary.totalWarehouses || 0 },
        { label: 'Suppliers', value: this.summary.totalSuppliers || 0 },
        { label: 'Customers', value: this.summary.totalCustomers || 0 },
        { label: 'Low Stock', value: this.summary.lowStockProducts || 0 },
        { label: 'Movements', value: this.summary.inventoryMovements || 0 }
      ];
    }
  },
  mounted() {
    this.loadSummary();
  },
  methods: {
    async loadSummary() {
      this.summary = await ApiService.list('/dashboard/summary');
      this.lowStock = await ApiService.list('/low-stock');
    }
  }
};
</script>
