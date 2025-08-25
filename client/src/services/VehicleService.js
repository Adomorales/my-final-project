import axios from "axios";

export default {
    getAllVehicles() {
        return axios.get('/api/vehicles');
    },
    getVehiclesByDestination(destinationId) {
        return axios.get(`/api/vehicles/destination/${destinationId}`);
    },
    getVehicleById(id) {
        return axios.get(`/api/vehicles/${id}`)
    },
    addVehicle(vehicle) {
        return axios.post('/api/vehicles', vehicle);
    },
    updatedVehicle(id, updatedVehicle) {
        return axios.put(`/api/vehicles/${id}`, updatedVehicle);
    },
    deleteVehicle(id) {
        return axios.delete(`/api/vehicles/${id}`)
    }
}