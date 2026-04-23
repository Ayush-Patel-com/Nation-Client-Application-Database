<script setup>
import { ref, onMounted } from "vue";
import axios from "axios";

//const cities = ref([]);
const newCity = ref({ cityName: "", population: 0, province: "" });
const selectedCountry = ref({ name: "" });
const errorMessage = ref("");
const successMessage = ref("");
const fetchedData = ref([]);
const dataTitle = ref("");

const fetchData = async (endpoint, title) => {
  try {
    const response = await axios.get(`http://localhost:8081/api/${endpoint}`);
    console.log(`Fetched ${title}:`, response.data);

    //Convert the array data into the list form for fetch cities
    if (response.data._embedded) {
      fetchedData.value = Object.values(response.data._embedded)[0];
    } else if (Array.isArray(response.data)) {
      fetchedData.value = response.data;
    } else {
      fetchedData.value = [];
    }
    

    dataTitle.value = title;
    successMessage.value = `Successfully retrieved ${title} data.`;
    errorMessage.value = "";
  } catch (error) {
    console.error(`Error fetching ${title}:`, error);
    errorMessage.value = `Failed to load ${title}. Please check your connection or try again later.`;
    successMessage.value = "";
  }
};

const fetchCities = () => fetchData('cities', "Cities");


const addCityToCountry = async () => {
  if (!newCity.value.cityName || !selectedCountry.value.name) {
    errorMessage.value = "City name and country are required.";
    return;
  }

  try {
    const response = await axios.post(`http://localhost:8081/api/countries/${selectedCountry.value.name}`,newCity.value
    );

    console.log("City added:", response.data);
    successMessage.value = `The city '${newCity.value.cityName}' has been successfully added to '${selectedCountry.value.name}'.`;
    errorMessage.value = "";
    newCity.value = { cityName: "", population: 0, province: "" };
    selectedCountry.value = { name: "" };
    fetchCities();
  } catch (error) {
    console.error("Error adding city:", error);
    errorMessage.value = `Unable to add the city. Please verify the details and try again.`;
    successMessage.value = "";
  }
};



onMounted(fetchCities);
</script>

<template>
  <div>
    <h2>City Manager</h2>

    <div v-if="successMessage" class="success">{{ successMessage }}</div>
    <div v-if="errorMessage" class="error">{{ errorMessage }}</div>

    <form @submit.prevent="addCityToCountry">
      <input v-model="newCity.cityName" placeholder="City Name" required />
      <input v-model="newCity.population" type="number" placeholder="Population" required />
      <input v-model="newCity.province" placeholder="Province" required />
      <input v-model="selectedCountry.name" placeholder="Country Name" required />
      <button type="submit">Add City</button>
    </form>

    <div class="button-container">
      <button @click="fetchCities">Fetch Cities</button>
      <button @click="fetchData('countries', 'Countries')">Fetch Countries</button>
      <button @click="fetchData('continents', 'Continents')">Fetch Continents</button>
      <button @click="fetchData('regions', 'Regions')">Fetch Regions</button>
    </div>

    <h3 v-if="fetchedData.length">{{ dataTitle }}</h3>
    <table v-if="fetchedData.length">
      <thead>
        <tr>
          <th v-for="(value, key) in (fetchedData[0] || {})" :key="key">{{ key }}</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="item in fetchedData" :key="item.id">
          <td v-for="(value, key) in item" :key="key">
            {{ value }}
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<style scoped>
h2 {
  color: #007bff;
}

form {
  display: flex;
  flex-direction: column;
  align-items: center;
}

input {
  width: 80%;
}

button {
  width: auto;
}

.button-container {
  display: flex;
  justify-content: center;
  gap: 10px;
  margin-top: 20px;
}
</style>
