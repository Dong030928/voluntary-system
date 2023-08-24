import { createRouter, createWebHistory } from "vue-router";

const routes = [
  {
    path: "/",
    component: () => import("../components/Main.vue"),
    children: [
      {
        path: "/",
        component: () => import("../views/Index.vue"),
      },
      {
        path: "/index",
        name: "index",
        component: () => import("../views/Index.vue"),
      },
      {
        path: "/school",
        component: () => import("../views/School.vue"),
      },
      {
        path: "/schooldata/index/:id",
        name: "schooldata",
        component: () => import("../views/SchoolData.vue"),
      },
      {
        path: "/major",
        component: () => import("../views/Major.vue"),
      },
      {
        path: "/majordata/index/:id",
        name: "majordata",
        component: () => import("../views/MajorData.vue"),
      },
      {
        path: "/expert",
        component: () => import("../views/expert.vue"),
      },
      {
        path: "/volunteer",
        component: () => import("../views/volunteer.vue"),
      },
      {
        path: "/myvl",
        component: () => import("../views/MyVolunteerList.vue"),
      },
      {
        path: "/about",
        component: () => import("../views/About.vue"),
      },
      {
        path: "/coop",
        component: () => import("../views/Index.vue"),
      },
      {
        path: "/login",
        component: () => import("../views/login.vue"),
      },
    ],
  },
  {
    path: "/login",
    component: () => import("../views/login.vue"),
  },
  {
    path: "/:pathMatch(.*)",
    component: () => import("../views/Forbidden.vue"),
  },
];

const router = createRouter({
  routes,
  history: createWebHistory(),
});
export default router;
