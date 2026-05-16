<template>
  <section>
    <div class="page-header">
      <div>
        <h1>{{ config.title }}</h1>
        <p>{{ records.length }} records</p>
      </div>
      <button v-if="!readonly" @click="startCreate">New</button>
    </div>

    <form v-if="showForm && !readonly" class="panel form-grid" @submit.prevent="save">
      <label v-for="field in config.fields" :key="field">
        {{ label(field) }}
        <select v-if="field === 'adjustmentType'" v-model="form[field]" required>
          <option value="INCREASE">INCREASE</option>
          <option value="DECREASE">DECREASE</option>
        </select>
        <select v-else-if="field === 'name' && moduleKey === 'roles'" v-model="form[field]" required>
          <option value="ROLE_ADMIN">ROLE_ADMIN</option>
          <option value="ROLE_WAREHOUSE_MANAGER">ROLE_WAREHOUSE_MANAGER</option>
          <option value="ROLE_WAREHOUSE_STAFF">ROLE_WAREHOUSE_STAFF</option>
        </select>
        <input v-else :type="inputType(field)" v-model="form[field]" :required="isRequired(field)" />
      </label>
      <div class="form-actions">
        <button type="button" class="secondary" @click="cancel">Cancel</button>
        <button type="submit">Save</button>
      </div>
    </form>

    <section class="panel">
      <table>
        <thead>
          <tr>
            <th v-for="column in columns" :key="column">{{ label(column) }}</th>
            <th v-if="!readonly">Action</th>
          </tr>
        </thead>
        <tbody>
          <tr v-for="record in records" :key="record.id">
            <td v-for="column in columns" :key="column">{{ record[column] }}</td>
            <td v-if="!readonly" class="row-actions">
              <button class="secondary" @click="edit(record)">Edit</button>
              <button class="danger" @click="remove(record.id)">Delete</button>
            </td>
          </tr>
        </tbody>
      </table>
      <p v-if="error" class="error">{{ error }}</p>
    </section>
  </section>
</template>

<script>
import { ApiService } from '../services/ApiService';
import { modules } from '../config/Modules';

export default {
  props: {
    moduleKey: { type: String, required: true },
    readonly: { type: Boolean, default: false }
  },
  data() {
    return {
      records: [],
      form: {},
      showForm: false,
      error: ''
    };
  },
  computed: {
    config() {
      return modules[this.moduleKey];
    },
    columns() {
      const first = this.records[0];
      if (!first) {
        return this.config.fields;
      }
      return Object.keys(first).filter((key) => !['password'].includes(key));
    }
  },
  watch: {
    moduleKey() {
      this.showForm = false;
      this.load();
    }
  },
  mounted() {
    this.load();
  },
  methods: {
    async load() {
      this.error = '';
      this.records = await ApiService.list(this.config.path);
    },
    startCreate() {
      this.form = {};
      this.config.fields.forEach((field) => {
        this.form[field] = this.defaultValue(field);
      });
      this.showForm = true;
    },
    edit(record) {
      this.form = { ...record };
      this.showForm = true;
    },
    async save() {
      try {
        const payload = this.normalize(this.form);
        if (this.form.id) {
          await ApiService.update(this.config.path, this.form.id, payload);
        } else {
          await ApiService.create(this.config.path, payload);
        }
        this.cancel();
        await this.load();
      } catch (error) {
        this.error = error.message;
      }
    },
    async remove(id) {
      await ApiService.remove(this.config.path, id);
      await this.load();
    },
    cancel() {
      this.form = {};
      this.showForm = false;
    },
    normalize(source) {
      const payload = {};
      this.config.fields.forEach((field) => {
        const value = source[field];
        if (value === '' && !field.endsWith('Id')) {
          payload[field] = null;
        } else if (field.endsWith('Id') || ['quantity', 'minimumStock', 'physicalQuantity'].includes(field)) {
          payload[field] = value === '' ? null : Number(value);
        } else if (field === 'price') {
          payload[field] = Number(value || 0);
        } else if (field === 'active') {
          payload[field] = value === true || value === 'true';
        } else {
          payload[field] = value;
        }
      });
      return payload;
    },
    label(field) {
      return field.replace(/([A-Z])/g, ' $1').replace(/^./, (text) => text.toUpperCase());
    },
    inputType(field) {
      if (field.includes('Date')) return 'date';
      if (field === 'password') return 'password';
      if (field.endsWith('Id') || ['quantity', 'minimumStock', 'physicalQuantity', 'price'].includes(field)) return 'number';
      if (field === 'active') return 'text';
      return 'text';
    },
    isRequired(field) {
      return !['address', 'phone', 'email', 'notes', 'reason', 'referenceNumber', 'supplierId', 'customerId', 'password'].includes(field);
    },
    defaultValue(field) {
      if (field.includes('Date')) {
        return new Date().toISOString().slice(0, 10);
      }
      if (field === 'active') {
        return true;
      }
      if (field === 'adjustmentType') {
        return 'INCREASE';
      }
      return '';
    }
  }
};
</script>
