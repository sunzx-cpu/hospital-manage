<template>
  <div>
    <el-row>
      <el-col :span="24">
        <el-card class="box-card">
          <el-row class="inner-row">
            <el-col :span="24">
              <el-breadcrumb separator-class="el-icon-arrow-right">
                <el-breadcrumb-item
                  ><span style="font-weight: bold">
                    科室选择
                  </span></el-breadcrumb-item
                >
                <el-breadcrumb-item>日期选择</el-breadcrumb-item>
                <el-breadcrumb-item>挂号</el-breadcrumb-item>
              </el-breadcrumb>
            </el-col>
            <el-col :span="24" v-show="showDept">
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
            </el-col>
            <el-col :span="10" v-show="showDoctor"
              ><h4>{{ deptName }}医生列表</h4></el-col
            >
            <el-col :span="12" v-show="showDoctor"
              ><h4 style="margin-top: 0px">请选择您要挂号的日期：</h4>
              <el-row style="margin-bottom: 10px">
                <el-button
                  v-for="(item, index) in scheduleList"
                  :key="index"
                  style="margin-left: 2px"
                  @click="clickSchedule(item)"
                  >{{ item.scheduleTime }}</el-button
                >
              </el-row></el-col
            >
            <el-col :span="24" v-show="showDoctor">
              <el-card class="box-card">
                <el-row>
                  <el-table v-loading="loading" border :data="doctorList">
                    <el-table-column label="序号" type="index" width="50" />
                    <el-table-column
                      label="工号"
                      align="center"
                      prop="userId"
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
                      label="科室"
                      align="center"
                      prop="dept.deptName"
                    />
                    <el-table-column
                      label="简介"
                      width="500"
                      align="center"
                      prop="remark"
                    />
                    <el-table-column
                      label="挂号费用/元"
                      align="center"
                      prop="registrationFee"
                    />
                    <el-table-column
                      label="操作"
                      align="center"
                      class-name="small-padding fixed-width"
                      v-if="dealRegistered"
                    >
                      <template slot-scope="scope">
                        <el-button size="small" @click="registered(scope.row)"
                          >挂号</el-button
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
    <el-dialog title="挂号" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="100px">
        <el-form-item label="挂号时间段" prop="registeredTime">
          <el-select
            v-model="form.registeredTime"
            placeholder="请选择挂号时间段"
          >
            <el-option
              v-for="(item, index) in registeredTimeOptions"
              :key="index"
              :label="item.startTime + '-' + item.endTime + ' 余号 ' + item.number"
              :value="form.registeredTime + item.startTime + '-' + item.endTime"
            >
            </el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="挂号日期" prop="createTime">
          <el-input :disabled="true" v-model="form.createTime" />
        </el-form-item>
        <el-form-item label="医生工号" prop="doctorId">
          <el-input :disabled="true" v-model="form.doctorId" />
        </el-form-item>
        <el-form-item label="医生姓名" prop="doctorName">
          <el-input :disabled="true" v-model="form.doctorName" />
        </el-form-item>
        <el-form-item label="患者姓名" prop="patientName">
          <el-input :disabled="true" v-model="form.patientName" />
        </el-form-item>
        <el-form-item label="患者身份证" prop="patientIDCard">
          <el-input :disabled="true" v-model="form.patientIDCard" />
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
import { listSchedule } from "@/api/schedule/schedule";
import { getUser } from "@/api/system/user";
import { listNumberSource } from "@/api/doctor/numberSource";
import { addRegistered } from "@/api/registered/registered";
export default {
  data() {
    return {
      // 遮罩层
      loading: true,
      // 科室树选项
      deptOptions: undefined,
      // 是否显示科室列表
      showDept: true,
      showDoctor: false,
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
        doctorId: "",
      },
      // 显示搜索条件
      showSearch: true,
      form: {
        doctorId: "",
        deptName: "",
        scheduleTime: "",
        registeredTime: "",
        createTime: "",
        doctorName: "",
        patientName: "",
        patientIDCard: "",
        patientId: "",
        registerPrice: "",
      },
      // 排班列表
      scheduleList: [],
      // 是否显示挂号
      dealRegistered: false,
      // 显示挂号表单
      open: false,
      // 表单校验
      rules: {
        registeredTime: [
          { required: true, message: "挂号时段不能为空", trigger: "change" },
        ],
      },
      // 挂号时段列表
      registeredTimeOptions: [],
    };
  },
  created() {
    this.getTreeselect();
  },
  methods: {
    /** 查询科室下拉树结构 */
    getTreeselect() {
      treeselect().then((response) => {
        this.deptOptions = response.data;
      });
    },
    clickSchedule(scheduleTime) {
      this.dealRegistered = true;
    },
    clickDept(child) {
      this.showDept = false;
      this.showDoctor = true;
      this.deptName = child.label;
      this.queryParams.deptId = child.id;
      this.getList();
      this.listSchedule();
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
    /** 排班列表 */
    listSchedule() {
      listSchedule().then((response) => {
        this.scheduleList = response.rows;
      });
    },
    // 表单重置
    reset() {
      this.form = {};
      this.resetForm("form");
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate((valid) => {
        if (valid) {
          console.log(this.form)
          addRegistered(this.form).then((response) => {
            this.$modal.msgSuccess(response.msg);
            this.open = false;
            this.reset()
          });
        }
      });
    },
    /** 挂号 */
    registered(row) {
      this.open = true;
      var today = new Date();
      var tYear = today.getFullYear();
      var tMonth = today.getMonth();
      var tDate = today.getDate();
      tMonth = this.doHandleMonth(tMonth + 1);
      tDate = this.doHandleMonth(tDate);
      this.form.createTime = tYear + "-" + tMonth + "-" + tDate + " ";
      this.form.registeredTime = this.form.createTime
      this.form.doctorId = row.userId;
      this.form.doctorName = row.nickName;
      this.form.registerPrice = row.registrationFee
      // 获取当前登录用户信息
      this.getUser();
      // 获取该医生挂号时段
      this.listNumberSource();
    },
    doHandleMonth(month) {
      var m = month;
      if (month.toString().length == 1) {
        m = "0" + month;
      }
      return m;
    },
    getUser() {
      getUser(this.$store.state.user.id).then((response) => {
        this.form.patientName = response.data.nickName;
        this.form.patientIDCard = response.data.idCard;
        this.form.patientId = response.data.userId
      });
    },
    // 号源列表
    listNumberSource() {
      this.queryParams.doctorId = this.form.doctorId
      listNumberSource(this.queryParams).then((response) => {
        this.registeredTimeOptions = response.rows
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