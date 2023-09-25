<template>
  <el-container>
        <el-header>       <Header />     </el-header>    
    <Index />

    <el-main>
           
      <div class="carousel-wrap">
        <el-carousel trigger="click" height="460px" :loop="true">
          <el-carousel-item>
            <img src="../assets/images/carouselimages/1.jpg" alt="" />
          </el-carousel-item>
          <el-carousel-item>
            <img
              src="../assets/images/carouselimages/2.webp"
              alt=""
            /> </el-carousel-item
          ><el-carousel-item>
            <img
              src="../assets/images/carouselimages/3.webp"
              alt=""
            /> </el-carousel-item
          ><el-carousel-item>
            <img
              src="../assets/images/carouselimages/5.jpg"
              alt=""
            /> </el-carousel-item
          ><el-carousel-item>
            <img
              src="../assets/images/carouselimages/1000.webp"
              alt=""
            /> </el-carousel-item
          ><el-carousel-item>
            <img src="../assets/images/carouselimages/6.jpg" alt="" />
          </el-carousel-item>
        </el-carousel>
        <div class="right-board">
          <div class="right-content">
            <div class="content-img">
              <img src="../assets/images/zhineng2.png" alt="" />
            </div>
            <h3>2024高考大事</h3>
            <div class="month-news-wrap">
              <div class="month-news" v-for="item in images.rows" :key="item">
                <div class="month">{{ item.title }}</div>
                <div class="title-wrap">
                  <div
                    class="title"
                    v-for="title in item.data.split('，')"
                    :key="title"
                  >
                    <a href="">{{ title }}</a>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </div>
      <div class="hot-news">
        <el-row :gutter="20">
          <el-col :span="16" class="left-card">
            <el-card class="box-card">
              <template #header>
                <div class="card-header">
                  <span class="toutiao">热</span>
                  <span>
                    <a
                      href="https://gaokao.eol.cn/shan_dong/dongtai/202308/t20230804_2455700.shtml?proId=37"
                      >2023年双一流大学在山东省投档分数线汇总</a
                    >
                  </span>
                </div>
              </template>
              <div class="item">
                <a
                  href="https://news.eol.cn/meeting/202308/t20230816_2457007.shtml"
                  >教育部发布《中国语言生活状况报告2023》</a
                >
              </div>
              <div class="item">
                <a
                  href="https://gaokao.eol.cn/shan_dong/dongtai/202308/t20230804_2455648.shtml?proId=37"
                  >320020人！山东2023年高考本科录取人数公布</a
                >
              </div>
              <div class="item">
                <a
                  href="https://gaokao.eol.cn/shan_dong/dongtai/202308/t20230803_2455495.shtml?proId=37"
                  >山东省2023年体育类常规批第3次志愿投档情况</a
                >
              </div>
              <div class="item">
                <a href="https://mp.weixin.qq.com/s/-GrH4vSGA-sDvbPO80EVdQ"
                  >2023软科世界大学学术排名出炉</a
                >
              </div>
              <div class="item">
                <a
                  href="https://news.eol.cn/yaowen/202308/t20230814_2456725.shtml"
                  >区域教育高质量发展“南昌论坛”成功举办</a
                >
              </div>
              <div class="item">
                <a
                  href="https://news.eol.cn/yaowen/202308/t20230811_2456532.shtml"
                  >扩充政策岗位，稳住高校毕业生就业“基本盘”</a
                >
              </div>
            </el-card>
          </el-col>
          <el-col :span="8">
            <el-card>
              <div class="right-card">
                <div class="item-right">
                  <a href="https://www.gaokao.cn/guide" target="_blank">
                    <div class="right-part">
                      <h3>掌上高考APP</h3>
                      <p>点击进入<i class="fa fa-angle-right"></i></p>
                    </div>
                    <img src="../assets/images/gkcx_app.dafac7bc.png" alt=""
                  /></a>
                </div>
                <div class="item-right">
                  <a
                    href="https://gaokao.eol.cn/e_html/gk/zsgkapp/xc.html"
                    target="_blank"
                  >
                    <div class="right-part">
                      <h3>掌上高考公众号</h3>
                      <p>点击进入<i class="fa fa-angle-right"></i></p>
                    </div>
                    <img src="../assets/images/gkcx_wx.d46db8ac.png" alt=""
                  /></a>
                </div>
                <div class="item-right">
                  <a href="https://gaokao.eol.cn/he_bei/" target="_blank">
                    <div class="right-part">
                      <h3>河北志愿填报</h3>
                      <p>点击进入<i class="fa fa-angle-right"></i></p>
                    </div>
                    <img src="../assets/images/gkcx_tb.dac295b4.png" alt=""
                  /></a>
                </div>
                <div class="item-right">
                  <a
                    href="https://answer.eol.cn/polymerschool?gk_pc_index"
                    target="_blank"
                  >
                    <div class="right-part">
                      <h3>咨询招办</h3>
                      <p>点击进入<i class="fa fa-angle-right"></i></p>
                    </div>
                    <img src="../assets/images/gkcx_zx.0a3fb2f3.png" alt=""
                  /></a>
                </div>
              </div>
            </el-card>
          </el-col>
        </el-row>
      </div>

      <IndexMarquee />
         
    </el-main>
        <el-footer>       <Footer />     </el-footer>  
  </el-container>
</template>
<script setup>
import { reactive } from "vue";
import IndexMarquee from "../components/IndexMarquee.vue";
import Footer from "../components/Footer.vue";
import Header from "../components/Header.vue";
import Index from "../components/Menu.vue";
const images = reactive({
  // imageSrc: [
  //   "src/assets/images/carouselimages/01.jpeg",
  //   "src/assets/images/carouselimages/02.jpeg",
  //   "src/assets/images/carouselimages/03.jpeg",
  //   "src/assets/images/carouselimages/04.jpeg",
  //   "src/assets/images/carouselimages/05.jpeg",
  //   "src/assets/images/carouselimages/06.jpeg",
  // ],
  rows: [
    {
      searchValue: null,
      createBy: null,
      dataName: null,
      createTime: null,
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      id: 1,
      title: "1月",
      data: "特殊类型招生",
    },
    {
      searchValue: null,
      createBy: null,
      dataName: null,
      createTime: null,
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      id: 2,
      title: "2月",
      data: "艺考校考，高水平艺术团简章",
    },
    {
      searchValue: null,
      createBy: null,
      dataName: null,
      createTime: null,
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      id: 3,
      title: "3月",
      data: "保送生资格名单公示",
    },
    {
      searchValue: null,
      createBy: null,
      dataName: null,
      createTime: null,
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      id: 4,
      title: "4月",
      data: "招生简章，招生工作办法",
    },
    {
      searchValue: null,
      createBy: null,
      dataName: null,
      createTime: null,
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      id: 5,
      title: "5月",
      data: "强基计划，志愿填报政策",
    },
    {
      searchValue: null,
      createBy: null,
      dataName: null,
      createTime: null,
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      id: 6,
      title: "6月",
      data: "高考进行，高考查分",
    },
    {
      searchValue: null,
      createBy: null,
      dataName: null,
      createTime: null,
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      id: 7,
      title: "7月",
      data: "志愿填报，防范骗局",
    },
    {
      searchValue: null,
      createBy: null,
      dataName: null,
      createTime: null,
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      id: 8,
      title: "8月",
      data: "录取通知书查询，新生资助政策",
    },
    {
      searchValue: null,
      createBy: null,
      dataName: null,
      createTime: null,
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      id: 9,
      title: "9月",
      data: "新生入学，海军招飞",
    },
    {
      searchValue: null,
      createBy: null,
      dataName: null,
      createTime: null,
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      id: 10,
      title: "10月",
      data: "招飞体检，特殊类型招生",
    },
    {
      searchValue: null,
      createBy: null,
      dataName: null,
      createTime: null,
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      id: 11,
      title: "11月",
      data: "高考报名，艺考报名",
    },
    {
      searchValue: null,
      createBy: null,
      dataName: null,
      createTime: null,
      updateBy: null,
      updateTime: null,
      remark: null,
      params: {},
      id: 12,
      title: "12月",
      data: "艺考统考，高中学安排",
    },
  ],
});
</script>
<style lang="scss">
.el-container {
  width: 1260px;
  margin: 70px auto 30px;
  .el-header {
    height: 60px;
    margin-bottom: 20px;
  }
  .el-main {
    .carousel-wrap {
      position: relative;
      margin-top: -22px;

      .el-carousel {
        .el-carousel__container {
          .el-carousel__item img {
            width: 1260px;
            height: 460px;
          }

          .el-carousel__arrow--right {
            right: 320px;
          }
        }

        .el-carousel__indicators--horizontal {
          bottom: 0;
          left: 13%;
          transform: translateX(-50%);
        }
      }

      .right-board {
        position: absolute;
        right: 0;
        width: 300px;
        height: 100%;
        top: 0;
        //overflow: clip;
        background: rgba(0, 0, 0, 0.3);

        .right-content {
          padding: 20px;
          color: #fff;

          .content-img {
            img {
              width: 100%;
              height: 100%;
            }
          }

          h3 {
            margin-top: 10px;
            font-size: 18px;
            margin-bottom: 10px;
          }

          .month-news-wrap {
            width: 100%;
            height: 270px;
            overflow-y: scroll;

            &::-webkit-scrollbar {
              display: none;
            }

            .month-news {
              margin-top: 10px;

              .month {
                width: 40px;
                height: 20px;
                line-height: 20px;
                border-radius: 10px;
                background-color: #67abff;
                font-size: 12px;
                text-align: center;
                color: #fff;
              }

              .title-wrap {
                display: flex;
                margin-top: 10px;
                flex-wrap: wrap;
                justify-content: space-between;

                .title {
                  margin-right: 10px;

                  a {
                    color: #fff;
                    font-size: 14px;
                    font-weight: bold;

                    &:hover {
                      color: #5fd4fe;
                    }
                  }
                }
              }
            }
          }
        }
      }
    }

    .hot-news {
      margin: 15px 0 43px;
      height: 187px;

      .left-card {
        height: 100%;

        .box-card {
          height: 100%;

          .el-card__header {
            border-bottom: none;

            .card-header {
              font-size: 18px;
              font-weight: 700;
              overflow: hidden;
              text-overflow: ellipsis;
              white-space: nowrap;
              text-align: left;
              vertical-align: center;

              .toutiao {
                width: 35px;
                height: 23px;
                background: red;
                line-height: 23px;
                text-align: center;
                color: #fff;
                display: inline-block;
                font-size: 18px;
                padding: 2px;
                margin-right: 10px;
                border-radius: 30%;
              }
            }
          }

          .el-card__body {
            width: 100%;
            height: 100%;

            .item {
              box-sizing: border-box;
              width: 50%;
              float: left;
              margin-bottom: 16px;
              overflow: hidden;
              text-overflow: ellipsis;
              white-space: nowrap;
              padding-right: 10px;
              a {
                color: #000;
                &:hover {
                  color: #67abff;
                }
              }
            }
          }
        }
      }
      .right-card {
        height: 138px;
        box-sizing: border-box;
        display: flex;
        flex-wrap: wrap;
        .item-right {
          //float: left;
          box-sizing: border-box;
          margin-top: 10px;
          width: 50%;
          height: 50%;
          a {
            display: flex;
            justify-content: space-around;
            //align-items: center;
            color: #000;
            .right-part {
              //float: left;
              h3 {
                color: #000;
                font-size: 16px;
                margin-bottom: 15px;
                transition: all 0.2s linear;
              }
              p {
                font-size: 12px;
                color: #999;
                display: flex;
                justify-content: flex-start;
                align-items: center;
              }
            }
            img {
              display: inline-block;
              width: 45px;
              height: 45px;
            }
          }
        }
      }
    }
  }
  .el-footer {
  }
}
</style>
