<script setup>
// This starter template is using Vue 3 <script setup> SFCs
// Check out https://vuejs.org/api/sfc-script-setup.html#script-setup
import Footer from "./components/Footer.vue";
import Header from "./components/Header.vue";
</script>

<template>
  <div id="app">
    <router-view></router-view>
  </div>
</template>

<style scoped lang="scss">
.el-container {
  width: 1260px;
  margin: 70px auto 30px;
  //background-color: antiquewhite;
  .el-header {
    height: 60px;
    //background-color: aliceblue;
  }
  .el-main {
    //background-color: aqua;
  }
  .el-footer {
    //background-color: blanchedalmond;
  }
}
</style>
