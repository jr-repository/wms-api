<template>
  <section>
    <div class="page-header">
      <div>
        <h1>Inventory Movement History</h1>
        <p>{{ records.length }} movements</p>
      </div>
      <button @click="load">Refresh</button>
    </div>
    <section class="panel">
      <table>
        <thead>
          <tr>
            <th>Product</th>
            <th>Warehouse</th>
            <th>Type</th>
            <th>Qty</th>
            <th>Balance</th>
            <th>Date</th>
            <th>Reference</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="record in records" :key="record.id">
            <td>{{ record.productName }}</td>
            <td>{{ record.warehouseName }}</td>
            <td>{{ record.movementType }}</td>
            <td>{{ record.quantity }}</td>
            <td>{{ record.balanceAfter }}</td>
            <td>{{ record.movementDate }}</td>
            <td>{{ record.referenceNumber }}</td>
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
      records: []
    };
  },
  mounted() {
    this.load();
  },
  methods: {
    async load() {
      this.records = await ApiService.list('/inventory-movements');
    }
  }
};
</script>
