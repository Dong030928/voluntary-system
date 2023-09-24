<script setup>
import { ElMessage } from "element-plus";
import { useRouter } from "vue-router";
import { ref } from "vue";
import { getSchoolDetail, getMajorDetail } from "../request/api/request.js";
import { useUserStore } from '../store/user.js';

const userStore = useUserStore();
const router = useRouter();
const searchText = ref(null);


let logout = () => {
    userStore.logout();
    ElMessage.success("登出成功！");
}

async function searchAll () {
    let res1 = await getSchoolDetail("name/" + searchText.value);
    let res2 = await getMajorDetail("name/" + searchText.value);
    console.log(res1);
    if (res1.rows) {
        router.push({
            path: "/schooldata/index/" + searchText.value,
        });
    } else {
        if (res2.rows) {
            router.push({
                path: "/majordata/index/" + searchText.value,
            });
        } else {
            ElMessage({
                message: "没有找到相关信息",
                grouping: true,
                type: "warning",
            });
        }
    }
}

// 去登陆
function toLogin () {
    router.push({
        path: "/login",
    });
}
</script>

<template>
    <el-row :gutter="20">
        <el-col :span="2">
            <img class="logo"
                 src="../assets/images/logo.png"
                 alt="" />
        </el-col>
        <el-col :span="5">
            <img class="headerimg"
                 src="../assets/images/ai.png"
                 alt="" />
        </el-col>
        <el-col :span="10">
            <div class="input-wrap">
                <el-input v-model="searchText"
                          placeholder="查大学、查专业、查咨询"
                          autocomplete="off"></el-input>
                <el-button type="warning"
                           @click="searchAll">搜索</el-button>
            </div>
        </el-col>
        <el-col :span="3">
            <span>山东</span>
            <el-tooltip class="box-item"
                        effect="dark"
                        content="目前只为山东地区考生服务 其他地区逐步开放中"
                        placement="top">
                <a href=""
                   style="color: #000; margin-left: 10px"> [切换] </a>
            </el-tooltip>
        </el-col>
        <el-col :span="4">
            <el-button class="button2"
                       v-if="!userStore.isLogin"
                       size="small"
                       @click="toLogin">登录</el-button>
            <div class="userInfo"
                 v-else-if="userStore.isLogin">
                <div class="name">欢迎，<p style="color: rgb(255, 122, 74)">{{userStore.username}}</p>&nbsp;~</div>
                <el-button class="button3"
                           size="small"
                           @click="logout">退出登录</el-button>
            </div>

        </el-col>
    </el-row>
</template>
<style scoped lang="scss">
.el-row {
    margin-bottom: 20px;
    align-items: center;
    .el-col {
        text-align: center;
        // margin-bottom: 40px;
        .logo {
            width: 70px;
            height: 70px;
        }
        .headerimg {
            width: 180px;
            height: 40px;
        }
        .input-wrap {
            height: 40px;
            width: 465px;
            //margin-left: 75px;
            line-height: 40px;
            text-align: center;
            display: flex;
            .el-input {
                height: 40px;
            }
            .el-button {
                font-size: 17px;
                margin-left: 20px;
                width: 100px;
                height: 40px;
                background-color: #5fd4fe;
            }
        }
        .button2 {
            height: 40px;
            // 把这个登录按钮设计的好看一点
            background-color: #67abff;
            border-color: #5fd4fe;
            color: #fff;
            margin-right: 25px;
            width: 80px;
            // padding: 4px;
            border-radius: 10px;
            // margin-left: 20px;
            font-size: 17px;
        }
    }
}

.userInfo {
    display: flex;
    justify-content: center;
    align-items: center;
    .name {
        display: flex;
        font-size: 14px;
    }

    .button3 {
        margin-left: 16px;
        height: 40px;
        // 把这个登录按钮设计的好看一点
        background-color: #67abff;
        border-color: #5fd4fe;
        color: #fff;
        width: 84px;
        // padding: 4px;
        border-radius: 10px;
        // margin-left: 20px;
        font-size: 16px;
    }
}
</style>
