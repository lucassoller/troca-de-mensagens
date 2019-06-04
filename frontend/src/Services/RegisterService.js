import axios from 'axios'
import CONFIG from '../config'
export default class RegisterService {
    static register(username, senha, confirmarSenha, foto) {
        return axios.post(`${CONFIG.API_URL_BASE}/public/registro/salvar`, {
            username,
            senha,
            confirmarSenha,
            foto
        })
    }
}