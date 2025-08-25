import axios from "axios";

export default {
    getAllDestinations() {
        return axios.get('/api/destinations');
    },
    getDestinationById(id) {
        return axios.get(`/api/destinations/${id}`);
    },
    addDestination(destination) {
        return axios.post('/api/destinations', destination);
    },
    updateDestination(id, updatedDestination) {
        return axios.put(`/api/destinations/${id}`, updatedDestination);
    },
    deleteDestination(id) {
        return axios.delete(`/api/destinations/${id}`)
    }
}