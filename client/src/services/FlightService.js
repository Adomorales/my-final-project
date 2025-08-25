import axios from "axios";

export default {
    getAllFlights() {
        return axios.get('/api/flights');
    },
    getFlightsByDestination(destinationId) {
        return axios.get(`/api/flights/destination/${destinationId}`);
    },
    getFlightById(id) {
        return axios.get(`/api/flights/${id}`);
    },
    searchByAirline(airline) {
        return axios.get(`/api/flights/airline/${airline}`);
    },
    addFlight(flight) {
        return axios.post('/api/flights', flight);
    },
    updateFlightSelection(id, updatedFlight) {
        return axios.put(`/api/flights/${id}`, updatedFlight);
    },
    deleteFlight(id) {
        return axios.delete(`/api/flights/${id}`);
    },
}