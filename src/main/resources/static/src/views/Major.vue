<template>
  <el-container>
        <el-header>       <Header />     </el-header>
    <Index class="index"></Index>
       
    <el-main>
           
      <div class="form-wrap">
        <div class="form-content">
          <el-form size="large" :inline="true" :model="form" label-width="92px">
            <el-form-item label="专业名称">
              <el-input v-model="form.majorName" placeholder="请输入院校名称" />
            </el-form-item>
            <el-form-item label="专业代码">
              <el-input v-model="form.code" placeholder="请输入专业代码" />
            </el-form-item>
            <el-form-item label="专业层次">
              <el-select
                v-model="form.argement"
                placeholder="请选择院校层次"
                @change="getCategory(form)"
              >
                <el-option label="普通本科" value="普通本科" />
                <el-option label="专科（高职）" value="专科（高职）" />
              </el-select>
            </el-form-item>
            <el-form-item label="专业门类">
              <el-tooltip
                class="box-item"
                effect="dark"
                content="请先选择专业层次"
                placement="top"
              >
                <el-select
                  v-model="form.category"
                  placeholder="请选择专业门类"
                  :disabled="selectIsDisabled.categoryIsDisabled"
                >
                  <el-option
                    v-for="item in selectType.listCategory"
                    :label="item"
                    :value="item"
                    :key="item"
                  />
                </el-select>
              </el-tooltip>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="searchMajor(form)"
                >查询</el-button
              >
              <el-button @click="resetForm()">重置</el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>
      <el-table :data="tableData.majorList" style="width: 100%">
        <el-table-column prop="majorName" label="专业名称" width="180">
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
                @click="getMajorDetail(scope)"
                >{{ scope.row.majorName }}</a
              >
            </el-tooltip>
          </template>
        </el-table-column>
        <el-table-column prop="category" label="专业门类" />
        <el-table-column prop="argement" label="专业层次" />
        <el-table-column prop="code" label="专业代码" />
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
import { onMounted, reactive } from "vue";
import { useRouter } from "vue-router";
import {
  getMajorList,
  getTypeeSelect,
  getCategorySelect,
} from "../request/api/request.js";
import Footer from "../components/Footer.vue";
import Header from "../components/Header.vue";
import Index from "../components/Menu.vue";
const router = useRouter();
const form = reactive({
  majorName: "",
  argement: "",
  category: "",
  typee: "",
  code: "",
  pageNum: 1,
  pageSize: 10,
});
const selectIsDisabled = reactive({
  categoryIsDisabled: true,
  typeeIsDisabled: true,
});

let tableData = reactive({
  majorList: [],
});
const selectType = reactive({
  listCategory: [],
});
onMounted(() => {
  searchMajor(form);
});

function resetForm() {
  form.majorName = "";
  form.argement = "";
  form.category = "";
  form.typee = "";
  form.code = "";
  selectIsDisabled.categoryIsDisabled = true;
  selectIsDisabled.typeeIsDisabled = true;
  searchMajor(form);
}
function getMajorDetail(scope) {
  router.push({
    path: `/majordata/index/${tableData.majorList[scope.$index].id}`,
  });
}
async function searchMajor(form) {
  let res = await getMajorList(form);
  // console.log(res)
  pagination.total = res.total;
  tableData.majorList = res.rows;
}
const pagination = reactive({
  total: 0,
  small: false,
  background: false,
  disabled: false,
});
//层级联动业务
function getCategory(form) {
  if (form.argement === "普通本科") {
    selectType.listCategory = [
      "哲学",
      "经济学",
      "法学",
      "教育学",
      "文学",
      "历史学",
      "理学",
      "工学",
      "农学",
      "医学",
      "管理学",
      "艺术学",
    ];
  } else {
    selectType.listCategory = [
      "农林牧渔大类",
      "资源环境与安全大类",
      "能源动力与材料大类",
      "土木建筑大类",
      "水利大类",
      "装备制造大类",
      "生物与化工大类",
      "轻工纺织大类",
      "文化艺术大类",
      "食品药品与粮食大类",
      "交通运输大类",
      "财经商贸大类",
      "电子与信息大类",
      "医药卫生大类",
    ];
  }
  selectIsDisabled.categoryIsDisabled = false;
}
const handleSizeChange = (val) => {
  form.pageSize = val;
  searchMajor(form);
  console.log(`${val} items per page`);
};
const handleCurrentChange = (val) => {
  form.pageNum = val;
  searchMajor(form);
  console.log(`current page: ${val}`);
};
</script>

<style lang="scss">
.el-header {
  margin-bottom: 30px;
}
.index {
  margin-bottom: -22px;
  margin-top: 30px;
}
.form-wrap {
  // margin-top: 20px;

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
