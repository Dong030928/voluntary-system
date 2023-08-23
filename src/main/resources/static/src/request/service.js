import axios from "axios";
import qs from 'qs'
const service=axios.create({
    baseURL:'http://localhost:4173',
    timeout:5000,
})
service.interceptors.request.use(config=>{
        if (config.method === 'get') {
            config.paramsSerializer = function(params) {
                return qs.stringify(params, { arrayFormat: 'repeat' })
            }
        }
    return config;
},error => Promise.reject(error)
)
service.interceptors.response.use(res=>{
    return res.data;
},error => Promise.reject(error)
)
export default service;
