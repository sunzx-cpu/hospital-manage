<template>
  <div>
    <el-row>
      <el-col :span="24">
        <el-card class="box-card">
          <p style="margin-top: 0px">排班日期：</p>
          <el-row>
            <el-button
              v-for="(item, index) in xdata"
              :key="index"
              style="margin-left: 2px"
              @click="clickSchedule(item)"
              >{{ item }}</el-button
            >
          </el-row>
          <el-row class="inner-row" v-show="showDept">
            <el-col :span="24">
              <el-card class="box-card">
                <el-row>
                  <div v-for="(item, index) in deptOptions" :key="index">
                    <el-divider></el-divider>
                    <h4>{{ item.label }}</h4>
                    <el-row>
                      <el-button
                        class="dept-row"
                        type="text"
                        v-for="(child, index) in item.children"
                        :key="index"
                        @click="clickDept(child)"
                        >{{ child.label }}</el-button
                      >
                    </el-row>
                  </div>
                </el-row>
              </el-card>
            </el-col>
          </el-row>
          <el-row class="inner-row" v-show="showDeptItem">
            <el-col :span="24">
              <el-card class="box-card">
                <el-row>
                  <el-breadcrumb separator-class="el-icon-arrow-right">
                    <el-breadcrumb-item>选择科室</el-breadcrumb-item>
                    <el-breadcrumb-item>{{ deptName }}</el-breadcrumb-item>
                  </el-breadcrumb>
                  <el-form
                    :model="queryParams"
                    ref="queryForm"
                    size="small"
                    :inline="true"
                    v-show="showSearch"
                    label-width="68px"
                    class="inner-row"
                  >
                    <el-form-item label="" prop="userName">
                      <el-input
                        v-model="queryParams.nickName"
                        placeholder="请输入姓名"
                        clearable
                        style="width: 240px"
                        @keyup.enter.native="handleQuery"
                      />
                    </el-form-item>
                    <el-form-item>
                      <el-button
                        type="primary"
                        icon="el-icon-search"
                        size="mini"
                        @click="handleQuery"
                        >搜索</el-button
                      >
                      <el-button
                        icon="el-icon-refresh"
                        size="mini"
                        @click="resetQuery"
                        >重置</el-button
                      >
                    </el-form-item>
                  </el-form>
                  <el-table v-loading="loading" border :data="doctorList">
                    <el-table-column
                      label="科室"
                      align="center"
                      prop="dept.deptName"
                    />
                    <el-table-column
                      label="账号"
                      align="center"
                      prop="userName"
                    />
                    <el-table-column
                      label="姓名"
                      align="center"
                      prop="nickName"
                    />
                    <el-table-column label="性别" align="center" prop="sex">
                      <template slot-scope="scope">
                        <el-tag
                          :type="scope.row.sex === 1 ? 'primary' : 'success'"
                          disable-transitions
                          >{{ scope.row.sex === 1 ? "女" : "男" }}</el-tag
                        >
                      </template>
                    </el-table-column>
                    <el-table-column
                      label="职位"
                      align="center"
                      prop="post.postName"
                    />
                    <el-table-column
                      label="操作"
                      align="center"
                      class-name="small-padding fixed-width"
                    >
                      <template slot-scope="scope">
                        <el-button
                          size="small"
                          type="success"
                          @click="addSchedule(scope.row)"
                          >排班</el-button
                        >
                        <el-button
                          size="small"
                          type="success"
                          @click="addNumberSource(scope.row)"
                          >排号</el-button
                        >
                      </template>
                    </el-table-column>
                  </el-table>
                </el-row>
              </el-card>
            </el-col>
          </el-row>
        </el-card>
      </el-col>
    </el-row>
    <!-- 挂号对话框 -->
    <el-dialog title="排号" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" label-width="80px">
        <el-form-item label="起始时间" prop="number">
          <el-time-select
            placeholder="起始时间"
            v-model="form.startTime"
            :picker-options="{
              start: '08:30',
              step: '00:30',
              end: '17:30',
            }"
          >
          </el-time-select>
        </el-form-item>
        <el-form-item label="结束时间" prop="number">
          <el-time-select
            placeholder="结束时间"
            v-model="form.endTime"
            :picker-options="{
              start: '09:00',
              step: '00:30',
              end: '18:30',
              minTime: form.startTime,
            }"
          >
          </el-time-select>
        </el-form-item>
        <el-form-item label="余号" prop="number">
          <el-input v-model="form.number" placeholder="请输入余号" />
        </el-form-item>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { listUser } from "@/api/system/user";
import { treeselect } from "@/api/system/dept";
import { addSchedule } from "@/api/schedule/schedule";
import { addNumberSource, listNumberSource } from "@/api/doctor/numberSource";
export default {
  data() {
    return {
      // 遮罩层
      loading: true,
      xdata: [],
      // 科室树选项
      deptOptions: undefined,
      showDept: false,
      showDeptItem: false,
      deptName: "",
      // 医生表格数据
      doctorList: null,
      // 总条数
      total: 0,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        nickName: undefined,
        deptId: undefined,
        roleId: 2,
      },
      // 显示搜索条件
      showSearch: true,
      // 表单
      form: {
        doctorId: "",
        deptName: "",
        scheduleTime: "",
        doctorId: "",
        startTime: "",
        endTime: "",
      },
      // 是否显示弹出层
      open: false,
    };
  },
  created() {
    this.getSchedule();
    this.getTreeselect();
  },
  methods: {
    // 获取当前时间，day为number，getDay(-1):昨天的日期;getDay(0):今天的日期;getDay(1):明天的日期;【以此类推】
    getDay(day) {
      var today = new Date();
      var targetday_milliseconds = today.getTime() + 1000 * 60 * 60 * 24 * day;
      today.setTime(targetday_milliseconds); //注意，这行是关键代码
      var tYear = today.getFullYear();
      var tMonth = today.getMonth();
      var tDate = today.getDate();
      tMonth = this.doHandleMonth(tMonth + 1);
      tDate = this.doHandleMonth(tDate);
      return tMonth + "-" + tDate;
    },
    doHandleMonth(month) {
      var m = month;
      if (month.toString().length == 1) {
        m = "0" + month;
      }
      return m;
    },
    //获取往后25天日期方法
    getSchedule() {
      var xdata = [];
      for (var i = 0; i < 26; i++) {
        xdata[i] = this.getDay(i);
      }
      this.xdata = xdata;
    },
    /** 查询科室下拉树结构 */
    getTreeselect() {
      treeselect().then((response) => {
        this.deptOptions = response.data;
      });
    },
    clickSchedule(scheduleTime) {
      this.showDept = true;
      this.showDeptItem = false;
      this.form.scheduleTime = scheduleTime;
    },
    clickDept(child) {
      this.showDept = false;
      this.showDeptItem = true;
      this.deptName = child.label;
      this.queryParams.deptId = child.id;
      this.getList();
    },
    /** 查询医生列表 */
    getList() {
      this.loading = true;
      listUser(this.queryParams).then((response) => {
        this.doctorList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.handleQuery();
    },
    /** 排班 */
    addSchedule(row) {
      this.form.doctorId = row.userId;
      this.form.deptName = row.dept.deptName;
      addSchedule(this.form).then((response) => {
        this.$modal.msgSuccess(response.msg);
      });
    },
    /** 排号 */
    addNumberSource(row) {
      this.open = true;
      this.form.doctorId = row.userId;
    },
    // 表单重置
    reset() {
      this.form = {};
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    /** 提交按钮 */
    submitForm() {
      addNumberSource(this.form).then((response) => {
        this.$modal.msgSuccess(response.msg);
        this.open = false;
      });
    },
  },
};
</script>

<style scoped>
.inner-row {
  margin-top: 20px;
}
.dept-row {
  margin-left: 40px;
  padding-right: 60px;
}
</style>