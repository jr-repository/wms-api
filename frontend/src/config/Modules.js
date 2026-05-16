export const modules = {
  warehouses: {
    title: 'Warehouse Management',
    path: '/warehouses',
    fields: ['code', 'name', 'address', 'managerName', 'active']
  },
  products: {
    title: 'Product Management',
    path: '/products',
    fields: ['sku', 'name', 'categoryId', 'warehouseId', 'quantity', 'minimumStock', 'price']
  },
  categories: {
    title: 'Category Management',
    path: '/categories',
    fields: ['name', 'description']
  },
  suppliers: {
    title: 'Supplier Management',
    path: '/suppliers',
    fields: ['name', 'phone', 'email', 'address']
  },
  customers: {
    title: 'Customer Management',
    path: '/customers',
    fields: ['name', 'phone', 'email', 'address']
  },
  users: {
    title: 'User Management',
    path: '/users',
    fields: ['fullName', 'username', 'email', 'password', 'roleId', 'active']
  },
  roles: {
    title: 'Role Management',
    path: '/roles',
    fields: ['name', 'displayName']
  },
  stockIns: {
    title: 'Stock In',
    path: '/stock-ins',
    fields: ['productId', 'warehouseId', 'supplierId', 'quantity', 'transactionDate', 'referenceNumber', 'notes']
  },
  stockOuts: {
    title: 'Stock Out',
    path: '/stock-outs',
    fields: ['productId', 'warehouseId', 'customerId', 'quantity', 'transactionDate', 'referenceNumber', 'notes']
  },
  stockTransfers: {
    title: 'Stock Transfer',
    path: '/stock-transfers',
    fields: ['productId', 'fromWarehouseId', 'toWarehouseId', 'quantity', 'transactionDate', 'referenceNumber', 'notes']
  },
  stockAdjustments: {
    title: 'Stock Adjustment',
    path: '/stock-adjustments',
    fields: ['productId', 'warehouseId', 'adjustmentType', 'quantity', 'transactionDate', 'reason']
  },
  stockOpnames: {
    title: 'Stock Opname',
    path: '/stock-opnames',
    fields: ['productId', 'warehouseId', 'physicalQuantity', 'opnameDate', 'notes']
  },
  lowStock: {
    title: 'Low Stock Alert',
    path: '/low-stock',
    fields: ['sku', 'name', 'quantity', 'minimumStock', 'warehouseName']
  }
};
