<template>
  <el-container>
        <el-header>       <Header />     </el-header>
    <Index class="index"></Index>
       
    <el-main>
           
      <div class="form-wrap">
        <div class="form-content">
          <el-form size="large" :inline="true" :model="form" label-width="92px">
            <el-form-item label="填报批次">
              <el-select v-model="form.state" placeholder="请选择填报批次">
                <el-option label="普通类一段" value="普通类一段" />
                <el-option label="普通类二段" value="普通类二段" />
                <el-option label="普通类三段" value="普通类三段" />
              </el-select>
            </el-form-item>
            <el-form-item label="专业层次">
              <el-select
                v-model="form.argement"
                placeholder="请选择专业层次"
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
          </el-form>
        </div>
        <div class="form-content">
          <el-form size="large" :inline="true" :model="form" label-width="92px">
            <el-form-item label="院校名称">
              <el-input
                v-model="form.schoolName"
                placeholder="请输入院校名称"
              />
            </el-form-item>
            <el-form-item label="专业名称">
              <el-input v-model="form.majorName" placeholder="请输入院校名称" />
            </el-form-item>
            <el-form-item label="主要选科">
              <el-input v-model="form.subject" placeholder="请输入主要选科" />
            </el-form-item>
            <!--        <el-form-item label="院校类型">-->
            <!--          <el-select v-model="form.region" placeholder="请选择院校类型">-->
            <!--            <el-option label="Zone one" value="shanghai"/>-->
            <!--            <el-option label="Zone two" value="beijing"/>-->
            <!--          </el-select>-->
            <!--        </el-form-item>-->
            <el-form-item>
              <el-button type="primary" @click="searchVolunteer(form)"
                >查询</el-button
              >
              <el-button @click="resetForm()">重置</el-button>
            </el-form-item>
          </el-form>
        </div>
      </div>
      <div class="mark-wrap">
        <div><h2>当前成绩</h2></div>
        <div class="changebtn">
          <el-button type="warning" @click="changeScore(form)"
            >修改成绩</el-button
          >
          <el-dialog
            v-model="markData.dialogTableVisible"
            title="请修改您的高考信息"
          >
            <span>请选择高考科目：</span
            ><el-checkbox-group v-model="markData.subjects" :max="3">
              <el-checkbox label="物理">物理</el-checkbox>
              <el-checkbox label="历史">历史</el-checkbox>
              <el-checkbox label="化学">化学</el-checkbox>
              <el-checkbox label="生物">生物</el-checkbox>
              <el-checkbox label="地理">地理</el-checkbox>
              <el-checkbox label="政治">政治</el-checkbox>
            </el-checkbox-group>
            <div class="score-wrap">
              <div class="mark-content">
                <div>请输入高考成绩：</div>
                <el-input v-model="markData.mark" placeholder="请输入高考分数">
                  <template #append>分</template>
                </el-input>
              </div>
              <div class="rank-content">
                <div>高考位次：</div>
                <el-input v-model="markData.rank" placeholder="请输入高考位次">
                  <template #append>位</template>
                </el-input>
              </div>
              <div></div>
            </div>
          </el-dialog>
        </div>
        <div class="mark">
          <div>
            <el-input v-model="markData.mark">
              <template #prepend>高考成绩</template>
            </el-input>
            <el-input v-model="markData.rank">
              <template #prepend>高考位次</template>
            </el-input>
            <el-input v-model="markData.subjects">
              <template #prepend>选考科目</template>
            </el-input>
          </div>
        </div>
      </div>
      <el-table
        :data="tableData.columList"
        style="width: 100%"
        ref="multipleTableRef"
      >
        <el-table-column type="index" />
        <el-table-column prop="schoolName" label="院校名称" width="180">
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
        <el-table-column prop="majorName" label="专业名称" width="180">
          <template v-slot="scope">
            <el-tooltip
              class="box-item"
              effect="dark"
              content="点击查看专业详情"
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
        <el-table-column prop="schoolCode" label="院校代号" />
        <el-table-column prop="schoolName" label="院校名称" width="180">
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
        <el-table-column prop="volunteerBatch" label="志愿批次" />
        <el-table-column prop="volunteerScore" label="录取分数" />
        <el-table-column prop="volunteerRanking" label="录取排名" />
        <el-table-column prop="volunteerSubject" label="科目要求" />
        　<el-table-column label="操作" align="center" min-width="100">
          　　　　<template slot-scope="scope">
            　　　　　　<el-button
              type="text"
              @click="addTovolunteerList(scope)"
              >查看详情</el-button
            >
            　　　　</template
          >
          　　</el-table-column
        >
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
import { useRouter } from "vue-router";
import { onMounted, reactive, ref } from "vue";
import { volunteerStore } from "../store/school.js";
import Footer from "../components/Footer.vue";
import Header from "../components/Header.vue";
import Index from "../components/Menu.vue";
import {
  getCategorySelect,
  getTypeeSelect,
  getVolunteer,
} from "../request/api/request.js";
//pageNum=1&pageSize=10&majorName=&orde=16931&state=1&fraction=600&category=&typee=&argement=本科&schoolType=&handleType=公办&year=2021&radio=1&userName=zz5933&city%5B0%5D=北京市
const router = useRouter();
const volunteerListStore = volunteerStore();

const form = reactive({
  state: "",
  majorName: "",
  order: "", //位次
  fraction: "", //分数
  argement: "",
  category: "",
  typee: "",
  schoolName: "",
  handleType: "",
  year: "",
  subject: "",
  city: [],
  pageNum: 1,
  pageSize: 10,
});
const selectIsDisabled = reactive({
  categoryIsDisabled: true,
  typeeIsDisabled: true,
});
const volunteerList = ref(null);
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
  ],
  listCategory: [],
  listTypee: [],
});
const markData = reactive({
  dialogTableVisible: false,
  mark: "",
  rank: "",
  subjects: [],
});
const props = {
  multiple: true,
  emitPath: true,
  checkStrictly: true,
};

const options = [
  {
    value: "北京市",
    label: "北京市",
    children: [
      {
        value: "北京市",
        label: "北京市",
      },
    ],
  },
  {
    value: "天津市",
    label: "天津市",
    children: [
      {
        value: "天津市",
        label: "天津市",
      },
    ],
  },
  {
    value: "河北省",
    label: "河北省",
    children: [
      {
        value: "石家庄市",
        label: "石家庄市",
      },
      {
        value: "唐山市",
        label: "唐山市",
      },
      {
        value: "秦皇岛市",
        label: "秦皇岛市",
      },
      {
        value: "邯郸市",
        label: "邯郸市",
      },
      {
        value: "邢台市",
        label: "邢台市",
      },
      {
        value: "保定市",
        label: "保定市",
      },
      {
        value: "张家口市",
        label: "张家口市",
      },
      {
        value: "承德市",
        label: "承德市",
      },
      {
        value: "沧州市",
        label: "沧州市",
      },
      {
        value: "廊坊市",
        label: "廊坊市",
      },
      {
        value: "衡水市",
        label: "衡水市",
      },
    ],
  },
  {
    value: "山西省",
    label: "山西省",
    children: [
      {
        value: "太原市",
        label: "太原市",
      },
      {
        value: "大同市",
        label: "大同市",
      },
      {
        value: "阳泉市",
        label: "阳泉市",
      },
      {
        value: "长治市",
        label: "长治市",
      },
      {
        value: "晋城市",
        label: "晋城市",
      },
      {
        value: "朔州市",
        label: "朔州市",
      },
      {
        value: "晋中市",
        label: "晋中市",
      },
      {
        value: "运城市",
        label: "运城市",
      },
      {
        value: "忻州市",
        label: "忻州市",
      },
      {
        value: "临汾市",
        label: "临汾市",
      },
      {
        value: "吕梁市",
        label: "吕梁市",
      },
    ],
  },
  {
    value: "内蒙古自治区",
    label: "内蒙古自治区",
    children: [
      {
        value: "呼和浩特市",
        label: "呼和浩特市",
      },
      {
        value: "包头市",
        label: "包头",
      },
      {
        value: "乌海市",
        label: "乌海市",
      },
      {
        value: "赤峰市",
        label: "赤峰市",
      },
      {
        value: "通辽市",
        label: "通辽市",
      },
      {
        value: "鄂尔多斯市",
        label: "鄂尔多斯市",
      },
      {
        value: "呼伦贝尔市",
        label: "呼伦贝尔市",
      },
      {
        value: "巴彦淖尔市",
        label: "巴彦淖尔市",
      },
      {
        value: "乌兰察布市",
        label: "乌兰察布市",
      },
      {
        value: "兴安盟",
        label: "兴安盟",
      },
      {
        value: "锡林郭勒盟",
        label: "锡林郭勒盟",
      },
      {
        value: "阿拉善盟",
        label: "阿拉善盟",
      },
    ],
  },
  {
    value: "辽宁省",
    label: "辽宁省",
    children: [
      {
        value: "沈阳市",
        label: "沈阳市",
      },
      {
        value: "大连市",
        label: "大连市",
      },
      {
        value: "鞍山市",
        label: "鞍山市",
      },
      {
        value: "抚顺市",
        label: "抚顺市",
      },
      {
        value: "本溪市",
        label: "本溪市",
      },
      {
        value: "丹东市",
        label: "丹东市",
      },
      {
        value: "锦州市",
        label: "锦州市",
      },
      {
        value: "营口市",
        label: "营口市",
      },
      {
        value: "阜新市",
        label: "阜新市",
      },
      {
        value: "辽阳市",
        label: "辽阳市",
      },
      {
        value: "盘锦市",
        label: "盘锦市",
      },
      {
        value: "铁岭市",
        label: "铁岭市",
      },
      {
        value: "朝阳市",
        label: "朝阳市",
      },
      {
        value: "葫芦岛市",
        label: "葫芦岛市",
      },
    ],
  },
  {
    value: "吉林省",
    label: "吉林省",
    children: [
      {
        value: "长春市",
        label: "长春市",
      },
      {
        value: "吉林市",
        label: "吉林市",
      },
      {
        value: "四平市",
        label: "四平市",
      },
      {
        value: "辽源市",
        label: "辽源市",
      },
      {
        value: "通化市",
        label: "通化市",
      },
      {
        value: "白山市",
        label: "白山市",
      },
      {
        value: "松原市",
        label: "松原市",
      },
      {
        value: "白城市",
        label: "白城市",
      },
      {
        value: "延边朝鲜族自治州",
        label: "延边朝鲜族自治州",
      },
    ],
  },
  {
    value: "黑龙江省",
    label: "黑龙江省",
    children: [
      {
        value: "哈尔滨市",
        label: "哈尔滨市",
      },
      {
        value: "齐齐哈尔市",
        label: "齐齐哈尔市",
      },
      {
        value: "鸡西市",
        label: "鸡西市",
      },
    ],
  },
  {
    value: "江苏省",
    label: "江苏省",
    children: [
      {
        value: "南京市",
        label: "南京市",
      },
      {
        value: "无锡市",
        label: "无锡市",
      },
      {
        value: "徐州市",
        label: "徐州市",
      },
      {
        value: "常州市",
        label: "常州市",
      },
      {
        value: "苏州市",
        label: "苏州市",
      },
      {
        value: "南通市",
        label: "南通市",
      },
      {
        value: "连云港市",
        label: "连云港市",
      },
      {
        value: "淮安市",
        label: "淮安市",
      },
      {
        value: "盐城市",
        label: "盐城市",
      },
      {
        value: "扬州市",
        label: "扬州市",
      },
      {
        value: "镇江市",
        label: "镇江市",
      },
      {
        value: "泰州市",
        label: "泰州市",
      },
      {
        value: "宿迁市",
        label: "宿迁市",
      },
    ],
  },
  {
    value: "浙江省",
    label: "浙江省",
    children: [
      {
        value: "杭州市",
        label: "杭州市",
      },
      {
        value: "宁波市",
        label: "宁波市",
      },
      {
        value: "温州市",
        label: "温州市",
      },
      {
        value: "嘉兴市",
        label: "嘉兴市",
      },
      {
        value: "湖州市",
        label: "湖州市",
      },
      {
        value: "绍兴市",
        label: "绍兴市",
      },
      {
        value: "金华市",
        label: "金华市",
      },
      {
        value: "衢州市",
        label: "衢州市",
      },
      {
        value: "舟山市",
        label: "舟山市",
      },
      {
        value: "台州市",
        label: "台州市",
      },
      {
        value: "丽水市",
        label: "丽水市",
      },
    ],
  },
  {
    value: "安徽省",
    label: "安徽省",
    children: [
      {
        value: "合肥市",
        label: "合肥市",
      },
      {
        value: "芜湖市",
        label: "芜湖市",
      },
      {
        value: "蚌埠市",
        label: "蚌埠市",
      },
      {
        value: "淮南市",
        label: "淮南市",
      },
      {
        value: "马鞍山市",
        label: "马鞍山市",
      },
      {
        value: "淮北市",
        label: "淮北市",
      },
      {
        value: "铜陵市",
        label: "铜陵市",
      },
      {
        value: "安庆市",
        label: "安庆市",
      },
      {
        value: "黄山市",
        label: "黄山市",
      },
      {
        value: "滁州市",
        label: "滁州市",
      },
      {
        value: "阜阳市",
        label: "阜阳市",
      },
      {
        value: "宿州市",
        label: "宿州市",
      },
      {
        value: "六安市",
        label: "六安市",
      },
      {
        value: "亳州市",
        label: "亳州市",
      },
      {
        value: "池州市",
        label: "池州市",
      },
      {
        value: "宣城市",
        label: "宣城市",
      },
    ],
  },
  {
    value: "福建省",
    label: "福建省",
    children: [
      {
        value: "福州市",
        label: "福州市",
      },
      {
        value: "厦门市",
        label: "厦门市",
      },
      {
        value: "莆田市",
        label: "莆田市",
      },
      {
        value: "三明市",
        label: "三明市",
      },
      {
        value: "泉州市",
        label: "泉州市",
      },
      {
        value: "漳州市",
        label: "漳州市",
      },
      {
        value: "南平市",
        label: "南平市",
      },
      {
        value: "龙岩市",
        label: "龙岩市",
      },
      {
        value: "宁德市",
        label: "宁德市",
      },
    ],
  },
  {
    value: "江西省",
    label: "江西省",
    children: [
      {
        value: "南昌市",
        label: "南昌市",
      },
      {
        value: "景德镇市",
        label: "景德镇市",
      },
      {
        value: "萍乡市",
        label: "萍乡市",
      },
      {
        value: "九江市",
        label: "九江市",
      },
      {
        value: "新余市",
        label: "新余市",
      },
      {
        value: "鹰潭市",
        label: "鹰潭市",
      },
      {
        value: "赣州市",
        label: "赣州市",
      },
      {
        value: "吉安市",
        label: "吉安市",
      },
      {
        value: "宜春市",
        label: "宜春市",
      },
      {
        value: "抚州市",
        label: "抚州市",
      },
      {
        value: "上饶市",
        label: "上饶市",
      },
    ],
  },
  {
    value: "山东省",
    label: "山东省",
    children: [
      {
        value: "济南市",
        label: "济南市",
      },
      {
        value: "青岛市",
        label: "青岛市",
      },
      {
        value: "淄博市",
        label: "淄博市",
      },
      {
        value: "枣庄市",
        label: "枣庄市",
      },
      {
        value: "东营市",
        label: "东营市",
      },
      {
        value: "烟台市",
        label: "烟台市",
      },
      {
        value: "潍坊市",
        label: "潍坊市",
      },
      {
        value: "济宁市",
        label: "济宁市",
      },
      {
        value: "泰安市",
        label: "泰安市",
      },
      {
        value: "威海市",
        label: "威海市",
      },
      {
        value: "日照市",
        label: "日照市",
      },
      {
        value: "莱芜市",
        label: "莱芜市",
      },
      {
        value: "临沂市",
        label: "临沂市",
      },
      {
        value: "德州市",
        label: "德州市",
      },
      {
        value: "聊城市",
        label: "聊城市",
      },
      {
        value: "滨州市",
        label: "滨州市",
      },
      {
        value: "菏泽市",
        label: "菏泽市",
      },
    ],
  },
  {
    value: "河南省",
    label: "河南省",
    children: [
      {
        value: "郑州市",
        label: "郑州市",
      },
      {
        value: "开封市",
        label: "开封市",
      },
      {
        value: "洛阳市",
        label: "洛阳市",
      },
      {
        value: "平顶山市",
        label: "平顶山市",
      },
      {
        value: "安阳市",
        label: "安阳市",
      },
      {
        value: "鹤壁市",
        label: "鹤壁市",
      },
      {
        value: "新乡市",
        label: "新乡市",
      },
      {
        value: "焦作市",
        label: "焦作市",
      },
      {
        value: "濮阳市",
        label: "濮阳市",
      },
      {
        value: "许昌市",
        label: "许昌市",
      },
      {
        value: "漯河市",
        label: "漯河市",
      },
      {
        value: "三门峡市",
        label: "三门峡市",
      },
      {
        value: "南阳市",
        label: "南阳市",
      },
      {
        value: "商丘市",
        label: "商丘市",
      },
      {
        value: "信阳市",
        label: "信阳市",
      },
      {
        value: "周口市",
        label: "周口市",
      },
      {
        value: "驻马店市",
        label: "驻马店市",
      },
      {
        value: "省直辖县级行政区划",
        label: "省直辖县级行政区划",
      },
    ],
  },
  {
    value: "湖北省",
    label: "湖北省",
    children: [
      {
        value: "武汉市",
        label: "武汉市",
      },
      {
        value: "黄石市",
        label: "黄石市",
      },
      {
        value: "十堰市",
        label: "十堰市",
      },
      {
        value: "宜昌市",
        label: "宜昌市",
      },
      {
        value: "襄阳市",
        label: "襄阳市",
      },
      {
        value: "鄂州市",
        label: "鄂州市",
      },
      {
        value: "荆门市",
        label: "荆门市",
      },
      {
        value: "孝感市",
        label: "孝感市",
      },
      {
        value: "荆州市",
        label: "荆州市",
      },
      {
        value: "黄冈市",
        label: "黄冈市",
      },
      {
        value: "咸宁市",
        label: "咸宁市",
      },
      {
        value: "随州市",
        label: "随州市",
      },
      {
        value: "恩施土家族苗族自治州",
        label: "恩施土家族苗族自治州",
      },
      {
        value: "省直辖县级行政区划",
        label: "省直辖县级行政区划",
      },
    ],
  },
  {
    value: "湖南省",
    label: "湖南省",
    children: [
      {
        value: "长沙市",
        label: "长沙市",
      },
      {
        value: "株洲市",
        label: "株洲市",
      },
      {
        value: "湘潭市",
        label: "湘潭市",
      },
      {
        value: "衡阳市",
        label: "衡阳市",
      },
      {
        value: "邵阳市",
        label: "邵阳市",
      },
      {
        value: "岳阳市",
        label: "岳阳市",
      },
      {
        value: "常德市",
        label: "常德市",
      },
      {
        value: "张家界市",
        label: "张家界市",
      },
      {
        value: "益阳市",
        label: "益阳市",
      },
      {
        value: "郴州市",
        label: "郴州市",
      },
      {
        value: "永州市",
        label: "永州市",
      },
      {
        value: "怀化市",
        label: "怀化市",
      },
      {
        value: "娄底市",
        label: "娄底市",
      },
      {
        value: "湘西土家族苗族自治州",
        label: "湘西土家族苗族自治州",
      },
    ],
  },
  {
    value: "广东省",
    label: "广东省",
    children: [
      {
        value: "广州市",
        label: "广州市",
      },
      {
        value: "韶关市",
        label: "韶关市",
      },
      {
        value: "深圳市",
        label: "深圳市",
      },
      {
        value: "珠海市",
        label: "珠海市",
      },
      {
        value: "汕头市",
        label: "汕头市",
      },
      {
        value: "佛山市",
        label: "佛山市",
      },
      {
        value: "江门市",
        label: "江门市",
      },
      {
        value: "湛江市",
        label: "湛江市",
      },
      {
        value: "茂名市",
        label: "茂名市",
      },
      {
        value: "肇庆市",
        label: "肇庆市",
      },
      {
        value: "惠州市",
        label: "惠州市",
      },
      {
        value: "梅州市",
        label: "梅州市",
      },
      {
        value: "汕尾市",
        label: "汕尾市",
      },
      {
        value: "河源市",
        label: "河源市",
      },
      {
        value: "阳江市",
        label: "阳江市",
      },
      {
        value: "清远市",
        label: "清远市",
      },
      {
        value: "东莞市",
        label: "东莞市",
      },
      {
        value: "中山市",
        label: "中山市",
      },
      {
        value: "潮州市",
        label: "潮州市",
      },
      {
        value: "揭阳市",
        label: "揭阳市",
      },
      {
        value: "云浮市",
        label: "云浮市",
      },
    ],
  },
  {
    value: "广西壮族自治区",
    label: "广西壮族自治区",
    children: [
      {
        value: "南宁市",
        label: "南宁市",
      },
      {
        value: "柳州市",
        label: "柳州市",
      },
      {
        value: "桂林市",
        label: "桂林市",
      },
      {
        value: "梧州市",
        label: "梧州市",
      },
      {
        value: "北海市",
        label: "北海市",
      },
      {
        value: "防城港市",
        label: "防城港市",
      },
      {
        value: "钦州市",
        label: "钦州市",
      },
      {
        value: "贵港市",
        label: "贵港市",
      },
      {
        value: "玉林市",
        label: "玉林市",
      },
      {
        value: "百色市",
        label: "百色市",
      },
      {
        value: "贺州市",
        label: "贺州市",
      },
      {
        value: "河池市",
        label: "河池市",
      },
      {
        value: "来宾市",
        label: "来宾市",
      },
      {
        value: "崇左市",
        label: "崇左市",
      },
    ],
  },
  {
    value: "海南省",
    label: "海南省",
    children: [
      {
        value: "海口市",
        label: "海口市",
      },
      {
        value: "三亚市",
        label: "三亚市",
      },
      {
        value: "三沙市",
        label: "三沙市",
      },
      {
        value: "儋州市",
        label: "儋州市",
      },
      {
        value: "省直辖县级行政区划",
        label: "省直辖县级行政区划",
      },
    ],
  },
  {
    value: "重庆市",
    label: "重庆市",
    children: [
      {
        value: "重庆市",
        label: "重庆市",
      },
    ],
  },
  {
    value: "四川省",
    label: "四川省",
    children: [
      {
        value: "成都市",
        label: "成都市",
      },
      {
        value: "自贡市",
        label: "自贡市",
      },
      {
        value: "攀枝花市",
        label: "攀枝花市",
      },
      {
        value: "泸州市",
        label: "泸州市",
      },
      {
        value: "德阳市",
        label: "德阳市",
      },
      {
        value: "绵阳市",
        label: "绵阳市",
      },
      {
        value: "广元市",
        label: "广元市",
      },
      {
        value: "遂宁市",
        label: "遂宁市",
      },
      {
        value: "内江市",
        label: "内江市",
      },
      {
        value: "乐山市",
        label: "乐山市",
      },
      {
        value: "南充市",
        label: "南充市",
      },
      {
        value: "眉山市",
        label: "眉山市",
      },
      {
        value: "宜宾市",
        label: "宜宾市",
      },
      {
        value: "广安市",
        label: "广安市",
      },
      {
        value: "达州市",
        label: "达州市",
      },
      {
        value: "雅安市",
        label: "雅安市",
      },
      {
        value: "巴中市",
        label: "巴中市",
      },
      {
        value: "资阳市",
        label: "资阳市",
      },
      {
        value: "阿坝藏族羌族自治州",
        label: "阿坝藏族羌族自治州",
      },
      {
        value: "甘孜藏族自治州",
        label: "甘孜藏族自治州",
      },
      {
        value: "凉山彝族自治州",
        label: "凉山彝族自治州",
      },
    ],
  },
  {
    value: "贵州省",
    label: "贵州省",
    children: [
      {
        value: "贵阳市",
        label: "贵阳市",
      },
      {
        value: "六盘水市",
        label: "六盘水市",
      },
      {
        value: "遵义市",
        label: "遵义市",
      },
      {
        value: "安顺市",
        label: "安顺市",
      },
      {
        value: "毕节市",
        label: "毕节市",
      },
      {
        value: "铜仁市",
        label: "铜仁市",
      },
      {
        value: "黔西南布依族苗族自治州",
        label: "黔西南布依族苗族自治州",
      },
      {
        value: "黔东南苗族侗族自治州",
        label: "黔东南苗族侗族自治州",
      },
      {
        value: "黔南布依族苗族自治州",
        label: "黔南布依族苗族自治州",
      },
    ],
  },
  {
    value: "云南省",
    label: "云南省",
    children: [
      {
        value: "昆明市",
        label: "昆明市",
      },
      {
        value: "曲靖市",
        label: "曲靖市",
      },
      {
        value: "玉溪市",
        label: "玉溪市",
      },
      {
        value: "保山市",
        label: "保山市",
      },
      {
        value: "昭通市",
        label: "昭通市",
      },
      {
        value: "普洱市",
        label: "普洱市",
      },
      {
        value: "临沧市",
        label: "临沧市",
      },
      {
        value: "楚雄彝族自治州",
        label: "楚雄彝族自治州",
      },
      {
        value: "红河哈尼族彝族自治州",
        label: "红河哈尼族彝族自治州",
      },
      {
        value: "文山壮族苗族自治州",
        label: "文山壮族苗族自治州",
      },
      {
        value: "西双版纳傣族自治州",
        label: "西双版纳傣族自治州",
      },
      {
        value: "大理白族自治州",
        label: "大理白族自治州",
      },
      {
        value: "德宏傣族景颇族自治州",
        label: "德宏傣族景颇族自治州",
      },
      {
        value: "怒江傈僳族自治州",
        label: "怒江傈僳族自治州",
      },
      {
        value: "迪庆藏族自治州",
        label: "迪庆藏族自治州",
      },
    ],
  },
  {
    value: "西藏自治区",
    label: "西藏自治区",
    children: [
      {
        value: "拉萨市",
        label: "拉萨市",
      },
      {
        value: "日喀则市",
        label: "日喀则市",
      },
      {
        value: "昌都市",
        label: "昌都市",
      },
      {
        value: "林芝市",
        label: "林芝市",
      },
      {
        value: "山南市",
        label: "山南市",
      },
      {
        value: "那曲市",
        label: "那曲市",
      },
      {
        value: "阿里地区",
        label: "阿里地区",
      },
    ],
  },
  {
    value: "陕西省",
    label: "陕西省",
    children: [
      {
        value: "西安市",
        label: "西安市",
      },
      {
        value: "铜川市",
        label: "铜川市",
      },
      {
        value: "宝鸡市",
        label: "宝鸡市",
      },
      {
        value: "咸阳市",
        label: "咸阳市",
      },
      {
        value: "渭南市",
        label: "渭南市",
      },
      {
        value: "延安市",
        label: "延安市",
      },
      {
        value: "汉中市",
        label: "汉中市",
      },
      {
        value: "榆林市",
        label: "榆林市",
      },
      {
        value: "安康市",
        label: "安康市",
      },
      {
        value: "商洛市",
        label: "商洛市",
      },
    ],
  },
  {
    value: "甘肃省",
    label: "甘肃省",
    children: [
      {
        value: "兰州市",
        label: "兰州市",
      },
      {
        value: "嘉峪关市",
        label: "嘉峪关市",
      },
      {
        value: "金昌市",
        label: "金昌市",
      },
      {
        value: "白银市",
        label: "白银市",
      },
      {
        value: "天水市",
        label: "天水市",
      },
      {
        value: "武威市",
        label: "武威市",
      },
      {
        value: "张掖市",
        label: "张掖市",
      },
      {
        value: "平凉市",
        label: "平凉市",
      },
      {
        value: "酒泉市",
        label: "酒泉市",
      },
      {
        value: "庆阳市",
        label: "庆阳市",
      },
      {
        value: "定西市",
        label: "定西市",
      },
      {
        value: "陇南市",
        label: "陇南市",
      },
      {
        value: "临夏回族自治州",
        label: "临夏回族自治州",
      },
      {
        value: "甘南藏族自治州",
        label: "甘南藏族自治州",
      },
    ],
  },
  {
    value: "青海省",
    label: "青海省",
    children: [
      {
        value: "西宁市",
        label: "西宁市",
      },
      {
        value: "海东市",
        label: "海东市",
      },
      {
        value: "海北藏族自治州",
        label: "海北藏族自治州",
      },
      {
        value: "黄南藏族自治州",
        label: "黄南藏族自治州",
      },
      {
        value: "海南藏族自治州",
        label: "海南藏族自治州",
      },
      {
        value: "果洛藏族自治州",
        label: "果洛藏族自治州",
      },
      {
        value: "玉树藏族自治州",
        label: "玉树藏族自治州",
      },
      {
        value: "海西蒙古族藏族自治州",
        label: "海西蒙古族藏族自治州",
      },
    ],
  },
  {
    value: "宁夏回族自治区",
    label: "宁夏回族自治区",
    children: [
      {
        value: "银川市",
        label: "银川市",
      },
      {
        value: "石嘴山市",
        label: "石嘴山市",
      },
      {
        value: "吴忠市",
        label: "吴忠市",
      },
      {
        value: "固原市",
        label: "固原市",
      },
      {
        value: "中卫市",
        label: "中卫市",
      },
    ],
  },
  {
    value: "新疆维吾尔自治区",
    label: "新疆维吾尔自治区",
    children: [
      {
        value: "乌鲁木齐市",
        label: "乌鲁木齐市",
      },
      {
        value: "克拉玛依市",
        label: "克拉玛依市",
      },
      {
        value: "吐鲁番市",
        label: "吐鲁番市",
      },
      {
        value: "哈密市",
        label: "哈密市",
      },
      {
        value: "昌吉回族自治州",
        label: "昌吉回族自治州",
      },
      {
        value: "博尔塔拉蒙古自治州",
        label: "博尔塔拉蒙古自治州",
      },
      {
        value: "巴音郭楞蒙古自治州",
        label: "巴音郭楞蒙古自治州",
      },
      {
        value: "阿克苏地区",
        label: "阿克苏地区",
      },
      {
        value: "克孜勒苏柯尔克孜自治州",
        label: "克孜勒苏柯尔克孜自治州",
      },
      {
        value: "喀什地区",
        label: "喀什地区",
      },
      {
        value: "和田地区",
        label: "和田地区",
      },
      {
        value: "伊犁哈萨克自治州",
        label: "伊犁哈萨克自治州",
      },
      {
        value: "塔城地区",
        label: "塔城地区",
      },
      {
        value: "阿勒泰地区",
        label: "阿勒泰地区",
      },
      {
        value: "石河子市",
        label: "石河子市",
      },
      {
        value: "阿拉尔市",
        label: "阿拉尔市",
      },
      {
        value: "图木舒克市",
        label: "图木舒克市",
      },
      {
        value: "五家渠市",
        label: "五家渠市",
      },
    ],
  },
  {
    value: "台湾省",
    label: "台湾省",
    children: [
      {
        value: "台北市",
        label: "台北市",
      },
      {
        value: "高雄市",
        label: "高雄市",
      },
      {
        value: "基隆市",
        label: "基隆市",
      },
      {
        value: "台中市",
        label: "台中市",
      },
      {
        value: "台南市",
        label: "台南市",
      },
      {
        value: "新竹市",
        label: "新竹市",
      },
      {
        value: "嘉义市",
        label: "嘉义市",
      },
      {
        value: "台北县",
        label: "台北县",
      },
      {
        value: "宜兰县",
        label: "宜兰县",
      },
      {
        value: "新竹县",
        label: "新竹县",
      },
      {
        value: "桃园县",
        label: "桃园县",
      },
      {
        value: "苗栗县",
        label: "苗栗县",
      },
      {
        value: "台中县",
        label: "台中县",
      },
      {
        value: "彰化县",
        label: "彰化县",
      },
      {
        value: "南投县",
        label: "南投县",
      },
      {
        value: "嘉义县",
        label: "嘉义县",
      },
      {
        value: "云林县",
        label: "云林县",
      },
      {
        value: "台南县",
        label: "台南县",
      },
      {
        value: "高雄县",
        label: "高雄县",
      },
      {
        value: "屏东县",
        label: "屏东县",
      },
      {
        value: "台东县",
        label: "台东县",
      },
      {
        value: "花莲县",
        label: "花莲县",
      },
      {
        value: "澎湖县",
        label: "澎湖县",
      },
    ],
  },
];

function getSchoolDetail(scope) {
  //   console.log(scope)
  // schoolDetailStore.schoolDetail=scope.row
  // localStorage.setItem('schoolDetail',JSON.stringify(scope.row))
  console.log(scope);
  router.push({
    path: `/schooldata/index/${tableData.schoolList[scope.$index].id}`,
  });
}
function changeScore() {
  markData.dialogTableVisible = true;
}
function getMajorDetail(scope) {
  router.push({
    path: `/majordata/index/${tableData.majorList[scope.$index].id}`,
  });
}

const tableData = reactive({
  columList: [],
});
function addTovolunteerList(scope) {
  console.log(scope);
  volunteerList.push(scope.row);
  localStorage.setItem("volunteerList", JSON.stringify(scope.row));
  volunteerListStore.volunteerList.push(scope.row);
}
function resetForm() {
  (form.state = ""),
    (form.majorName = ""),
    (form.order = ""), //位次
    (form.fraction = ""), //分数
    (form.argement = ""),
    (form.category = ""),
    (form.typee = ""),
    (form.schoolName = ""),
    (form.handleType = ""),
    (form.year = ""),
    (form.city = []),
    (form.pageNum = 1),
    (form.pageSize = 10);
}

onMounted(() => {
  searchVolunteer(form);
});
async function searchVolunteer(form) {
  let res = await getVolunteer(form);
  console.log(res);
  pagination.total = res.total;
  tableData.columList = res.rows;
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
async function getTypee(form) {
  let res = await getTypeeSelect(form);
  selectType.listTypee = res.rows;
  selectIsDisabled.typeeIsDisabled = false;
}
const handleSizeChange = (val) => {
  form.pageSize = val;
  searchVolunteer(form);
  console.log(`${val} items per page`);
};
const handleCurrentChange = (val) => {
  form.pageNum = val;
  searchVolunteer(form);
  console.log(`current page: ${val}`);
};
</script>

<style scoped lang="scss">
.index {
  margin-top: 20px;
}
.form-wrap {
  margin-top: -10px;

  .form-content {
    .el-form {
      text-align: center;
      .el-form-item {
        width: 250px;
        margin-bottom: 22px;

        .el-input__inner {
          //width: 130px;
        }
      }
    }
  }
}
.mark-wrap {
  .changebtn {
    margin-top: 10px;
    .score-wrap {
      .mark-content,
      .rank-content {
        > div {
          margin-bottom: 10px;
          display: inline-block;
        }
      }
    }
  }
  .mark {
    margin-top: 10px;
    div {
      display: flex;
      .el-input {
        display: inline-block;
        width: 300px;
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
