<template>
  <div class="wrap">
    <div class="title-wrap">
      <div class="left-title">院校风光</div>
      <div class="title-tab">
        <div class="active-tab">热门院校</div>
        <div>新高考解读</div>
        <div>升学之路</div>
        <div>生涯课堂</div>
        <div>专业探秘</div>
        <div>强基计划</div>
      </div>
      <div class="right-title">
        <a href="">更多</a>
        <i class="fa fa-angle-right"></i>
      </div>
    </div>
    <Vue3Marquee :pauseOnHover="true">
      <div class="slide-wrap">
        <div class="slide-content">
          <div class="cover">
            <i class="fa fa-toggle-right"></i>
            <img src="/src/assets/images/campus/beilin.jpg" alt="" />
            <div class="renqi_num">
              <i class="fa fa-user-circle-o"></i>人气值18.9万
            </div>
          </div>
          <p>北京林业大学</p>
        </div>
        <div class="slide-content">
          <div class="cover">
            <i class="fa fa-toggle-right"></i
            ><img src="../assets/images/campus/wuhan.jpg" alt="" />
            <div class="renqi_num">
              <i class="fa fa-user-circle-o"></i>人气值18.9万
            </div>
          </div>
          <p>武汉大学</p>
        </div>
        <div class="slide-content">
          <div class="cover">
            <i class="fa fa-toggle-right"></i
            ><img src="../assets/images/campus/hunan.jpg" alt="" />
            <div class="renqi_num">
              <i class="fa fa-user-circle-o"></i>人气值18.9万
            </div>
          </div>
          <p>湖南大学</p>
        </div>
        <div class="slide-content">
          <div class="cover">
            <i class="fa fa-toggle-right"></i
            ><img src="../assets/images/campus/zhongyiyao.jpg" alt="" />
            <div class="renqi_num">
              <i class="fa fa-user-circle-o"></i>人气值18.9万
            </div>
          </div>
          <p>中央民族大学</p>
        </div>
        <div class="slide-content">
          <div class="cover">
            <i class="fa fa-toggle-right"></i
            ><img src="../assets/images/carouselimages/6.jpg" alt="" />
            <div class="renqi_num">
              <i class="fa fa-user-circle-o"></i>人气值18.9万
            </div>
          </div>
          <p>山东农业大学</p>
        </div>
        <div class="slide-content">
          <div class="cover">
            <i class="fa fa-toggle-right"></i
            ><img src="../assets/images/campus/qinghua.webp" alt="" />
            <div class="renqi_num">
              <i class="fa fa-user-circle-o"></i>人气值18.9万
            </div>
          </div>
          <p>清华大学</p>
        </div>
        <div class="slide-content">
          <div class="cover">
            <i class="fa fa-toggle-right"></i
            ><img src="../assets/images/campus/keda.jpg" alt="" />
            <div class="renqi_num">
              <i class="fa fa-user-circle-o"></i>人气值18.9万
            </div>
          </div>
          <p>中国科学技术大学</p>
        </div>
        <div class="slide-content">
          <div class="cover">
            <i class="fa fa-toggle-right"></i
            ><img src="../assets/images/campus/renda.webp" alt="" />
            <div class="renqi_num">
              <i class="fa fa-user-circle-o"></i>人气值18.9万
            </div>
          </div>
          <p>中国人民大学</p>
        </div>
      </div>
    </Vue3Marquee>
    <div style="width: 100%; height: 100px; margin-top: 50px">
      <img
        style="height: 100%; width: 100%"
        src="../assets/images/banner.jpg"
        alt=""
      />
    </div>
  </div>
</template>

<script setup>
</script>

<style scoped lang="scss">
.wrap {
  .title-wrap {
    width: 100%;
    height: 50px;
    display: flex;
    justify-content: space-between;
    line-height: 47px;
    border-bottom: 1px solid rgb(0, 0, 0, 0.1);
    margin-bottom: 20px;
    .left-title {
      width: 90px;
      font-size: 20px;
      color: #000;
      position: relative;
      padding-left: 12px;
      height: 47px;
      line-height: 47px;
      margin-right: 80px;
      font-weight: 700;
      &::before {
        content: "";
        display: block;
        position: absolute;
        width: 2px;
        height: 18px;
        background: #67abff;
        top: 50%;
        margin-top: -9px;
        left: 0;
      }
    }
    .title-tab {
      font-size: 16px;
      color: #000;
      cursor: pointer;
      font-weight: 700;
      margin-right: 380px;
      .active-tab {
        color: #1e90ff;
      }
      & > div {
        display: inline-block;
        margin-right: 30px;
        &:hover {
          color: #67abff;
        }
      }
    }
    .right-title a,
    i {
      font-size: 15px;
      color: #67abff;
    }
  }

  .slide-wrap {
    position: relative;
    //width: 4480px;
    height: 301px;
    display: flex;
    .slide-content {
      width: 480px;
      height: 270px;
      margin: 0 20px;
      .cover {
        position: relative;
        .fa-toggle-right {
          position: absolute;
          left: 50%;
          top: 50%;
          color: #000;
          font-size: 17px;
        }
        img {
          width: 480px;
          height: 270px;
        }
        .renqi_num {
          position: absolute;
          bottom: 10px;
          left: 0;
          padding: 0 10px;
          height: 32px;
          background: rgba(0, 0, 0, 0.65);
          border-radius: 0 54px 54px 0;
          line-height: 32px;
          text-align: center;
          color: #fff;
          font-size: 12px;
          display: flex;
          justify-content: center;
          align-items: center;
        }
      }
      p {
        font-size: 16px;
        color: #000;
        margin: 10px 0 0;
        transition: all 0.4s;
        font-weight: 700;
        text-align: center;
      }
    }
  }
}
</style>
