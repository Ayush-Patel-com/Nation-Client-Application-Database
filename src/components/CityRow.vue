<template>
  <tr>
    <td>{{ city.cityId }}</td>
    <td>
      <a href="#" @click.prevent="showCityJson(city)" class="city-link">
        {{ city.cityName }}
      </a>
    </td>
    <td>{{ city.countryName }}</td>
  </tr>
</template>

<script setup>
const props = defineProps({
  city: Object
});

//This function helps to get the indivudal city data in json
const showCityJson = (city) => {
  const cityId = city.cityId || city._links.self.href.split('/').pop();
  window.open(`http://localhost:8081/api/cities/${cityId}`, '_blank');
};
</script>

<style scoped>
.city-link {
  color: blue;
  text-decoration: underline;
  cursor: pointer;
}
.city-link:hover {
  color: darkblue;
}
</style>