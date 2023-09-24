<template>
  <el-container>
        <el-header>       <Header />     </el-header>    
    <Index class="index"></Index>
    <el-main>
           
      <div class="form-wrap">
        <div class="form-content">
          <el-form size="large" :inline="true" :model="form" label-width="92px">
            <el-form-item label="院校名称">
              <el-input
                v-model="form.schoolName"
                placeholder="请输入院校名称"
              />
            </el-form-item>
            <el-form-item label="院校层次">
              <el-select v-model="form.argement" placeholder="请选择院校层次">
                <el-option label="普通本科" value="普通本科" />
                <el-option label="专科（高职）" value="专科（高职）" />
              </el-select>
            </el-form-item>
            <el-form-item label="办学类型">
              <el-select v-model="form.handleType" placeholder="请选择办学类型">
                <el-option
                  v-for="item in selectType.type"
                  :label="item.dictLabel"
                  :value="item.dictValue"
                />
              </el-select>
            </el-form-item>
            <el-form-item label="院校城市">
              <el-input v-model="form.city" placeholder="请输入院校城市" />
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="searchSchool(form)"
                >查询</el-button
              >
              <el-button @click="resetForm()">重置</el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>
      <el-table :data="tableData.schoolList" style="width: 100%">
        <el-table-column prop="schoolName" label="院校名称" width="180" >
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
        <el-table-column prop="schoolAddress" label="地址" width="700"   @click="getSchoolDetail(scope)"/>
        <el-table-column prop="argement" label="院校层次"   @click="getSchoolDetail(scope)"/>
        <el-table-column prop="handleType" label="办学类型"   @click="getSchoolDetail(scope)" />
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
import { computed, onMounted, ref, reactive } from "vue";
import { useRouter } from "vue-router";
import { getSchoolList } from "../request/api/request.js";
import IndexMarquee from "../components/IndexMarquee.vue";
import Footer from "../components/Footer.vue";
import Header from "../components/Header.vue";
import Index from "../components/Menu.vue";

const router = useRouter();

const props = {
  multiple: true,
  emitPath: true,
  checkStrictly: true,
};

const form = reactive({
  schoolName: "",
  argement: "",
  handleType: "",
  address: "",
  city: "",
  pageNum: 1,
  pageSize: 10,
});

let tableData = reactive({
  schoolList: [],
});

const selectType = reactive({
  type: [
    {
      searchValue: null,
      createBy: "admin",
      dataName: null,
      createTime: "2022-04-08 14:52:41",
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      dictCode: 104,
      dictSort: 0,
      dictLabel: "985工程",
      dictValue: "985工程",
      dictType: "school_handle_type",
      cssClass: null,
      listClass: "default",
      isDefault: "N",
      status: "0",
      default: false,
    },
    {
      searchValue: null,
      createBy: "admin",
      dataName: null,
      createTime: "2022-04-08 14:52:46",
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      dictCode: 105,
      dictSort: 0,
      dictLabel: "211工程",
      dictValue: "211工程",
      dictType: "school_handle_type",
      cssClass: null,
      listClass: "default",
      isDefault: "N",
      status: "0",
      default: false,
    },
    {
      searchValue: null,
      createBy: "admin",
      dataName: null,
      createTime: "2022-04-08 14:52:46",
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      dictCode: 105,
      dictSort: 0,
      dictLabel: "双一流",
      dictValue: "双一流",
      dictType: "school_handle_type",
      cssClass: null,
      listClass: "default",
      isDefault: "N",
      status: "0",
      default: false,
    },
  ],
});
onMounted(() => {
  searchSchool(form);
});
// onUpdated(() => {
//   searchSchool(form)
// })
function getSchoolDetail(scope) {
  //   console.log(scope)
  // schoolDetailStore.schoolDetail=scope.row
  // localStorage.setItem('schoolDetail',JSON.stringify(scope.row))
  console.log(scope);
  router.push({
    path: `/schooldata/index/${tableData.schoolList[scope.$index].id}`,
  });
}
function resetForm() {
  form.schoolName = "";
  form.argement = "";
  form.handleType = "";
  form.address = "";
  form.city = [];
  form.pageNum = 1;
  form.pageSize = 10;
}

async function searchSchool(form) {
  let res = await getSchoolList(form);
  console.log(res);
  pagination.total = res.total;
  tableData.schoolList = res.rows;
}
const pagination = reactive({
  total: 0,
  small: false,
  background: false,
  disabled: false,
});
const handleSizeChange = (val) => {
  form.pageSize = val;
  searchSchool(form);
  console.log(`${val} items per page`);
};
const handleCurrentChange = (val) => {
  form.pageNum = val;
  searchSchool(form);
  console.log(`current page: ${val}`);
};
</script>

<style lang="scss">
// .el-main {
//   .carousel-wrap {
//     position: relative;
//     margin-top: -22px;
//   }
// }
.el-header {
  // margin-bottom: 10px;
}
.index {
  // margin-top: 10px;

  margin-bottom: -22px;
}
.form-wrap {
  margin-top: 20px;

  .form-content {
    .el-form {
      .el-form-item {
        margin-bottom: 22px;

        .el-input__inner {
          width: 130px;
        }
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
