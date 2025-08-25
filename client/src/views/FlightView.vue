<template>
    <div class="book-flight">
        
        <header class="page-head">
            <h1>Airline</h1>
            <input 
            type="text"
            v-model="filterTerm"
            class="search"
            placeholder="Search airline">
        </header>

        <p v-if="loading" class="status">Loading</p>
        <p v-if="error" class="status">{{ error }}</p>

        <section class="cards" v-if="Array.isArray(filteredFlights) && filteredFlights.length">
            <article 
            v-for="f in filteredFlights"
            :key="f.flight_id"
            class="card">

            <div class="card-head">
                <div class="airline">
                    <span class="badge">AIRLINE</span>
                    <h2>{{ f.airline }}</h2>
                </div>
                <div class="price">
                    <div>
                        Coach: <strong>\${{ num(f.coach_price).toFixed(2) }}</strong>
                    </div>
                    <div>
                        First Class: <strong>\${{ num(f.first_class_price).toFixed(2) }}</strong>
                </div>
            </div>
            <div class="route">
                <div>
                    <span class="label">Depart</span>
                    <input 
                    type="time"
                    v-model="drafts[f.flight_id].departure_time">
                </div>
                <div class="arrow"></div>
                <div>
                    <span class="label">Arrive</span>
                    <input 
                    type="time"
                    v-model="drafts[f.flight_id].arrival_time">
                </div>
            </div>

            <div class="passengers">
                <span class="label">Passengers</span>
                <input 
                type="number"
                min="1"
                v-model.number="drafts[f.flight_id].passengers">
            </div>

            <div class="actions">
                <button
                v-if="!isInCart(f.flight_id)" 
                class="btn-primary"
                v-on:click="addToCart(f)">
                Add to Cart
                </button>

                <div v-else class="in-cart">
                    <span class="ok"> In Cart</span>
                    <button 
                    class="btn ghost"
                    v-on:click="removeFromCart(f.flight_id)">
                    Remove
                </button>
                </div>
                </div>
            </div>
            </article>
        </section>

        <p v-else-if="!loading && !error" class="status">No Matches in your search</p>
            

     <StepNavigation 
     :previousPath="'/destination'" 
     :nextPath="'/vehicle'" 
     :requiredKey="'selectedFlight'" />
     
    </div>

</template> 

<script>
import { mapMutations } from 'vuex';
import { mapState } from 'vuex';
import FlightService from '../services/FlightService.js';
import DestinationService from '../services/DestinationService.js';
import StepNavigation from '../components/StepNavigation.vue';
import axios from 'axios';

export default {
    components: { StepNavigation },
    created() {
            this.loading = true;
            axios.get('/api/flights').then(response => {
                console.log('Flights loaded:', response.data);
                this.flights = response.data;
                this.loading = false;
            })
            .catch(error => {
                this.loading = false;
                if (error.response && error.response.status === 401) {
                    this.error = 'Unauthorized access.';
                } else if (error.message.includes('Network Error')) {
                    this.error = 'Network error: Check connection!';
                } else {
                    this.error = 'Unknown error.';
                }
            })
        },
    data() {
        return {
            flights: [],
            loading: false,
            error: '',
            filterTerm: '',
            drafts: {}
        }
    },
    computed: {
        ...mapState(['selectedDestination', 'cart']),
        filteredFlights() {
           const term = this.filterTerm.trim().toLowerCase();
           let list = Array.isArray(this.flights) ? this.flights : [];
           if (this.selectedDestination?.destination_id) {
            list = list.filter(f => f.destination_id === this.selectedDestination.destination_id);
           }
           if (!term) {
            return list;
           }
              return list.filter(f => ['airline', 'departure_time', 'arrival_time'].some(key => String(f[key] ?? '').toLowerCase().includes(term)) || String(f.coach_price ?? '').includes(term) || String(f.first_class_price ?? '').includes(term));
        }
    },
    methods: {
        ...mapMutations(['ADD_TO_CART', 'REMOVE_FROM_CART', 'SET_SELECTED_FLIGHT']),
        isInCart(flightId) {
            return this.cart.some(item => item.kind === 'flight' && item.id === flightId);
        },
        ensureDraft(flight) {
            if (!this.drafts[flight.flight_id]) {
                this.drafts = {
                ...this.drafts,
                [flight.flight_id]: {
                    departure_time: flight.departure_time || '',
                    arrival_time: flight.arrival_time || '',
                    passengers: 1
                    }
                }
            }
        },
        num(n) {
            return Number(n) || 0;
        },
        addToCart(flight) {
            this.ensureDraft(flight);
            const draft = this.drafts[flight.flight_id];
            const item = {
                kind: 'flight',
                id: flight.flight_id,
                airline: flight.airline,
                departure_time: draft.departure_time,
                arrival_time: draft.arrival_time,
                passengers: draft.passengers,
                coach_price: flight.coach_price,
                first_class_price: flight.first_class_price
            };
            this.ADD_TO_CART(item);
        },
        removeFromCart(flightId) {
            this.REMOVE_FROM_CART({ kind: 'flight', id: flightId });
        },
        fetchFlights() {
            this.loading = true;
            this.error = '';
            FlightService.getAllFlights().then(response => {
                    const raw = Array.isArray(response.data) ? response.data : (response.data?.data || []);
                    this.flights = raw.map(flight => ({
                        flight_id: flight.flight_id ?? flight.flightId,
                        airline: flight.airline,
                        departure_time: flight.departure_time,
                        arrival_time: flight.arrival_time,
                        coach_price: Number(flight.coach_price),
                        first_class_price: Number(flight.first_class_price),
                        destination_id: flight.destination_id
                    }))
                    this.loading = false;
                    this.flights.forEach(flight => this.ensureDraft(flight));
                })
                .catch(error => {
                    this.loading = false;
                    if (error.response && error.response.status === 401) {
                        this.error = 'Unauthorized access.';
                    } else if (error.message.includes('Network Error')) {
                        this.error = 'Network error: Check connection!';
                    } else {
                        this.error = 'Unknown error.';
                    }
                });
            },
        }
    } 
</script>

<style scoped>
   /* .book-flight {
        padding: 2rem;
    }
    .left-panel {
        padding: 1rem;
    }
    .right-panel {
        padding: 1rem;
        background-color: #f5f5f5;
        border-radius: 0.5rem;
    }
    .input-date,
    .select-flight {
        display: flex;
        margin-bottom: 1rem;
        padding: 0.5rem;
        border: 1rem solid #ccc;
        border-radius: 6px;
    }
    .btn-confirm {
        background-color: #2563eb;
        color: white;
        padding: 0.5rem 1rem;
        border-radius: 6px;
        transition: background-color 0.3s;
    }
    .btn-confirm:hover {
        background-color: #1d4ed8;
    }
    .placeholder-image {
        max-width: 100%;
        border-radius: 0.5rem;
        margin-top: 1rem;
    }
    .slide-enter-active {
        animation: slide-in 0.5s ease-out;
    }
    @keyframes slide-in {
        from { transform: translateY(-10px); opacity: 0; }
        to { transform: translateY(0); opacity: 1; }
    } */
</style>