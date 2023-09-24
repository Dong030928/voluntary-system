<template>
  <div class="wrap">
    <el-card>
      <div class="title">
        <h1>{{ schoolDetailData.schoolDetail.schoolName }}</h1>
      </div>
      <div class="address"><i class="fa fa-map-marker"></i>{{schoolDetailData.schoolDetail.schoolAddress  }}</div>
      <!-- <div class="handleType"> -->
<!--        <span>{{schoolDetailData.schoolDetail.argement }}</span>-->
<!--        <span>{{schoolDetailData.schoolDetail.schoolType }}</span>-->
<!--        <span>{{schoolDetailData.schoolDetail.handleType }}</span>-->
      <!-- </div> -->
      <div class="url">
        <i class="fa fa-globe"></i>
        <span>官方网站：</span>
        {{schoolDetailData.schoolDetail.schoolUrl }}
      </div>
      <div class="phone">
        <i class="fa fa-phone"></i>
        <span>官方电话：</span>
  {{schoolDetailData.schoolDetail.schoolPhone }}
      </div>
      <!-- <div class="email">
        <i class="fa fa-envelope-o"></i>
        <span>电子邮箱：</span>
        {{schoolDetailData.schoolDetail.email }}
      </div> -->
    </el-card>
    <el-card>
      <!-- <div class="buildTime">
        <i class="fa fa-building"></i>
        <span>创建时间：</span>
        {{schoolDetailData.schoolDetail.startTime }}
      </div>
      <div class="charge">
        <i class="fa fa-hard-of-hearing"></i>
        <span>隶属于：</span>
        {{schoolDetailData.schoolDetail.sub }}
      </div> -->
      <div class="detail-address">
        <i class="fa fa-map-marker"></i>
        <span class="detail">详细介绍：</span>
        <div class="introduction">
          {{schoolDetailData.schoolDetail.schoolIntroduction }}
        </div>
      </div>
      <!-- <div class="area">
        <i class="fa fa-map-marker"></i>
        <span>详细地址：</span>
        {{schoolDetailData.schoolDetail.schoolAddress }}
      </div> -->
    </el-card>
  </div>
</template>

<script setup>
import {getSchoolDetail} from "../request/api/request.js";
import {computed, onMounted, onUpdated, reactive, ref} from "vue";
import {onBeforeRouteUpdate, useRoute} from "vue-router";
const route = useRoute();
const schoolDetailData = reactive({
  schoolDetail: {}
});

const numReg = /^[0-9]*$/
onMounted(() => {
  getDetail(route)
  console.log(route);
});
onUpdated(() => {
  getDetail(route)
  console.log(route.params.id);
})
async function getDetail(route) {
  if (numReg.test(route.params.id)) {
    let res = await getSchoolDetail('index/'+route.params.id);
    schoolDetailData.schoolDetail = res.rows;
  } else {
    let res = await getSchoolDetail('name/'+route.params.id);
    schoolDetailData.schoolDetail = res.rows;
  }
}
</script>

<style scoped lang="scss">
.wrap{
  .el-card{
    margin-top: 20px;
    & div{
      margin-bottom: 20px;
    }
    .title{
      font-size: 40px;
      color: #1872eb;
    }
    .address{
      margin-top: 20px;
      // .fa{

      // }
    }
    .handleType{
      span{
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
  .detail-address{
   .introduction{
    font-size: 18px;
    letter-spacing: 0.1em;
    line-height: 25px;
    margin-top: 10px;
   }
    .detail{
      color: #007acc;
      font-size: 22px;
      margin-left: 10px;
      margin-bottom: 10px;
    }
    .fa {
      color: #007acc;
      font-size: 22px;
      margin-left: 10px;
      margin-bottom: 10px;
    }
  }
 
}
</style>
