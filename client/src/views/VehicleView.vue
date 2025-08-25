<template>
 <div class="book-vehicle">
    
    <div class="left-panel">
        
        <h2>Rental Cars</h2>
        <label for="vehicle-select">Select Agency</label>
        <select v-model="selectedVehicle" id="vehicle-select">
            <option v-for="vehicle in vehicles" 
            :value="vehicle" 
            :key="vehicle.id">
            {{ vehicle.agency }} - {{ vehicle.type }} - {{ vehicle.days }} - {{ vehicle.pricePerDay }} / day
        </option>
    </select>

    <button v-on:click="handleSelection">Confirm Vehicle</button>
    </div>

    <div class="right-panel">
        <div v-if="selectedVehicle">
        <h3>Rental Details:</h3>

            <p>Agency: {{ selectedVehicle.agency }}</p>
            <p>Model: {{ selectedVehicle.type }}</p>
            <p>Days: {{ selectedVehicle.days }}</p>
            <p>Price/Day: {{ selectedVehicle.pricePerDay }}</p>
        </div>

        <div v-else>
            <img src="../assets/car-image.gif" alt="Vehicle" class="placeholder-image" />
        </div>

        <StepNavigation 
        :previousPath="'/flight'" 
        :nextPath="'/hotel'" 
        :requiredKey="'selectedVehicle'" />
    </div>
  </div>

</template>

<script>
import { mapMutations } from 'vuex';
import SummaryBar from '../components/SummaryBar.vue';
import StepNavigation from '../components/StepNavigation.vue';
import VehicleService from '../services/VehicleService.js'


export default {
    components: { StepNavigation },
    data() {
        return {
            vehicles: [],
            selectedVehicle: null,
        }
    },

    mounted() {
        VehicleService.getAllVehicles().then(response => {
                this.vehicles = response.data;
                this.displayUserFeedback('Vehicles successfully!')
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
        ...mapMutations(['SET_SELECTED_VEHICLE']),
        handleSelection() {
            if (this.selectedVehicle) {
                this.SET_SELECTED_VEHICLE(this.selectedVehicle);
            }
        }
    }
} 
</script>

<style scoped>
   /* .book-vehicle {
        display: flex;
        gap: 2rem;
        padding: 2rem;
    }
    .left-panel,
    .right-panel {
        flex: 1;
    }
    .left-panel h2 {
        font-size: 1.5rem;
        font-weight: bold;
        margin-bottom: 1rem;
    }
    .input-date,
    .vehicle-select {
        display: block;
        margin-top: 0.5rem;
        margin-bottom: 1rem;
        padding: 0.5rem;
        border: 1px solid #ccc;
        border-radius: 0.375rem;
    }
    .confirm-btn {
        background-color: #16a34a;
        color: white;
        padding: 0.5rem 1rem;
        border-radius: 0.375rem;
        transition: background-color 0.3s ease;
    }
    .confirm-btn:hover {
        background-color: #15803d;
    }
    .placeholder-image {
        width: 100%;
        max-height: 200px;
        object-fit: contain;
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