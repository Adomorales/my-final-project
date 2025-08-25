<template>
  <div class="booking-page">
    
    <section class="left-panel">
      <div class="header">Destination</div>
        <div class="city-field">
        <p><span class="tag">Select </span> City</p>
          <select class="city-select"
          v-model="selected" 
          v-on:change="onSelect">
            <option class="city-select" disabled :value="null">Select City</option>
            <option class="city-select"
            v-for="dest in destinations" 
            :key="dest.destination_id" 
            :value="dest">
            {{ dest.city }} ({{ dest.country }})
            </option>
          </select>
      </div>
    </section>

    <div class="divider"></div>

  <div class="right-panel">
    <div v-if="selected" class="display-panel">
    <h3>Destination Details:</h3>

    <p><strong>{{ selected.city }}</strong>, {{ selected.country }}</p>
  </div>
  
  <div v-else>
    <img :src="TravelGif" 
    alt="Animated Destination" 
    class="placeholder-image" />
  </div>

  </div>
  <div>
  <StepNavigation 
  :previousPath="'/'" 
  :nextPath="'/flight'" 
  :requiredKey="'selectedDestination'" />
  </div>
  </div>
  <toast
  :show="showToast"
  :message="toastMsg"
  :type="toastType"
  v-on:update:show="showToast = $event" />
</template>

<script>
import TravelGif from '../assets/destination-travel.gif';
import StepNavigation from '../components/StepNavigation.vue';
import DestinationService from '../services/DestinationService.js'
import { mapMutations } from 'vuex';
import toast from '../components/Toast.vue';

export default {
  components: { StepNavigation, toast },
  data() {
    return {
      destinations: [],
      selectedId: '',
      selected: null,
      TravelGif,
      showToast: false,
      toastMsg: '',
      toastType: 'info'
    }
  },
  created() {
    DestinationService.getAllDestinations().then(response => {
        this.destinations = response.data;
      })
      .catch(error => {
        if (error.response && error.response.status === 401) {
          this.notify('Unauthorized access.');
        } else if (error.message.includes('Network Error')) {
          alert('Network error: Check connection!');
        } else {
          this.notify('Unknown error.');
        }
      })
    },
  methods: {
    ...mapMutations(['SET_SELECTED_DESTINATION']),
    onSelect() {
      if (this.selected) {
        this.selected.cost = this.selected.cost ?? 1;
        this.SET_SELECTED_DESTINATION(this.selected);
      }
      else {
        this.SET_SELECTED_DESTINATION(null);
      }
    }
  },
    handleSelection() {
      const id = Number(this.selectedId);
      const dest = this.destinations.find(d => d.destination_id === id) || null;
      this.selected = dest;
      this.SET_SELECTED_DESTINATION(dest);
      
    },
    notify(message, type = 'info') {
      this.toastMsg = message;
      this.toastType = type;
      this.showToast = true;
  }
}
</script>

<style scoped>
  .booking-page {
    display: flex;
    align-items: flex-start;
    gap: 2rem;
    padding: 1.5rem 1rem 2rem;
  }
  .left-panel {
    flex: 1 1 45%;
    background: linear-gradient(180deg, white, #8dc8ec);
    position: relative;
    clip-path: inset(4px 18px 0 21px round 220px);
    padding: 1.25rem 10.25rem 20rem;
    box-shadow: 9px 10px 10px rgba(0, 0, 0, 0.06);
  }
  .header {
    color: #2c3e50;
    font-size: 2.4rem;
    font-weight: 700;
    font-family: 'Poppins', sans-serif;
    text-align: center;
    padding: 3rem 0.4rem;
    margin-bottom: 1.5rem;
  }
  .city-field {
    display: flex;
    flex-direction: column;
    align-items: center;
    gap: 0.75rem;
  }
  .city-field select {
    width: 16rem;
    margin-bottom: 0.5rem;
    padding: 0.6rem 1rem;
    border-radius: 0.375rem;
    border: 3px solid #9fbef8;
    font-size: 1rem;
    color: black;
    background-color: white;
    cursor: pointer;
    transition: border-color 0.3s ease;
    box-shadow: 0 2px 4px rgba(20, 74, 252, 0.445);
  }
  .city-field select:focus {
    border-color: #6c2f89;
    box-shadow: 0 0 0 3px rgba(47, 102, 137, 0.2);
  }
  .city-select {
    margin-top: 0.5rem;
  }
  .tag {
    letter-spacing: 0.4px;
    color: #fa9e3b;
    font-weight: 700;
    font-size: 1.4rem;
  }
  .city-field p {
    margin: 0;
    font-size: 1.4rem;
    color: white;
    font-weight: 600;
    margin-top: 2.2rem;
  }
  .divider {
    width: 4px;
    align-self: stretch;
    background: #2f6689;
    border-radius: 999px;
  }
  .right-panel {
    flex: 1 1 55%;
    display: flex;
    flex-direction: column;
    gap: 1rem;
  }
  .placeholder-image,
  .right-panel img {
    width: 100%;
    height: auto;
    border-radius: 10px;
    box-shadow: 0 4px 8px rgba(0, 0, 0, 0.1);
    object-fit: cover;
    max-height: 520px;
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
    font-size: 1.8rem;
    font-weight: 700;
    font-family: 'Poppins', sans-serif;
  }
  .display-panel p {
    font-size: 1.4rem;
    color: #333;
    margin: 0.5rem 0 0;
    font-family: 'Courier New', Courier, monospace;
  }
  .display-panel strong {
    color: #7bf0f8;
    font-weight: 700;
    font-size: x-large;
  }
  @media (max-width: 768px) {
    .booking-page {
      flex-direction: column;
      align-items: center;
    }
    .left-panel, .right-panel {
      width: 100%;
      max-width: 600px;
    }
    .divider {
      display: none;
    }
  } 
</style>