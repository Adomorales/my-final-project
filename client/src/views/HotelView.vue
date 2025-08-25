<template>
  <div class="book-hotel">
    <div class="left-panel">
       
        <h2>Hotel</h2>
        
        <label for="hotel-select">Select Hotel</label>
        <select v-model="selectedHotel" id="hotel-select">
            <option v-for="hotel in hotels" 
            :key="hotel.id" 
            :value="hotel">
            {{ hotel.name }} - ${{ hotel.pricePerNight }} / night
            </option>
        </select>
    
        <button v-on:click="handleSelection">Check-In</button>
    </div>

    <div class="right-panel">
        <div v-if="selectedHotel">
        
            <h3>Hotel Details</h3>
            
            <p>Name: {{ selectedHotel.name }}</p>
            <p>Address: {{ selectedHotel.address }}</p>
            <p>Nights: {{ nights }}</p>
            <p>Price: {{ selectedHotel.pricePerNight }}</p>
            
        </div>
        <div v-else>
            <img src="../assets/hotel.gif" alt="Hotel" class="placeholder-image" />
        </div>
    
    </div>
    <StepNavigation 
    :previousPath="'/vehicle'" 
    :nextPath="'/summary'" 
    :requiredKey="'selectedHotel'" />
  </div>

</template> 

<script>
import { mapMutations } from 'vuex';
import HotelService from '../services/HotelService.js'
import StepNavigation from '../components/StepNavigation.vue'
import SummaryBar from '../components/SummaryBar.vue';

export default {
    components: {
        StepNavigation
    },
    data() {
        return {
            hotels: [],
            selectedHotel: null,
            checkInTime: '',
            nights: 1,
            showTimeInput: true
        }
    },
    
    mounted() {
    HotelService.getAllHotels().then(response => {
                this.hotels = response.data;
                this.displayUserFeedback('Flights successfully!')
            })
            .catch(error => {
                 if (error.response && error.response.status === 401) {
                 this.displayUserFeedback('Unauthorized access.');
            } else if (error.message.includes('Network Error')) {
                 alert('Network error: Check connection!');
            } else {
                 this.displayUserFeedback('Unknown error.');
            }
        })   
    },
    
    methods: {
        ...mapMutations(['SET_SELECTED_HOTEL']),
    handleSelection() {
        if (this.selectedHotel && this.nights > 0) {
            const hotelWithNights = {
                ...this.selectedHotel,
                nights: this.nights,
                checkInTime: this.checkInTime,
            }
            this.SET_SELECTED_HOTEL (hotelWithNights);

        }
    },
},
} 

</script>

<style scoped>
   /* .book-hotel {
        display: flex;
        gap: 2rem;
        padding: 2rem;
    }
    .left-panel,
    .right-panel {
        flex: 1;
    }
    .input-time,
    .input-box
    .selected-box {
        display: block;
        margin-bottom: 1rem;
        padding: 0.5rem;
        border-radius: 0.375rem;
        border: 1px solid #ccc;
        width: 100%;
    }
    .btn-confirm {
        background-color: #3563eb;
        color: white;
        padding: 0.5rem 1rem;
        border-radius: 0.375rem;
        border: none;
        cursor: pointer;
    }
    .btn-confirm:hover {
        background-color: #1e40af;
    }
    .placeholder-image {
        max-width: 100%;
        height: auto;
        border-radius: 0.375rem;
    }
    .slide-enter-active {
        animation: slide-in 0.5s ease-out;
    }
    @keyframes slide-in {
        from {
            transform: translateY(-10px);
            opacity: 0;
        }
        to {
            transform: translateY(0);
            opacity: 1;
        }
    } */
</style>