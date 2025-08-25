<template>
  <div class="home-container"></div>
    
    <div class="left-panel">
      <input type="text" placeholder="Filter" v-model="filterTerm" class="filter-bar" />

    <div class="nav-icons">
      
      <div class="icon" v-on:click="loadView('destination')">
        <img :src="mapImg" alt="Destinations" />
        <p>destination</p>
      </div>
      
      <div class="icon" v-on:click="loadView('flight')">
        <img :src="globeImg" alt="Flights" />
        <p>flight</p>
      </div>
      
      <div class="icon" v-on:click="loadView('vehicle')">
        <img :src="vehicleImg" alt="Rental-Cars" />
        <p>agency</p>
      </div>
      
      <div class="icon" v-on:click="loadView('hotel')">
        <img :src="hotelImg" alt="Hotels" />
        <p>hotel</p>
      </div>
      
    </div>
  </div>
  
    <div class="right-panel">
      <transition name="fade" mode="out-in">

      <section v-if="!viewType" class="banner">
          <div class="welcome-section">
      <div class="welcome-text">
        <h2><span class="highlight">Welcome!!</span>to Your Travel Planner</h2>
        <p>Plan your trip in <span class="highlight">just</span>a few easy steps...</p>
        <button v-on:click="startPlanning" class="book-btn">BOOK NOW!!!</button>
      </div>
    </div>
    </section>

  <div v-else-if="viewType === 'destination'" class="display-panel">
      <h3>Destinations</h3>
      <template v-if="filteredItems.length">
        <ul>
          <li v-for="d in filteredItems" :key="d.destination_id">
            {{ d.city }} - {{ d.country }}
          </li>
        </ul>
      </template>
        <p v-else>No destinations found.</p>
    </div>

    <div v-else-if="viewType === 'flight'" class="display-panel">
      <h3>Flights</h3>
      <template v-if="filteredItems.length">
        <ul>
          <li v-for="f in filteredItems" :key="f.id">
            {{ f.airline }} 
          </li>
      </ul>
      </template>
      <p v-else>No flights found.</p>
    </div>

    <div v-else-if="viewType === 'vehicle'" class="display-panel">
      <h3>Rental Cars</h3>
      <template v-if="filteredItems.length">
        <ul>
          <li v-for="v in filteredItems" :key="v.id">
            {{ v.agency }} - {{ v.type }}
          </li>
        </ul>
      </template>
      <p v-else>No rental cars found.</p>
    </div>

    <div v-else-if="viewType === 'hotel'" class="display-panel">
      <h3>Hotels</h3>
      <template v-if="filteredItems.length">
        <ul>
          <li v-for="h in filteredItems" :key="h.id">
            {{ h.name }} - {{ h.address }}
          </li>
        </ul>
      </template>
      <p v-else>No hotels found.</p>
    </div>
  </transition>
  <p v-if="loading" class="loading">Loading...</p>
  <p v-if="error" class="error">{{ error }}</p>
  </div>
</template>

<script>
import DestinationService from '../services/DestinationService.js';
import FlightService from '../services/FlightService.js';
import VehicleService from '../services/VehicleService.js';
import HotelService from '../services/HotelService.js';
import globeImg from '../assets/globe.png';
import hotelImg from '../assets/building.png';
import vehicleImg from '../assets/vehicle.png';
import mapImg from '../assets/treasure-map.png';
import toast from '../components/Toast.vue';


export default {
  components: { toast },
  data() {
    return {
      destinations: [],
      flights: [],
      vehicles: [],
      hotels: [],
      viewType: null,
      filterTerm: '',
      token: localStorage.getItem('token'),
      loading: false,
      error: '',
      globeImg,
      hotelImg,
      vehicleImg,
      mapImg
    }
  },
  computed: {
    filteredItems() {
      const term = this.filterTerm.trim().toLowerCase();
      const source = {
        destination:  this.destinations,
        flight:       this.flights,
        vehicle:      this.vehicles,
        hotel:        this.hotels,
      } [this.viewType] || [];

      if (!term) return source;

      return source.filter(obj => {
        Object.values(obj).some(val => String(val).toLowerCase().includes(term))
      })
    }
  },
  methods: {
    loadView(type) {
      this.viewType = type;
      if (type === 'destination' && !this.destinations.length) {
        this.fetchDestinations();
      } else if (type === 'flight' && !this.flights.length) {
        this.fetchFlights();
      } else if (type === 'vehicle' && !this.vehicles.length) {
        this.fetchVehicles();
      } else if (type === 'hotel' && !this.hotels.length) {
        this.fetchHotels();
      }
    },
    fetchDestinations() {
      this.loading = true;
      this.error = '';
      DestinationService.getAllDestinations()
        .then(response => {
          this.destinations = response.data;
          this.loading = false;
        })
        .catch(error => {
          this.handleErrorResponse(error, 'fetching destinations');
          this.loading = false;
        });
    },
    fetchFlights() {
      this.loading = true;
      this.error = '';
      FlightService.getAllFlights()
        .then(response => {
          this.flights = response.data;
          this.loading = false;
        })
        .catch(error => {
          this.handleErrorResponse(error, 'fetching flights');
          this.loading = false;
        });
    },
    fetchVehicles() {
      this.loading = true;
      this.error = '';
      VehicleService.getAllVehicles()
        .then(response => {
          this.vehicles = response.data;
          this.loading = false;
        })
        .catch(error => {
          this.handleErrorResponse(error, 'fetching vehicles');
          this.loading = false;
        });
    },
    fetchHotels() {
      this.loading = true;
      this.error = '';
      HotelService.getAllHotels()
        .then(response => {
          this.hotels = response.data;
          this.loading = false;
        })
        .catch(error => {
          this.handleErrorResponse(error, 'fetching hotels');
          this.loading = false;
        });
    },
    startPlanning() {
      const token = this.$store.state.token;
      if (token) {
        this.$router.push({ name: 'destination' });
      } else {
        this.$router.push({ name: 'login' });
      }
    },
    handleErrorResponse(error, verb) {
      let message = `error ${verb} message.`;
      if (error?.response?.status === 404) {
        this.$router.push({ name: 'NotFoundView' })
        return;
      }
      else if (error?.response) {
        message += `Server responded: ${error.response.statusText || error.response.status}`;
      }
      else if (error?.request) {
        message += `Server could not be reached.`;
      }
      else if (error?.message) {
        message += `${error.message}`;
      }
      else {
        message += ` An unknown error occurred.`;
      }

      if (this. $toast) {
        this.$toast.error(message);
      }
      else if (this.$store) {
        this.$store.commit('SET_NOTIFICATION', {
          message: message,
          type: 'error'
        })
      } 
    }
  }
}
</script>

<style scoped>
  .home-container {
    display: flex;
    align-items: flex-start;
    background-color: white;
  }

  .left-panel {
    width: 20%;
    background-color: white;
    border-right: 3px solid #2f6689;
    display: flex;
    flex-direction: column;
    align-items: center;
    padding-top: 1rem;
  }

  .icon {
    display: flex;
    flex-direction: column;
    align-items: center;
    margin: 1rem;
    gap: 1.5rem;
    cursor: pointer;
  }

  .icon img {
    width: 40px;
    height: 40px;
    margin-bottom: -1rem;
  }

  .icon div {
    text-align: center;
    cursor: pointer;
  }

  .icon p {
    margin: 0.5rem 0 0;
    margin-bottom: 0.5rem;
    font-size: 0.8rem;
    color: #2f6689;
    font-weight: bold;
  }

  .filter-bar {
    margin-top: 1.2rem;
    margin-bottom: 1.5rem;
    padding: 0.5rem;
    width: 90%;
    border: 1px solid #ccc;
    border-radius: 5px;
  }
  .right-panel {
    flex: 1 1 80%;
    padding: 1rem;
    gap: 1rem;
    background-color: white;
    background-image: url('../assets/travel.avif');
    background-size: cover;
    background-position: center;
  }

  .banner {
    position: relative;
  }
  .welcome-text p,
  .welcome-text h2 {
    font-size: 2.1rem;
    font-weight: 600;
    font-family: monospace;
    gap: 0.5rem;
    margin: 6.5rem 0;
    margin-bottom: 3rem;
    color: #8cc7ec;
  }

  .highlight {
    background-color: #2f6689;
    color: white;
    padding: 0 0.4rem;
    font-weight: bold;
    border-radius: 5px;
    font-size: 2.2rem;
  }

  .book-btn {
    background-color: #2f6689;
    color: white;
    font-size: 1.3rem;
    padding: 0.8rem 1.2rem;
    border: none;
    border-radius: 8px;
    cursor: pointer;
    margin-top: 1rem;
    transition: background-color 0.3s ease;
    font-weight: bold;
  }

  .book-btn:hover {
    background-color: lightgray;
    color: green;
  }
  .display-panel {
    background: white;
    padding: 1.5rem;
    width: 100%;
    height: 40rem;
    border-radius: 10px;
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
  }
  .display-panel h3 {
    margin-top: 0;
    color: #2f6689;
    font-size: 2.8rem;
    font-weight: 700;
    font-family: 'Poppins', sans-serif;
  }
  .display-panel li {
    color: #7faecc;
    font-weight: 400;
    font-size: x-large;
    font-family: 'Courier New', Courier, monospace;
  }
  @media (max-width: 768px) {
    .home-container {
      flex-direction: column;
    }
    .left-panel {
      width: 100%;
      border-right: none;
      border-bottom: 3px solid #2f6689;
    }
    .right-panel {
      width: 100%;
    }
  }
</style>