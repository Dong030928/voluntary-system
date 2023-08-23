import vue from "@vitejs/plugin-vue";
import { defineConfig } from "vite";

export default defineConfig({
  plugins: [
    vue(),
    // 开启跨域
  ],
  server: {
    proxy: 'http://localhost:8081'
    // proxy: {
    //   "/*": {
    //     // target: "http://itredlion.com/prod-api",
    //     target: "http://localhost:8081",
    //     // target: 'http://localhost:4173',
    //     changeOrigin: true,
    //     // rewrite: (path) => {
    //     //   console.log(path); // 打印[/api/userInfo] 这就是http-proxy要请求的url,我们基地址实际是没有/api 所以replace掉
    //     //   return path.replace(/^\//, "");
    //     // },
    //   },
    // },
  },
});
