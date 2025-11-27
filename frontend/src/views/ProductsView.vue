<template>
  <div class="products">
    <h1>Products</h1>
    <ProductsList />
  </div>
</template>

<script lang="ts">
import { defineComponent } from "vue";
import ProductsList from "@/components/products/ProductsList.vue";

export default defineComponent({
  name: "ProductsView",
  components: {
    ProductsList,
  },
});
</script>
