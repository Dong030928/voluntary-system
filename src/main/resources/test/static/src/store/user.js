import { defineStore } from "pinia";
import $ from 'jquery';
import { ref } from 'vue';

const LOGIN_URL = 'http://106.54.234.147:8080/user/account/token';
const INFO_URL = 'http://106.54.234.147:8080/user/account/info';

export const useUserStore = defineStore("user", () => {
    let id = ref('');
    let username = ref('');
    let token = ref('');
    let isLogin = ref(false);
    let pollingInfo = ref(true);

    function login (data) {
        $.ajax({
            url: LOGIN_URL,
            type: 'POST',
            data: {
                username: data.username,
                password: data.password,
            },
            success (resp) {
                if (resp.data.message === 'success') {
                    localStorage.setItem('jwt_token', resp.data.token)
                    token.value = resp.data.token;
                    isLogin.value = true;

                    data.success(resp)
                } else {
                    data.error(resp)
                }
            },
            error (resp) {
                data.error(resp)
            },
        })
    }

    function getInfo (data) {
        $.ajax({
            url: INFO_URL,
            type: 'GET',
            headers: {
                Authorization: 'Bearer ' + token.value,
            },
            success (resp) {
                if (resp.data.message === 'success') {
                    id.value = resp.data.id
                    username.value = resp.data.username
                    isLogin.value = true

                    data.success(resp)
                } else {
                    data.error(resp)
                }
            },
            error (resp) {
                data.error(resp)
            },
        })
    }

    let logout = () => {
        localStorage.removeItem('jwt_token')
        id.value = ''
        username.value = ''
        token.value = ''
        isLogin.value = false
    }

    return {
        id,
        username,
        token,
        isLogin,
        pollingInfo,
        login,
        getInfo,
        logout
    }
})