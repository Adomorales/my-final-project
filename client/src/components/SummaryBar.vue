<template>
  <div class="summary-bar">
    <h2>Trip Summary</h2>
    <ul>
        <li v-if="destination">
            <strong>Destination:</strong>
            {{ destination.city }}
        </li>
        <li v-if="flight">
            <strong>Flight:</strong> 
            {{ flight.airline }} - ${{ flight.coach_price }} (Coach)
            <span v-if="flight.first_class_price"> / ${{ flight.first_class_price }} (First)</span>
        </li>
        <li v-if="vehicle">
            <strong>Vehicle:</strong> 
            {{ vehicle.type }} from {{ vehicle.agency }}<br />
            <span>Days: {{ vehicle.number_of_days }}, Rate: ${{ vehicle.daily_rate }}</span>
        </li>
        <li v-if="hotel">
            <strong>Hotel:</strong> 
            {{ hotel.name }} in {{ hotel.city }}<br />
            <span>Nights: {{ hotel.nights_stayed }}, Rate: ${{ hotel.nightly_rate }}</span>
        </li>
        <li v-if="totalCost > 0">
            <strong>Total Cost:</strong> 
            ${{ totalCost.toFixed(2) }}
        </li>
    </ul>
  </div>
</template>

<script>
import { mapState } from 'vuex';

export default {
    computed: {
        ...mapState([
            'selectedDestination',
            'selectedFlight',
            'selectedVehicle',
            'selectedHotel'
        ]),
        destination() {
            return this.selectedDestination || null;
        },
        flight() {
            return this.selectedFlight || null;
        },
        vehicle() {
            return this.selectedVehicle || null;
        },
        hotel() {
            return this.selectedHotel || null;
        },
        
        totalCost() {
            let total = 0;
            if (this.flight && (this.flight.coach_price ?? this.flight.coachPrice)) {
                total += Number(this.flight.coach_price ?? this.flight.coachPrice) || 0;
            }
            if (this.vehicle) {
                const days = Number(this.vehicle.number_of_days ?? this.vehicle.numberOfDays) || 0;
                const rate = Number(this.vehicle.daily_rate ?? this.vehicle.dailyRate) || 0;
                total += days * rate;
            }
            if (this.hotel) { 
                const nights = Number(this.hotel.nights_stayed ?? this.hotel.nightsStayed) || 0;
                const rate = Number(this.hotel.nightly_rate ?? this.hotel.nightlyRate) || 0; 
                total += nights * rate;
            }
            return total;
        }
    }
}
</script>

<style scoped>
    .summary-bar {
        border-top: 2px solid #4e7e94;
        background-color: #f9f9f9;
        padding: 1rem;
        font-size: 0.95rem;
        margin-top: 1rem;
    }
    .summary-bar h2 {
        font-size: 1.2rem;
        margin-bottom: 0.5rem;
    }
    .summary-bar ul {
        list-style: none;
        padding: 0;
    }
    .summary-bar li {
        margin-bottom: 0.5rem;
    }

</style>