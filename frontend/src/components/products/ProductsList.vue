<template>
  <div class="products-container">
    <div v-if="loading" class="status">🔄 Produkte werden geladen…</div>
    <div v-else-if="error" class="status error">❌ {{ error }}</div>

    <div v-else class="products-grid">
      <div v-for="p in products" :key="p.id" class="product-card">
        <h3>{{ p.name }}</h3>
        <p class="price">{{ p.price }} €</p>
        <button>In den Warenkorb</button>
      </div>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref, onMounted } from "vue";
import { fetchProducts } from "@/api/products.ts";

const products = ref([]);
const loading = ref(true);
const error = ref(null);

onMounted(async () => {
  try {
    products.value = await fetchProducts();
  } catch (err) {
    error.value = err.message;
  } finally {
    loading.value = false;
  }
});
</script>

<script lang="ts">
import { defineComponent } from "vue";

export default defineComponent({
  name: "ProductsList",
});
</script>

<style scoped>
.products-container {
  max-width: 900px;
  margin: 0 auto;
  padding: 1rem;
  font-family: system-ui, sans-serif;
}

.status {
  text-align: center;
  padding: 1rem 0;
  font-size: 1.2rem;
}

.status.error {
  color: #c00;
}

.products-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(180px, 1fr));
  gap: 1rem;
}

.product-card {
  background: #fff;
  border-radius: 8px;
  padding: 1rem;
  border: 1px solid #eee;
  box-shadow: 0 2px 5px rgba(0, 0, 0, 0.06);
  transition: transform 0.15s ease;
}

.product-card:hover {
  transform: translateY(-3px);
}

.price {
  font-weight: bold;
  margin: 0.5rem 0 1rem;
}

button {
  width: 100%;
  padding: 0.5rem;
  border: none;
  background: #ff8000ff;
  color: white;
  cursor: pointer;
  border-radius: 4px;
  font-size: 0.9rem;
}

button:hover {
  background: #e27100ff;
}
</style>
