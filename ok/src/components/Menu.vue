<template>
  <el-menu
    :default-active="activeIndex"
    class="el-menu-index"
    mode="horizontal"
    @select="handleSelect"
    router
  >
    <el-menu-item index="/index">首页</el-menu-item>
    <el-menu-item index="/school">查院校</el-menu-item>
    <el-menu-item index="/major">查专业</el-menu-item>
    <el-menu-item index="/expert">咨询师</el-menu-item>
    <el-menu-item index="/volunteer">AI一键填报</el-menu-item>
    <el-menu-item index="/myvl">我的志愿表</el-menu-item>
    <el-menu-item index="/about">关于我们</el-menu-item>
  </el-menu>
</template>

<script setup>
import { ref } from "vue";

const activeIndex = ref("index");
const handleSelect = (key, keyPath) => {
  console.log(key, keyPath);
};
</script>

<style scoped lang="scss">
.el-menu-index {
  justify-content: center;
  border: none;
  //align-items: center;

  .el-menu-item {
    margin: 0 10px;
    height: 60px;
    font-weight: 700;
    font-size: 18px;
    line-height: 80px;
    //transition: border-color .3s,background-color .3s,color .3s;
    white-space: nowrap;
  }

  .el-menu-item:hover {
    color: #1e90ff;
    background-color: #fff;
  }

  .el-menu-item.is-active {
    color: #1e90ff !important;
    border-bottom: 2px solid #1e90ff;
  }

  .el-menu-item:nth-child(5):after {
    content: "";
    position: absolute;
    right: -20px;
    top: 15px;
    width: 38px;
    height: 33px;
    background: url("../assets/images/newai.jpg") no-repeat;
    background-size: contain;
  }
}
</style>
