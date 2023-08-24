<template>
  <BreadCrumb :breadCrumbData="breadCrumbData.breadCrumb" />
  <div class="major-wrap">
    <el-card>
      <div class="title">
        <h1>{{ majorDetailData.majorDetail.majorName }}</h1>
      </div>
     <el-divider></el-divider>
      <span>{{majorDetailData.majorDetail.argement}}</span>|
      <span>专业代码：{{majorDetailData.majorDetail.code}}</span>|
      <span>修业年限：{{majorDetailData.majorDetail.studyTime}}</span>|
      <span>授予学位：{{majorDetailData.majorDetail.degree}}</span>|
    </el-card>
    <el-card>
      <div class="major-desc">专业简介</div>
      <div class="major-desc-content">
        {{majorDetailData.majorDetail.majorIntroduction}}
      </div>
    </el-card>

  </div>
</template>

<script setup>
import {getMajorDetail} from "../request/api/request.js";
import {computed, onMounted, onUpdated, reactive} from "vue";
import BreadCrumb from "../components/BreadCrumb.vue";
import {useRoute} from "vue-router";

const route = useRoute();
const majorDetailData = reactive({
  majorDetail: {}
});
const profile = computed(() => {
  if (majorDetailData.majorDetail.profile) {
    return majorDetailData.majorDetail.profile.split('*');
  }
  return [];
});
const breadCrumbData = reactive({
  breadCrumb: {}
});
const numReg = /^[0-9]*$/
onMounted(() => {
  getDetail(route)
});
onUpdated(() => {
  getDetail(route)
});
async function getDetail(route) {
  if (numReg.test(route.params.id)){
    let res = await getMajorDetail(route.params.id);
    breadCrumbData.breadCrumb.category = res.rows.category;
    breadCrumbData.breadCrumb.typee = res.rows.typee;
    majorDetailData.majorDetail = res.rows;
  }else {
    let res = await getMajorDetail('name/'+route.params.id);
    breadCrumbData.breadCrumb.category = res.rows.category;
    breadCrumbData.breadCrumb.typee = res.rows.typee;
    majorDetailData.majorDetail = res.rows;
  }

}
</script>

<style scoped lang="scss">
.major-wrap {
  .el-card {
    margin-top: 20px;

    & div {
      margin-bottom: 20px;
    }

    .title {
      font-size: 40px;
    }

    .handleType {
      span {
        display: inline-block;
        //width: 50px;
        height: 20px;
        margin-right: 20px;
        line-height: 20px;
        text-align: center;
        font-size: 12px;
        border: 1px solid #3aa0ff;
        background-color: #fff;
        color: #3aa0ff;
        border-radius: 10px;
      }
    }
  }


}
</style>
