import axios from 'axios'
import CONFIG from '../config'
export default class RegisterService {
    static register(usuario, senha, confirmarSenha, foto) {
        return axios.post(`${CONFIG.API_URL_BASE}/public/registro/salvar`, {
            usuario,
            senha,
            confirmarSenha,
            foto
        })
    }
}