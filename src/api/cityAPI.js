import axios from "axios";

export const fetchCities = async (link = "", page = 0, size = 10) => {
  try {
    const url = link || `http://localhost:8081/api/cities?page=${page}&size=${size}`;
    
    const response = await axios.get(url);
    console.log("Fetched Cities:", response.data);

    const cityList = response.data._embedded?.cityList || [];
    const links = response.data._links;

    return {
      cities: cityList.map(city => ({
        cityId: city.cityId,
        cityName: city.cityName,
        countryName: city.country?.name || "Unknown",
        cityLink: city._links?.self?.href || ""
      })),
      links: links
    };
  } catch (error) {
    console.error("Error fetching Cities:", error);
    if (error.response) {
      console.error("Response data:", error.response.data);
      console.error("Response status:", error.response.status);
    } else if (error.request) {
      console.error("No response received:", error.request);
    } else {
      console.error("Error message:", error.message);
    }
    throw new Error("Failed to load cities. Please check your connection.");
  }
};
