<template>
  <div class="title">登录志愿通</div>
  <div class="layout">
    <el-tabs type="border-card">
      <el-tab-pane label="登录">
        <el-form label-position="right"
                 label-width="60px"
                 style="max-width: 460px"
                 class="loginForm">
          <el-form-item label="邮箱：">
            <el-input type="text"
                      v-model="Email"/>
          </el-form-item>
          <el-form-item label="密码：">
            <el-input type="password"
                      v-model="password"/>
          </el-form-item>

          <el-row>
            <el-checkbox class="checkBox"
                         v-model="isAgree"
                         label="同意用户使用准则"
                         name="type"/>
          </el-row>
          <el-row>
            <el-button text>
              <a class="floatR"
                 @click="isChangePassword=true">忘记密码</a>
            </el-button>
          </el-row>
          <el-button v-if="isAgree"
                     type="primary"
                     class="loginBtn"
                     @click="login(newForm)">
            登录
          </el-button>
        </el-form>
      </el-tab-pane>

      <el-tab-pane label="注册">
        <el-form label-position="right"
                 label-width="100px"
                 style="max-width: 460px"
                 class="loginForm">
          <el-form-item label="邮箱：">
            <el-input v-model="rEmail"/>
          </el-form-item>
          <el-form-item label="密码：">
            <el-input type="password"
                      v-model="rPassword"/>
          </el-form-item>
          <el-form-item label="确认密码：">
            <el-input type="password"
                      v-model="confirmPassword"/>
          </el-form-item>

          <el-row>
            <el-checkbox class="checkBox"
                         v-model="rAgree"
                         label="同意用户使用准则"
                         name="type"/>
          </el-row>

          <el-button v-if="rAgree"
                     type="primary"
                     class="loginBtn"
                     @click="register(registerForm)">
            注册
          </el-button>
        </el-form>
      </el-tab-pane>
    </el-tabs>
  </div>

  <!-- 忘记密码弹窗 -->
  <teleport to="body">
    <el-dialog v-model="isChangePassword"
               title="修改密码"
               width="40%">
      <el-form label-position="right"
               label-width="100px"
               style="max-width: 460px"
               class="loginForm">
        <el-form-item label="邮箱：">
          <el-input v-model="mUsername"/>
        </el-form-item>
        <el-form-item label="密码：">
          <el-input type="password"
                    v-model="mPassword"/>
        </el-form-item>
        <el-form-item label="确认密码：">
          <el-input type="password"
                    v-model="mConfirmPassword"/>
        </el-form-item>

        <el-row>
          <el-checkbox class="checkBox"
                       v-model="mAgree"
                       label="同意用户使用准则"
                       name="type"/>
        </el-row>

        <el-button v-if="mAgree"
                   type="primary"
                   class="loginBtn"
                   @click="modifyPassword(modifyForm)">
          修改密码
        </el-button>
        <el-button v-if="mAgree"
                   type="primary"
                   class="loginBtn"
                   @click="isChangePassword=false">
          关闭页面
        </el-button>
      </el-form>
    </el-dialog>
  </teleport>
</template>
<script>
import {reactive, toRefs, ref, computed} from "@vue/reactivity";
import {ElMessage} from "element-plus";
import router from "../router/router";
import $ from 'jquery';
import {useUserStore} from '../store/user'

export default {
  setup() {
    const userStore = useUserStore();
    const REGISTER_URL = 'http://106.54.234.147:8080/user/account/register';
    const MODIFY_URL = 'http://106.54.234.147:8080/user/account/modify';

    const form = reactive({
      Email: "",
      password: "",
      isAgree: 0,
    });
    const registerForm = reactive({
      rEmail: "",
      rPassword: "",
      confirmPassword: "",
      rAgree: 0,
    });
    const modifyForm = reactive({
      mUsername: "",
      mPassword: "",
      mConfirmPassword: "",
      mAgree: 0,
    });

    let isChangePassword = ref(false);  // 控制修改密码的探窗
// 每次进入界面判断token是否过期，未过期就直接登录
    let jwtToken = localStorage.getItem("jwt_token");
    if (jwtToken != null) {
      userStore.token = jwtToken;
      userStore.getInfo({
        success() {
          router.push("/");
          userStore.pollingInfo = false;
        },
        error() {
          userStore.pollingInfo = false;
        }
      });
    } else {
      userStore.pollingInfo = false;
    }

    // 登录函数
    function login() {
      userStore.login({
        username: form.Email,
        password: form.password,
        success() {
          userStore.getInfo({
            success() {
              router.push('/')
              ElMessage.success("欢迎登陆，用户：" + userStore.username + "！")
            }
          })
        },
        error() {
          if (form.Email === "" || form.password === "") {
            ElMessage.error("请输入账号或密码！")
          } else {
            ElMessage.error("用户名不存在或者密码错误！")
          }
        }
      })
    }

    // 注册函数
    function register() {
        console.log(registerForm)
      $.ajax({
        url: REGISTER_URL,
        type: 'POST',
        data: {
          username: registerForm.rEmail,
          password: registerForm.rPassword,
          confirmPassword: registerForm.confirmPassword,
        },
        success(resp) {
          if (resp.data.message === 'register success') {
            ElMessage.success("注册成功，即将返回登陆界面！")
            setTimeout(() => {
              location.reload();
            }, 1000);

            router.push({path: "/login"});
          } else {
            ElMessage.error(resp.data.message);
          }
        }
      })
    }

    // 与注册函数公用了 registerForm
    function modifyPassword() {
      $.ajax({
        url: MODIFY_URL,
        type: 'POST',
        data: {
          username: modifyForm.mUsername,
          password: modifyForm.mPassword,
          confirmPassword: modifyForm.mConfirmPassword,
        },
        success(resp) {
          if (resp.data.message === 'modify success') {
            ElMessage.success("修改成功，即将返回登陆界面！")
            setTimeout(() => {
              location.reload();
            }, 1000);

            router.push({path: "/login"});
          } else {
            ElMessage.error(resp.data.message);
          }
        },
        error(resp) {
          console.log(resp);
        }
      })
    }

    return {
      isChangePassword,
      ...toRefs(form),
      ...toRefs(registerForm),
      ...toRefs(modifyForm),
      login,
      register,
      modifyPassword,
    };
  },
};
</script>

<style scoped>
.title {
  /* 标题的样式 */
  font-size: 24px;
  font-weight: 600;
  color: #303133;
  margin-bottom: 20px;
  /* taxt-align: center; */
  width: 140px;
  margin: 100px auto 50px;
  color: #67abff;
}

.layout {
  position: absolute;
  left: calc(50% - 200px);
  top: 25%;
  width: 400px;
}

.loginBtn {
  width: 100px;
}

.loginForm {
  text-align: center;
}

.checkBox {
  margin-left: 7px;
}

.inpWidth {
  width: 165px;
}

.floatR {
  font-size: 10px;
  margin-left: 9px;
  color: blue;
}
</style>
  