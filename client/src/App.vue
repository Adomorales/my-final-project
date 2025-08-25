<template>
  <div id="travel-app">

    <header class="app-section">
      <div class="title-text">
        <h1>--- Travel Planner ---</h1>
        <p class="subtitle">Your Destination Starts Here</p>
      </div>
      <div class="title-section">
        <img class="img-head" src="./assets/Travel-Logo-Image.png" alt="Travel">
      </div>

    <nav class="nav-buttons">
      
      <router-link v-if="!token && isHomePage" :to="{ name: 'register' }">
      <button>New Account</button></router-link>
      <router-link :to="{ name: 'home' }"><button>Home</button></router-link>
      <router-link v-if="!isHomePage" :to="{ name: 'summary' }"><button>Cart</button></router-link>
      <router-link v-if="!token && isHomePage" :to="{ name: 'login' }"><button>Sign In</button></router-link>
      <router-link :to="{ name: 'logout' }" v-if="token" class="logout-icon">
        <img :src="LogoutImg" v-on:click="loadView('logout')" alt="logout" />
        </router-link>

    </nav>
</header>

      <main>
        <router-view />
      </main>

    <SummaryBar v-if="hasCostItems && !isHomePage" />

    <footer>
      &copy; Travel Planner 2025 All rights reserved
    </footer>
  </div>

</template>

<script>
import LogoutImg from './assets/logout.png'
import SummaryBar from './components/SummaryBar.vue'
import LoadingSpinner from './components/LoadingSpinner.vue'
import { useStore } from 'vuex'
import { useRoute } from 'vue-router'
import { computed } from 'vue'

export default {
  components: { SummaryBar },
  setup() {
    const store = useStore();
    const router = useRoute();
    
    const isHomePage = computed(() => router.name === 'home')

    const hasCostItems = computed(() => {
      const storage = store.state;
      return !!(
      (storage.selectedDestination && storage.selectedDestination.cost > 0) ||
      (storage.selectedFlight && storage.selectedFlight.cost > 0) ||
      (storage.selectedVehicle && storage.selectedVehicle.cost > 0) ||
      (storage.selectedHotel && storage.selectedHotel.cost > 0)
      );
    });

    return {
      store, 
      isHomePage, 
      hasCostItems,
      token: store.state.token,
      loading: store.state.loading,
      LogoutImg
    }
    
  },
  

} 

</script>

<style scoped>
  .app-section {
    display: flex;
    justify-content: space-between;
    align-items: center;
    background-color: white;
    padding: 1rem 2rem;
    color: #2f6689;
    border-bottom: 2px solid #2f6689;
  }

  .title-section {
    display: flex;
    align-items: center;
    gap: 1rem;
}

.title-text {
  display: flex;
  align-items: center;
  flex-direction: column;
  gap: 1rem;
}

.title-text h1 {
    font-size: 1.5rem;
    color: #2f6689;
    align-self: center;
    margin-bottom: -1rem;
}

.title-text .subtitle {
    font-size: 2rem;
    font-weight: bold;
    color: #2f6689;
    margin-top: 0.2rem;
}

  .img-head {
    width: 190px;
    height: 190px;
    transition: transform 0.3s;

  }

  .nav-buttons {
    display: flex;
    align-items: flex-end;
    gap: 1rem;
    font-size: small;
  }

  .nav-buttons button,
  .nav-buttons img {
    cursor: pointer;
    font-size: 0.9rem;
  }

  .nav-buttons button {
    background-color: transparent;
    color: #2f6689;
    border: 2px solid #2f6689;
    border-radius: 6px;
    padding: 0.5rem 1rem;
    font-weight: bold;
    transition: background-color 0.3s;
  }

  .nav-buttons button:hover {
    background-color: #2f6689;
    color: white;
  }

  .logout-icon {
    width: 48px;
    height: 28px;
    cursor: pointer;
    border-radius: 50%;
    margin-bottom: 1rem;
  }

  @keyframes load {
    0% { width: 0%; }
    50% { width: 80%; }
    100% { width: 100%; }
  }

  footer {
    display: flex;
    justify-content: end;
    color: #4e7e94;
  }

  @media screen and (max-width: 768px) {
    .title-section h1 {
      font-size: 1.4rem;
    }
    .subtitle {
      font-size: 0.9rem;
    }
    .nav-buttons button {
      font-size: 0.9rem;
      padding: 0.4rem 0.8rem;
    }
    .logout-icon {
      width: 28px;
      height: 28px;
    }
  } 
</style>