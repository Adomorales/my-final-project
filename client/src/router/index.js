import { createRouter as createRouter, createWebHistory } from 'vue-router'
import { useStore } from 'vuex'

// Import components
import TravelHomeView from '../views/TravelHomeView.vue'
import LoginView from '../views/LoginView.vue'
import LogoutView from '../views/LogoutView.vue'
import RegisterView from '../views/RegisterView.vue'
import DestinationView from '../views/DestinationView.vue'
import FlightView from '../views/FlightView.vue'
import VehicleView from '../views/VehicleView.vue'
import HotelView from '../views/HotelView.vue'
import SummaryView from '../views/SummaryView.vue'
import NotFoundView from '../views/NotFoundView.vue'


/**
 * The Vue Router is used to "direct" the browser to render a specific view component
 * inside of App.vue depending on the URL.
 *
 * It also is used to detect whether or not a route requires the user to have first authenticated.
 * If the user has not yet authenticated (and needs to) they are redirected to /login
 * If they have (or don't need to) they're allowed to go about their way.
 */


const routes = [
    {
      path: '/',
      name: 'home',
      component: TravelHomeView,
      meta: {
        requiresAuth: false
      }
    },
    {
      path: "/login",
      name: "login",
      component: LoginView,
      meta: {
        requiresAuth: false
      }
    },
    {
      path: "/logout",
      name: "logout",
      component: LogoutView,
      meta: {
        requiresAuth: false
      }
    },
    {
      path: "/register",
      name: "register",
      component: RegisterView,
      meta: {
        requiresAuth: false
      }
    },
    {
      path: "/not-found",
      name: "NotFoundView",
      component: NotFoundView,
      meta: {
        requiresAuth: false
      }
    },
    {
      path: "/destination",
      name: "destination",
      component: DestinationView,
      meta: {
        requiresAuth: true
      }
    },
    {
      path: "/flight",
      name: "flight",
      component: FlightView,
      meta: {
        requiresAuth: true
      }
    },
    {
      path: "/vehicle",
      name: "vehicle",
      component: VehicleView,
      meta: {
        requiresAuth: true
      }
    },
    {
      path: "/hotel",
      name: "hotel",
      component: HotelView,
      meta: {
        requiresAuth: true
      }
    },
    {
      path: "/summary",
      name: "summary",
      component: SummaryView,
      meta: {
        requiresAuth: true
      }
    }
  ];

// Create the router
const router = createRouter({
  history: createWebHistory(),
  routes: routes
});

router.beforeEach((to) => {

  // Get the Vuex store
  const store = useStore();


  // Determine if the route requires Authentication
  const requiresAuth = to.matched.some(x => x.meta.requiresAuth);

  // If it does and they are not logged in, send the user to "/login"
  if (requiresAuth && store.state.token === '') {
    return {name: "login"};
  }
  // Otherwise, do nothing and they'll go to their next destination
});


router.beforeEach((to, from, next) => {
  const store = useStore();
  store.commit('SET_LOADING', true)
  next()
});

router.afterEach(() => {
  const store = useStore();
  setTimeout(() => {
    store.commit('SET_LOADING', false)
  }, 500)
})

export default router;
