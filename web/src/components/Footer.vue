<template>
  <div class="wrap">
    <div class="left_introduce">
      <h3>系统使用说明</h3>
      <p>1、本查询系统的信息仅供参考，具体数据请以学校官网或考试院公布为准。</p>
      <p>2、本站数据未经授权严禁转载，违者将依法追究责任。</p>
      <p>
        3、如对本系统或相关服务有任何疑问，可发送邮件至：<a
          href="mailto:69455356@qq.com"
          class="hover_style"
          >69455356@qq.com</a
        >，或拨打电话15133807162。
      </p>
    </div>
    <!-- <div class="right_code clearfix">
      <div class="code_item margin_code_item"><img src="../assets/images/QQ图片20220823085236.jpg">
        <p>微信</p></div>
      <div class="code_item"><img src="../assets/images/QQ图片20220823085236.jpg">
        <p>微信</p></div>
    </div> -->
  </div>
  <div>
    <div class="copyright" style="display: block; position: relative">
      <div class="copyright-con">
        <p class="copy-first">
          <span class="span"><a href="" target="_Blank">冀A1-20192631</a></span>
          <span
            ><a href="https://beian.miit.gov.cn/" target="_Blank"
              >|<i>冀ICP备2019046552号</i> |</a
            ></span
          ><span class="span"
            ><a
              href="https://img.eol.cn/images/indexnew/www1024.jpg"
              target="_Blank"
              >京网文[2014]2016-306号</a
            ></span
          >
          |<span class="span"
            ><a
              href="http://www.beian.gov.cn/portal/registerSystemInfo?recordcode=11010802037859"
              target="_Blank"
              ><img src="" class="record" />京公网安备 11010802037859号</a
            ></span
          >
        </p>
        <p class="copy-first">
          <span>版权所有: 中教智网（北京）信息技术有限公司</span>
        </p>
      </div>
    </div>
  </div>
</template>

<script setup>
</script>

<style scoped lang="scss">
.wrap {
  width: 1200px;
  height: 170px;
  padding: 0 0 20px;
  margin: 0 auto;
  background: rgba(250, 250, 250, 0.96);

  .left_introduce {
    padding: 18px;
    float: left;

    h3 {
      font-size: 20px;
      color: rgb(0, 0, 0);
      margin-bottom: 30px;
    }

    p {
      font-size: 14px;
      color: rgb(0, 0, 0);
      margin-bottom: 15px;
      word-break: break-all;
    }
  }
  .right_code {
    float: right;
    height: 182px;
    padding: 20px;
    background: rgba(250, 250, 250, 0.96);
  }
  .code_item {
    float: right;
    text-align: center;
    margin-right: 66px;
    img {
      width: 135px;
      margin-bottom: 8px;
      height: 135px;
    }
  }
}
.copyright {
  width: 100%;
  height: auto;
  padding: 20px 0px 29px;
  color: rgb(51, 51, 51);
  text-align: center;
  line-height: 26px;
  font-size: 12px;
  background: rgb(255, 255, 255);
  margin: 0 auto;
  .copyright-con {
    position: relative;
    margin: 0 auto;
    width: 1200px;
    height: 50px;
    display: flex;
    flex-direction: column;
    //align-items: center;
    justify-content: center;
    .copy-first {
      text-align: center;
      color: rgb(0, 0, 0);
      font-size: 14px;
      margin: 10px auto 0px;
      span {
        padding: 0px 10px;
        color: rgb(0, 0, 0);
        font-size: 14px;
        a {
          color: #000;
        }
      }
    }
  }
}
</style>
