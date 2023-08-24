<template>
  <el-breadcrumb :separator-icon="ArrowRight">
    <el-breadcrumb-item :to="{ path: '/index' }">首页</el-breadcrumb-item>
    <el-breadcrumb-item>专业大全</el-breadcrumb-item>
    <el-breadcrumb-item>{{props.breadCrumbData.category}}</el-breadcrumb-item>
    <el-breadcrumb-item>{{props.breadCrumbData.typee}}</el-breadcrumb-item>
  </el-breadcrumb>
</template>

<script setup>
import { ArrowRight } from '@element-plus/icons-vue'
const props =defineProps({
  breadCrumbData: {
    type: Object,
  }
})
</script>
