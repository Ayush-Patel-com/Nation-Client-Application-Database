import { createRouter, createWebHistory} from "vue-router";
import CityManager from "./components/CityManager.vue";
import CityTable from "./components/CityTable.vue";

const routes = [
    {path: "/", component: CityManager},
    {path: "/table", component: CityTable}
];

const router = createRouter({
    history:createWebHistory(),
    routes
});

export default router;