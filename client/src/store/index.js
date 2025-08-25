import { createStore as _createStore } from 'vuex';
import axios from 'axios';

export function createStore(currentToken, currentUser) {
  let store = _createStore({
    state: {
      token: currentToken || '',
      user: currentUser || {},
      loading: false,
      selectedDestination: null,
      selectedFlight: null,
      selectedVehicle: null,
      selectedHotel: null,
      notification: null,
      destinations: [],
      flights: [],
      vehicles: [],
      hotels: []
      
    },
    actions: {
      fetchDestinations({ commit }) {
        return axios.get('/api/destinations').then(res => res.data)
      },
      fetchFlights({ commit }) {
        return axios.get('/api/flights').then(res => res.data)
      },
      fetchVehicles({ commit }) {
        return axios.get('/api/vehicles').then(res => res.data)
      },
      fetchHotels({ commit }) {
        return axios.get('/api/hotels').then(res => res.data)
      }
    },
    mutations: {
      SET_AUTH_TOKEN(state, token) {
        state.token = token;
        localStorage.setItem('token', token);
        axios.defaults.headers.common['Authorization'] = `Bearer ${token}`
      },
      SET_USER(state, user) {
        state.user = user;
        localStorage.setItem('user', JSON.stringify(user));
      },
      LOGOUT(state) {
        localStorage.removeItem('token');
        localStorage.removeItem('user');
        state.token = '';
        state.user = {};
        axios.defaults.headers.common = {};

        state.selectedDestination = null;
        state.selectedFlight = null;
        state.selectedVehicle = null;
        state.selectedHotel = null;
      },
      SET_LOADING(state, value) {
        state.loading = value
      },
      SET_NOTIFICATION(state, notification) {
        state.notification = notification;
      },
      SET_SELECTED_DESTINATION(state, dest) {
        state.selectedDestination = dest;
      },
      SET_SELECTED_FLIGHT(state, flight) {
        state.selectedFlight = flight;
      },
      SET_SELECTED_VEHICLE(state, vehicle) {
        state.selectedVehicle = vehicle;
      },
      SET_SELECTED_HOTEL(state, hotel) {
        state.selectedHotel = hotel;
      },
      SET_DESTINATIONS(state, date) {
        state.destinations = data;
      },
      SET_FLIGHTS(state, data) {
        state.flights = data;
      },
      SET_VEHICLES(state, data) {
        state.vehicles = data;
      },
      SET_HOTELS(state, data) {
        state.hotels = data;
      },
      ADD_TO_CART(state, { type, item }) {
        if (type === 'flight') {
          state.selectedFlight = item;
        } else if (type === 'vehicle') {
          state.selectedVehicle = item;
        } else if (type === 'hotel') {
          state.selectedHotel = item;
        }
      },
      REMOVE_FROM_CART(state, itemId) {
        state.cart = state.cart.filter(item => item.id !== itemId);
      },
    },
  })

  return store;
}