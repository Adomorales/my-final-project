import axios from "axios";
import { h } from "vue";

export default {
    getAllHotels() {
        return axios.get('/api/hotels');
    },
    getHotelByDestination(destinationId) {
        return axios.get(`/api/hotels/destination/${destinationId}`);
    },
    getHotelById(id) {
        return axios.get(`/api/hotels/${id}`)
    },
    addHotel(hotel) {
        return axios.post('/api/hotels', hotel);
    },
    updatedHotel(id, updatedHotel) {
        return axios.put(`/api/hotels/${id}`, updatedHotel);
    },
    deleteHotel(id) {
        return axios.delete(`/api/hotels/${id}`)
    }
}