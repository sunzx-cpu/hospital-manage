<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="患者ID" prop="patientId">
        <el-input v-model="queryParams.patientId" placeholder="请输入患者ID" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="医生ID" prop="doctorId">
        <el-input v-model="queryParams.doctorId" placeholder="请输入医生ID" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="registeredList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="挂号单号" align="center" prop="id" />
      <el-table-column label="医生姓名" align="center" prop="doctorName" />
      <el-table-column label="患者姓名" align="center" prop="patientName" />
      <el-table-column label="挂号费用" align="center" prop="registerPrice" />
      <el-table-column label="挂号时间" align="center" prop="registeredTime" width="180" />
      <el-table-column label="病因" align="center" prop="pathogen" />
      <el-table-column label="药物" align="center" prop="medicine" />
    </el-table>

    <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize"
      @pagination="getList" />

    <!-- 添加或修改挂号信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="患者ID" prop="patientId">
          <el-input v-model="form.patientId" placeholder="请输入患者ID" />
        </el-form-item>
        <el-form-item label="医生ID" prop="doctorId">
          <el-input v-model="form.doctorId" placeholder="请输入医生ID" />
        </el-form-item>
        <el-form-item label="挂号费用" prop="registerPrice">
          <el-input v-model="form.registerPrice" placeholder="请输入挂号费用" />
        </el-form-item>
        <el-form-item label="病因" prop="pathogen">
          <el-input v-model="form.pathogen" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="药物" prop="medicine">
          <el-input v-model="form.medicine" type="textarea" placeholder="请输入内容" />
        </el-form-item>
        <el-form-item label="逻辑删除[2-是，0-否]" prop="delFlag">
          <el-input v-model="form.delFlag" placeholder="请输入逻辑删除[2-是，0-否]" />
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
import { listRegistered, getRegistered, delRegistered, addRegistered, updateRegistered } from "@/api/registered/registered";

export default {
  name: "Registered",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 挂号信息表格数据
      registeredList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        patientId: null,
        doctorId: null,
        registerPrice: null,
        registeredTime: null,
        pathogen: null,
        medicine: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {
      },
      patientInfo: {}
    };
  },
  created() {
    this.patientInfo.patientId = this.$store.state.user.id;
    this.getList();
  },
  methods: {
    /** 查询挂号信息列表 */
    getList() {
      this.loading = true;
      this.queryParams.patientId = this.patientInfo.patientId;
      listRegistered(this.queryParams).then(response => {
        this.registeredList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        patientId: null,
        doctorId: null,
        registerPrice: null,
        createTime: null,
        pathogen: null,
        medicine: null,
        delFlag: null
      };
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.id)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加挂号信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids
      getRegistered(id).then(response => {
        this.form = response.data;
        this.open = true;
        this.title = "修改挂号信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.id != null) {
            updateRegistered(this.form).then(response => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addRegistered(this.form).then(response => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal.confirm('是否确认删除挂号信息编号为"' + ids + '"的数据项？').then(function () {
        return delRegistered(ids);
      }).then(() => {
        this.getList();
        this.$modal.msgSuccess("删除成功");
      }).catch(() => { });
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download('registered/registered/export', {
        ...this.queryParams
      }, `registered_${new Date().getTime()}.xlsx`)
    }
  }
};
</script>
