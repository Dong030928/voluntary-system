import { createApp } from 'vue'
import './style.css'
import './assets/css/reset.css'
import router from "./router/router.js";
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import 'dayjs/locale/zh-cn'
import locale from 'element-plus/lib/locale/lang/zh-cn'
import Vue3Marquee from 'vue3-marquee'
import 'vue3-marquee/dist/style.css'
import {createPinia} from "pinia";
import 'font-awesome/css/font-awesome.min.css'
import App from './App.vue'

createApp(App).use(router).use(createPinia()).use(Vue3Marquee).use(ElementPlus,{locale}).mount('#app')
