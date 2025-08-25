<template>
  <div class="summary-view">
    
    <h2>Summary</h2>
    <div class="summary-section" v-if="destination">
        <h3>Travel Details</h3>
        <p>Destination: {{ destination.name }} - {{ destination.country }}</p>
    </div>

    <div class="summary-section" v-if="flight">
        <h3>Flight Details</h3>
        <p>Airline: {{ flight.airline }}</p>
        <p>Date: {{ flight.date }}</p>
        <p>Departure: {{ flight.departureDate }}</p>
        <p>Arrival: {{ flight.arrivalDate }}</p>
        <p>Coach: {{ flight.coachPrice }}</p>
        <p>First Class: {{ flight.firstClassPrice }}</p>
    </div>

    <div class="summary-section" v-if="vehicle">
        <h3>Vehicle Details</h3>
        <p>Agency: {{ vehicle.agency }}</p>
        <p>Model: {{ vehicle.type }}</p>
        <p>Days: {{ vehicle.days }}</p>
        <p>Price/Day: {{ vehicle.pricePerNight }}</p>
    </div>

    <div class="summary-section" v-if="hotel">
        <h3>Staying Details</h3>
        <p>Hotel: {{ hotel.name }} - {{ hotel.address }}</p>
        <p>Nights: {{ hotel.nights }}</p>
        <p>Price/Night: {{ hotel.pricePerNight }}</p>
    </div>

    <div class="summary-total">
        <h3>Total Cost: {{ totalCost }}</h3>
    </div>

    <StepNavigation 
    :previousPath="'/hotel'" 
    :labelNext="'Finish'" />
  </div>

</template> 

<script>
import { mapState } from 'vuex'
import SummaryBar from '../components/SummaryBar.vue';
import StepNavigation from '../components/StepNavigation.vue';

export default {
    components: { StepNavigation },
    computed: {
        ...mapState(['selectedDestination', 'selectedFlight', 'selectedVehicle', 'selectedHotel']),
        destination() {
            return this.selectedDestination;
        },
        flight() {
            return this.selectedFlight;
        },
        vehicle() {
            return this.selectedVehicle;
        },
        hotel() {
            return this.selectedHotel;
        },
        hotelTotal() {
            return this.hotel ? this.hotel.pricePerNight * this.hotel.nights : 0;
        },
        totalCost() {
            const flightCost = this.flight ? Math.min(this.flight.coachPrice, this.flight.firstClassPrice) : 0;
            const vehicleCost = this.vehicle ? this.vehicle.pricePerNight : 0;
            return flightCost + vehicleCost + this.hotelTotal;
        }
    },
    
}
</script>

<style scoped>
   .summary-view {
        padding: 2rem;
        max-width: 800px;
        margin: auto;
    }
    .summary-section {
        margin-bottom: 1.5rem;
        background-color: #f9fafb;
        padding: 1rem;
        border-radius: 0.5rem;
        border: 1px solid #e5e7eb;
    }
    .summary-total {
        margin-top: 2rem;
        padding-top: 1rem;
        border-top: 2px solid #d1d5db;
        text-align: right;
        font-size: 1.25rem;
        font-weight: bold;
    } 
</style>