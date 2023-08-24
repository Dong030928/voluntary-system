<template>
  <el-container>
        <el-header>       <Header />     </el-header>
    <Index class="index"></Index>
       
    <el-main>
           
      <!-- <div class="vol-wrap">
        <div class="vol-pici">
          <span>志愿批次</span>
          <el-button type="warning"><i class="fa fa-search"></i>搜索</el-button>
        </div>
        <div class="volunteer-list-wrap">
          <div class="title"></div>
          <div class="btn-wrap">
            <el-button type="success">添加</el-button>
            <el-button type="danger">批量删除</el-button>
            <el-button type="warning">导出</el-button>
          </div>
        </div>
        <el-table
          :data="personList.volunteerList"
          style="width: 100%"
          ref="multipleTableRef"
        >
          <el-table-column type="index" />
          <el-table-column prop="schoolName" label="院校名称" width="180">
            <template v-slot="scope">
              <el-tooltip
                class="box-item"
                effect="dark"
                content="点击查看院校详情"
                placement="top"
              >
                <a
                  style="color: #000"
                  href="javascript:"
                  @click="getSchoolDetail(scope)"
                  >{{ scope.row.schoolName }}</a
                >
              </el-tooltip>
            </template>
          </el-table-column>
          <el-table-column prop="majorName" label="专业名称" width="180">
            <template v-slot="scope">
              <el-tooltip
                class="box-item"
                effect="dark"
                content="点击查看专业详情"
                placement="top"
              >
                <a
                  style="color: #000"
                  href="javascript:"
                  @click="getMajorDetail(scope)"
                  >{{ scope.row.majorName }}</a
                >
              </el-tooltip>
            </template>
          </el-table-column>
          <el-table-column prop="schoolCode" label="院校代号" />
          <el-table-column prop="schoolName" label="院校名称" width="180">
            <template v-slot="scope">
              <el-tooltip
                class="box-item"
                effect="dark"
                content="点击查看院校详情"
                placement="top"
              >
                <a
                  style="color: #000"
                  href="javascript:"
                  @click="getSchoolDetail(scope)"
                  >{{ scope.row.schoolName }}</a
                >
              </el-tooltip>
            </template>
          </el-table-column>
          <el-table-column prop="volunteerBatch" label="志愿批次" />
          <el-table-column prop="volunteerScore" label="录取分数" />
          <el-table-column prop="volunteerRanking" label="录取排名" />
          <el-table-column prop="volunteerSubject" label="科目要求" />
        </el-table>
      </div> -->
         
    </el-main>
        <el-footer>       <Footer />     </el-footer>  
  </el-container>
</template>

<script setup>
import { computed, reactive, ref } from "vue";
import { volunteerStore } from "../store/school.js";
import { useRouter } from "vue-router";
import Footer from "../components/Footer.vue";
import Header from "../components/Header.vue";
import Index from "../components/Menu.vue";
const router = useRouter();
const store = volunteerStore;

const radio = ref(3);

// const personList = computed(() => {
//   if (localStorage.getItem("volunteerList")) {
//     return JSON.parse(localStorage.getItem("volunteerList"));
//   } else {
//     return store.volunteerList;
//   }
// });
const personList = reactive({
  volunteerList: {},
});

function getSchoolDetail(scope) {
  //   console.log(scope)
  // schoolDetailStore.schoolDetail=scope.row
  // localStorage.setItem('schoolDetail',JSON.stringify(scope.row))
  console.log(scope);
  router.push({
    path: `/schooldata/index/${tableData.schoolList[scope.$index].id}`,
  });
}
function getMajorDetail(scope) {
  router.push({
    path: `/majordata/index/${tableData.majorList[scope.$index].id}`,
  });
}
</script>

<style scoped lang="scss">
.index {
  margin-top: 30px;
}
.vol-wrap {
  width: 100%;
  .vol-pici {
    margin-bottom: 20px;
    .el-radio-group {
      margin-left: 10px;
    }
    .el-radio {
      margin-left: 10px;
      margin-right: 10px;
    }
  }
  .volunteer-list-wrap {
    .title {
      h2 {
        font-size: 20px;
        font-weight: bold;
        margin-bottom: 20px;
      }
    }
    .btn-wrap {
      margin: 20px 0;
    }
  }
}
</style>
