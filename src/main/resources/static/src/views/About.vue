<template>
  <el-container>
        <el-header>       <Header />     </el-header>
    <Index class="index"></Index>
       
    <el-main>
           
      <div class="wrap">
        <h3>关于我们</h3>
        <el-divider />
        <span
          >一万个美丽的未来，抵不上一个温暖的现在;每一个真实的现在，都是我们曾经幻想的未来，愿你爱上现在，梦见未来</span
        >
      </div>
         
    </el-main>
        <el-footer>       <Footer />     </el-footer>  
  </el-container>
</template>

<script setup>
import Footer from "../components/Footer.vue";
import Header from "../components/Header.vue";
import Index from "../components/Menu.vue";
</script>

<style scoped>
.index {
  margin-top: 30px;
}
.wrap {
  width: 100%;
  height: 100%;
  margin-top: 10px;
  margin-bottom: 200px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
}
</style>
