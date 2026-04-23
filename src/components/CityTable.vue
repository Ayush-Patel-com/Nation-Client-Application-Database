<script setup>
import { ref, onMounted, computed } from "vue";
import { fetchCities } from "../api/cityAPI";
import CityRow from "../components/CityRow.vue";

const cities = ref([]);
const links = ref({});
const errorMessage = ref("");
const successMessage = ref("");
const sortOption = ref("id");
const currentPage = ref(0);
const pageSize = ref(10);
const totalPages = ref(0);
const totalItems = ref(0);

const fetchingCities = async (link = "", page = currentPage.value, size = pageSize.value) => {
  try {
    console.log("Fetching cities with:", { link, page, size });
    const { cities: fetchedCities, links: fetchedLinks, page: pageInfo } = await fetchCities(link, page, size);

    console.log("Received data:", {
      cities: fetchedCities,
      links: fetchedLinks,
      pageInfo
    });

    cities.value = fetchedCities;
    links.value = fetchedLinks;

    if (pageInfo) {
      currentPage.value = pageInfo.number;
      totalPages.value = pageInfo.totalPages;
      totalItems.value = pageInfo.totalElements;
    }

    successMessage.value = `Showing ${fetchedCities.length} cities`;
    errorMessage.value = "";
  } catch (error) {
    console.error("Detailed error:", error);
    console.error("Error response:", error.response);
    errorMessage.value = error.message || "Failed to load cities. Please check your connection.";
    successMessage.value = "";
  }
};

const navigate = async (direction) => {
  if (!links.value[direction]) return;
  const link = links.value[direction].href;

  if (direction == 'next') {
    currentPage.value++;
  } else if (direction == 'prev') {
    currentPage.value--;
  } else if (direction == 'first') {
    currentPage.value = 0;
  } else if (direction == 'last') {
    currentPage.value = totalPages.value - 1;
  }

  await fetchingCities(link, currentPage.value, pageSize.value);
};


const updatePageSize = async () => {
  currentPage.value = 0; 
  await fetchingCities("", currentPage.value, pageSize.value);
};

const sortedCities = computed(() => {
  return [...cities.value].sort((a, b) => {
    if (sortOption.value === "id") {
      return a.cityId - b.cityId;
    } else if (sortOption.value === "name") {
      return a.cityName.localeCompare(b.cityName);
    } else if (sortOption.value === "country") {
      return a.countryName.localeCompare(b.countryName);
    }
    return 0;
  });
});

onMounted(() => fetchingCities("", currentPage.value, pageSize.value));
</script>

<template>
  <div>
    <h2>City Table</h2>

    <div v-if="successMessage" class="success">{{ successMessage }}</div>
    <div v-if="errorMessage" class="error">{{ errorMessage }}</div>

    <!-- Sorting Options -->
    <div>
      <label for="sort">Sort by:</label>
      <select id="sort" v-model="sortOption">
        <option value="id">ID</option>
        <option value="name">Name</option>
        <option value="country">Country</option>
      </select>
    </div>

    <!-- Page Size Selector -->
    <div>
      <label for="pageSize">Items per page:</label>
      <select id="pageSize" v-model="pageSize" @change="updatePageSize">
        <option value="5">5</option>
        <option value="10">10</option>
        <option value="20">20</option>
      </select>
    </div>

    <table v-if="cities.length">
      <thead>
        <tr>
          <th>Id</th>
          <th>City</th>
          <th>Country</th>
        </tr>
      </thead>
      <tbody>
        <CityRow v-for="city in sortedCities" :key="city.cityId" :city="city" />
      </tbody>
    </table>
    <p v-else>No cities found.</p>

    <div>
      <button @click="navigate('first')" :disabled="!links.first">First</button>
      <button @click="navigate('last')" :disabled="!links.last">Last</button>
      <button @click="navigate('prev')" :disabled="!links.prev">Previous</button>
      <button @click="navigate('next')" :disabled="!links.next">Next</button>
    </div>
  </div>
</template>

<style scoped>
h2 {
  color: #007bff;
}

table {
  border: 2px solid #007bff;
}

th,
td {
  border-color: #007bff;
}
</style>
