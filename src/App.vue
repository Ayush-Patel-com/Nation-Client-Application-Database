<script setup>
import Navbar from './components/Navbar.vue';
</script>

<template>
  <div class="app">
    <Navbar />
    <div class="content">
      <router-view></router-view>
    </div>
    <!-- <CityManager /> -->
  </div>
</template>

<style>
body {
  font-family: Arial, sans-serif;
  background-color: #f4f4f9;
  color: #333;
  margin: 0;
  padding: 0;
}

.app {
  text-align: center;
  padding: 20px;
}

.content {
  margin-top: 70px;
}

header {
  display: flex;
  justify-content: center;
  gap: 2rem;
  margin-top: 2rem;
}

nav {
  background-color: #444;
  padding: 1rem;
}

nav a {
  color: white;
  text-decoration: none;
  font-size: 1.2rem;
  margin: 0 1rem;
}

nav a:hover {
  text-decoration: underline;
}

.error {
  color: red;
  margin: 10px 0;
}

.success {
  color: green;
  margin: 10px 0;
}

.button-container {
  display: flex;
  justify-content: center;
  gap: 10px; 
  margin-top: 20px;
}

button {
  padding: 10px 20px;
  cursor: pointer;
  background-color: #007bff;
  color: white;
  border: none;
  border-radius: 5px;
  transition: background-color 0.3s;
}

button:hover {
  background-color: #0056b3;
}
button:hover {
  background-color: #0056b3;
}

table {
  width: 100%;
  border-collapse: collapse;
  margin-top: 1rem;
  background-color: white;
}

th, td {
  padding: 12px;
  text-align: left;
  border: 1px solid #ddd;
}

th {
  background-color: #007bff;
  color: white;
}

tr:hover {
  background-color: #f1f1f1;
}

input {
  padding: 10px;
  margin: 5px 0;
  width: calc(100% - 22px);
  border: 1px solid #ccc;
  border-radius: 5px;
}
</style>

