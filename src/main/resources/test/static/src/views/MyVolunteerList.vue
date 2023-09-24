<template>
  <el-container>
        <el-header>       <Header />     </el-header>
    <Index class="index"></Index>
       
    <el-main>
           
      <el-table
        :data="tableData.columList"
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
        　<el-table-column label="操作" align="center" min-width="100">
          <el-button type="primary" @click="deletethis(index)">删除</el-button>
          　 　　</el-table-column
        >
      </el-table>
         
      <div class="pagination-block">
        <el-pagination
          v-model:currentPage="form.pageNum"
          v-model:page-size="form.pageSize"
          :page-sizes="[10, 20, 30, 50]"
          :small="pagination.small"
          :disabled="pagination.disabled"
          :background="pagination.background"
          layout="total, sizes, prev, pager, next, jumper"
          :total="pagination.total"
          @size-change="handleSizeChange"
          @current-change="handleCurrentChange"
        />
      </div>
    </el-main>
        <el-footer>       <Footer />     </el-footer>  
  </el-container>
</template>

<script setup>
import {onMounted, computed, createHydrationRenderer, reactive, ref } from "vue";
import { volunteerStore } from "../store/school.js";
import { useRouter } from "vue-router";
import Footer from "../components/Footer.vue";
import Header from "../components/Header.vue";
import Index from "../components/Menu.vue";
import { getVolunteer } from "../request/api/request";
const router = useRouter();
const store = volunteerStore;

const radio = ref(3);

const tableData = reactive({
  columList: [
    {
      state: "1",
      majorName: "1",
      order: "1", //位次
      fraction: "1", //分数
      argement: "1",
      category: "1",
      typee: "1",
      schoolName: "",
      handleType: "",
      year: "",
      subject: "",
      city: [],
      pageNum: 1,
      pageSize: 10,
      dialogTableVisible: false, //成绩
      mark: "", //分数
      rank: "", //排名
      subjects: [], //选科
    },
  ],
});
function getSchoolDetail(scope) {
  console.log(scope);
  router.push({
    path: `/schooldata/index/${tableData.schoolList[scope.$index].id}`,
  });
 
}
const form = reactive({
  state: "",
  majorName: "",
  order: "", //位次
  fraction: "", //分数
  argement: "",
  category: "",
  typee: "",
  schoolName: "",
  handleType: "",
  year: "",
  subject: "",
  city: [],
  pageNum: 1,
  pageSize: 10,
  dialogTableVisible: false, //成绩
  mark: "", //分数
  rank: "", //排名
  subjects: [], //选科
});
delete form.dialogTableVisible;
delete form.state;
delete form.order;
delete form.fraction;
delete form.argement;
delete form.category;
delete form.typee;
delete form.handleType;
delete form.year;
delete form.city;
onMounted(()=>{
  console.log("志愿表");
 var Info= window.localStorage.getItem("form")
//   console.log(Info);
//   console.log(form,"1111");
//  form=Info
var newInfo=JSON.parse(Info)
searchVolunteer(newInfo)
})
async function searchVolunteer(newInfo) {
  console.log("当前要传的内容是", newInfo);

  let res = await getVolunteer(newInfo);
  console.log(res);
  pagination.total = res.total;
  tableData.columList = res.rows;
  form.rank = res.rank;
}
const pagination = reactive({
  total: 0,
  small: false,
  background: false,
  disabled: false,
});
const handleSizeChange = (val) => {
  form.pageSize = val;
  searchVolunteer(form);
  console.log(`${val} items per page`);
};
const handleCurrentChange = (val) => {
  form.pageNum = val;
  searchVolunteer(form);
  console.log(`current page: ${val}`);
};
// 删除一条
const deletethis = (index) => {
  console.log(index);
  tableData.columList.splice(index, 1);
};
</script>

<style scoped lang="scss">
.index {
  margin-top: 40px;
}
.form-wrap {
  margin-top: -10px;

  .form-content {
    // margin-left: 50px;
    .el-form {
      text-align: center;
      .el-form-item {
        width: 320px;
        margin-bottom: 22px;

        .el-input__inner {
          //width: 130px;
        }
      }
    }
  }
}
.mark-wrap {
  .changebtn {
    margin-top: -20px;
    // margin-left: 20px;
    .score-wrap {
      .mark-content,
      .rank-content {
        > div {
          margin-bottom: 10px;
          display: inline-block;
        }
      }
    }
  }
  .mark {
    margin-top: 10px;
    div {
      // height: 100px;
      display: flex;

      width: 95%;
      margin: 0 auto 30px;
      .el-input {
        display: inline-block;
        width: 300px;
      }
    }
  }
}
.pagination-block {
  margin-top: 20px;
  width: 100%;
  height: 50px;

  .el-pagination {
    float: right;
  }
}
</style>
