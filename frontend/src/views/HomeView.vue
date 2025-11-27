<template>
  <div class="home">
    <img alt="Vortex logo" width="250px" src="../assets/logo_schwarz.png" />
    <HelloWorld msg="Welcome to my small Webstore" />
  </div>
</template>

<script lang="ts">
import { defineComponent } from "vue";
import HelloWorld from "@/components/HelloWorld.vue"; // @ is an alias to /src

export default defineComponent({
  name: "HomeView",
  components: {
    HelloWorld,
  },
});
</script>
