<script setup>
import { RouterLink } from "vue-router";
</script>

<template>
  <nav>
    <RouterLink to="/">Home</RouterLink>
    <RouterLink to="/table">City View</RouterLink>
  </nav>
</template>

<style scoped>
nav {
  background-color: #007bff;
}

nav a {
  color: white;
}

nav a:hover {
  color: #ddd;
}
</style>

