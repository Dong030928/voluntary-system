<template>
  <el-container>
        <el-header>       <Header />     </el-header>
    <Index class="index"></Index>
       
    <el-main>
           
      <div class="wrap">
        <el-table
          :data="tableData"
          style="width: 100%"
          :row-class-name="tableRowClassName"
        >
          <el-table-column prop="expertName" label="咨询师姓名" />
          <el-table-column prop="expertdesc" label="个人简介" />
          <el-table-column prop="expertMethod" label="咨询方式" />
          <el-table-column prop="expertFee" label="咨询费用" />
          <el-table-column prop="expertAddress" label="面询地点" />
          <el-table-column prop="expertPhone" label="联系方式" />
        </el-table>
      </div>
         
    </el-main>
        <el-footer>       <Footer />     </el-footer>  
  </el-container>
</template>

<script setup>
import Footer from "../components/Footer.vue";
import Header from "../components/Header.vue";
import Index from "../components/Menu.vue";
const tableRowClassName = ({ row, rowIndex }) => {
  if (rowIndex === 1) {
    return "warning-row";
  } else if (rowIndex === 3) {
    return "success-row";
  }
  return "";
};

const tableData = [
  {
    expertName: "张三",
    expertdesc: "一级咨询师",
    expertMethod: "电话",
    expertFee: "1900",
    expertAddress: "山东省济南市历下区",
    expertPhone: "17888888888",
  },
  {
    expertName: "李四",
    expertdesc: "二级咨询师",
    expertMethod: "电话",
    expertFee: "1900",
    expertAddress: "山东省济南市历下区",
    expertPhone: "17888888888",
  },
  {
    expertName: "王五",
    expertdesc: "三级咨询师",
    expertMethod: "电话",
    expertFee: "1900",
    expertAddress: "山东省济南市历下区",
    expertPhone: "17888888888",
  },
  {
    expertName: "赵六",
    expertdesc: "四级咨询师",
    expertMethod: "电话",
    expertFee: "1900",
    expertAddress: "山东省济南市历下区",
    expertPhone: "17888888888",
  },
  {
    expertName: "孙七",
    expertdesc: "五级咨询师",
    expertMethod: "电话",
    expertFee: "1900",
    expertAddress: "山东省济南市历下区",
    expertPhone: "17888888888",
  },
  {
    expertName: "周八",
    expertdesc: "六级咨询师",
    expertMethod: "电话",
    expertFee: "1900",
    expertAddress: "山东省济南市历下区",
    expertPhone: "17888888888",
  },
  {
    expertName: "吴九",
    expertdesc: "七级咨询师",
    expertMethod: "电话",
    expertFee: "1900",
    expertAddress: "山东省济南市历下区",
    expertPhone: "17888888888",
  },
  {
    expertName: "郑十",
    expertdesc: "八级咨询师",
    expertMethod: "电话",
    expertFee: "1900",
    expertAddress: "山东省济南市历下区",
    expertPhone: "17888888888",
  },
];
</script>

<style>
.index {
  margin-top: 30px;
}
.wrap {
  width: 1180px;
  display: flex;
  justify-content: center;
  align-items: center;
  margin: -20px auto 20px;
}
.el-table .warning-row {
  --el-table-tr-bg-color: var(--el-color-warning-light-9);
}

.el-table .success-row {
  --el-table-tr-bg-color: var(--el-color-success-light-9);
}
</style>
