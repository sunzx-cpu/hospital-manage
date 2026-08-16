<template>
  <div>
    <div class="app-container" v-show="roleName === 'admin' || roleName === 'doctor'">
      <div v-show="showRegistered">
        <el-table v-loading="loading" border :data="registeredList">
          <el-table-column label="挂号单号" align="center" prop="id" />
          <el-table-column label="医生姓名" align="center" prop="doctorName" />
          <el-table-column label="患者姓名" align="center" prop="patientName" />
          <el-table-column label="挂号时间" align="center" prop="registeredTime" width="180" />
          <el-table-column label="病因" align="center" prop="pathogen" />
          <el-table-column label="药物" align="center" prop="medicine" />
          <!-- <el-table-column label="检查项目" align="center" prop="checkItem" /> -->
          <el-table-column label="需交费用/元" align="center" prop="totalAmount" />
          <el-table-column label="缴费状态" align="center" prop="payStatus">
            <template slot-scope="scope">
              <el-tag :type="scope.row.payStatus === '0' ? 'danger' : 'success'">{{ scope.row.payStatus === "0" ? "未缴费" :
                "已缴费" }}</el-tag>
            </template>
          </el-table-column>
          <el-table-column label="挂号状态" align="center" prop="registeredStatus">
            <template slot-scope="scope">
              <el-tag :type="
                scope.row.registeredStatus === '0' ? 'danger' : 'success'
              ">{{
  scope.row.registeredStatus === "0" ? "挂号中" : "已完成"
}}</el-tag>
            </template>
          </el-table-column>
        </el-table>

        <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize"
          @pagination="getList" />

        <!-- 提交对话框 -->
        <el-dialog title="诊断及医生建议" :visible.sync="open" width="500px" append-to-body>
          <el-form ref="form" :rules="rules" :model="form">
            <el-form-item prop="diagnosis">
              <el-input v-model="form.diagnosis" type="textarea" :rows="5" placeholder="请填写诊断及医生建议" />
            </el-form-item>
          </el-form>
          <div slot="footer" class="dialog-footer">
            <el-button type="primary" @click="submitRegistered">确 定</el-button>
            <el-button @click="cancel">取 消</el-button>
          </div>
        </el-dialog>
      </div>
      <div v-show="showDealMedicine">
        <el-form :model="patientInfo" size="small" :inline="true">
          <el-row>
            <el-form-item label="挂号单号" prop="id">
              <el-input v-model="patientInfo.id" :disabled="true" />
            </el-form-item>
            <el-form-item label="患者账号" prop="patientId">
              <el-input v-model="patientInfo.patientId" :disabled="true" />
            </el-form-item>
            <el-form-item label="患者姓名" prop="patientName">
              <el-input v-model="patientInfo.patientName" :disabled="true" />
            </el-form-item>
            <el-button type="primary" @click="submitForm">提交</el-button>
          </el-row>
          <el-row>
            <el-form-item label="患者性别" prop="patientSex">
              <el-input v-model="patientInfo.patientSex" :disabled="true" />
            </el-form-item>
            <el-form-item label="联系方式" prop="patientPhone">
              <el-input v-model="patientInfo.patientId" :disabled="true" />
            </el-form-item>
            <el-form-item label="医生姓名" prop="doctorName">
              <el-input v-model="patientInfo.patientName" :disabled="true" />
            </el-form-item>
          </el-row>
        </el-form>
        <el-row :gutter="8">
          <el-col :span="12">
            <el-table v-loading="loading" border :data="medicineList">
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="名称" align="center" prop="name" />
              <el-table-column label="剩余数量" align="center" prop="amount" />
              <el-table-column label="单位" align="center" prop="unit" />
              <el-table-column label="单价" align="center" prop="unitPrice" />
              <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
                <template slot-scope="scope">
                  <el-button size="small" type="primary" @click="dealMedicine(scope.row)">添加</el-button>
                </template>
              </el-table-column>
            </el-table>
            <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum"
              :limit.sync="queryParams.pageSize" @pagination="getList" />
          </el-col>
          <el-col :span="12">
            <el-table v-loading="loading" border :data="dealMedicineList">
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="名称" align="center" prop="name" />
              <el-table-column label="单价" align="center" prop="unitPrice" />
              <el-table-column label="数量" align="center" prop="amount" />
              <el-table-column label="小记" align="center" prop="notes" />

              <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
                <template slot-scope="scope">
                  <el-button size="small" type="danger" @click="deleteMedicine(scope.row)">移除</el-button>
                </template>
              </el-table-column>
            </el-table>
            <el-tag style="margin: 10px 0px 0px 48%">总计：{{ medicineTotalAmount }}</el-tag>
          </el-col>
        </el-row>
        <el-row style="margin-top: 40px" :gutter="8">
          <el-col :span="12">
            <el-table v-loading="loading" border :data="checkItemList">
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="项目" align="center" prop="name" />
              <el-table-column label="价格/元" align="center" prop="price" />
              <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
                <template slot-scope="scope">
                  <el-button size="small" type="primary" @click="dealCheckItem(scope.row)">添加</el-button>
                </template>
              </el-table-column>
            </el-table>
            <pagination v-show="total > 0" :total="total" :page.sync="queryParams.pageNum"
              :limit.sync="queryParams.pageSize" @pagination="getList" />
          </el-col>
          <el-col :span="12">
            <el-table v-loading="loading" border :data="dealCheckItemList">
              <el-table-column label="编号" align="center" prop="id" />
              <el-table-column label="项目" align="center" prop="name" />
              <el-table-column label="价格/元" align="center" prop="price" />
              <el-table-column label="操作" align="center" class-name="small-padding fixed-width">
                <template slot-scope="scope">
                  <el-button size="small" type="danger" @click="deleteCheckItem(scope.row)">移除</el-button>
                </template>
              </el-table-column>
            </el-table>
            <el-tag style="margin: 10px 0px 0px 48%">总计：{{ checkItemTotalAmount }}</el-tag>
          </el-col>
        </el-row>
      </div>
    </div>
    <div class="app-container" v-show="roleName === 'patient'">
      <el-table v-loading="loading" border :data="registeredList">
        <el-table-column type="selection" width="55" align="center" />
        <el-table-column label="挂号单号" align="center" prop="id" />
        <el-table-column label="本人id" align="center" prop="patientId" />
        <el-table-column label="姓名" align="center" prop="patientName" />
        <el-table-column label="医生id" align="center" prop="doctorId" />
        <el-table-column label="医生姓名" align="center" prop="doctorName" />
        <el-table-column label="病因" align="center" prop="pathogen" />
        <el-table-column label="药物" align="center" prop="medicine" />
        <!-- <el-table-column label="检查项目" align="center" prop="checkItem" /> -->
        <el-table-column label="挂号时间" align="center" prop="registeredTime" width="180" />
        <el-table-column label="需交费用/元" align="center" prop="totalAmount" />
        <el-table-column label="缴费状态" align="center" prop="payStatus">
          <template slot-scope="scope">
            <el-button size="small" type="danger" v-if="scope.row.payStatus === '0'"
              @click="pay(scope.row)">立即缴费</el-button>
            <el-tag type="success" v-if="scope.row.payStatus === '1'">已缴费</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="挂号状态" align="center" prop="registeredStatus">
          <template slot-scope="scope">
            <el-tag :type="scope.row.registeredStatus === '0' ? 'danger' : 'success'">{{
              scope.row.registeredStatus === "0" ? "挂号中" : "已完成"
            }}</el-tag>
          </template>
        </el-table-column>
      </el-table>
    </div>
  </div>
</template>

<script>
import {
  listRegistered,
  getRegistered,
  delRegistered,
  addRegistered,
  updateRegistered,
} from "@/api/registered/registered";
import {
  listMedicine,
  getMedicine,
  delMedicine,
  addMedicine,
  updateMedicine,
} from "@/api/medicine/medicine";
import {
  listMedicineDeal,
  getMedicineDeal,
  delMedicineDeal,
  addMedicineDeal,
  updateMedicineDeal,
} from "@/api/medicineDeal/medicineDeal";

export default {
  name: "Registered",
  data() {
    return {
      // 遮罩层
      loading: true,
      // 总条数
      total: 0,
      total1: 0,
      // 挂号信息表格数据
      registeredList: [],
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
        delFlag: null,
      },
      // 表单参数
      form: {},
      // 表单校验
      rules: {},
      showRegistered: true,
      showDealMedicine: false,
      patientInfo: {},
      // 原药物列表
      medicineList: [],
      // 抓药后的列表
      dealMedicineList: [],
      // 总计
      medicineTotalAmount: 0,
      // 原检查项目列表
      checkItemList: [],
      // 添加后的检查项目列表
      dealCheckItemList: [],
      // 总计
      checkItemTotalAmount: 0,
      // 计算后的药物
      calculateMedicine: "",
      // 计算后的检查项
      calculateCheckItem: "",
      // 角色名称
      roleName: "",
    };
  },
  created() {
    this.roleName = this.$store.state.user.roleName;
    this.patientInfo.patientId = this.$store.state.user.id;
    this.getList();
  },
  methods: {
    /** 查询挂号信息列表 */
    getList() {
      this.loading = true;
      if (this.$store.state.user.roleName === "patient") {
        this.queryParams.patientId = this.patientInfo.patientId;
        this.queryParams.delFlag = 1;
      }
      console.log(this.queryParams);
      listRegistered(this.queryParams).then((response) => {
        this.registeredList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    /** 查询药物信息列表 */
    getMedicineList() {
      let queryParams = {
        pageNum: 1,
        pageSize: 4,
      };
      listMedicine(queryParams).then((response) => {
        this.medicineList = response.rows;
        this.total = response.total;
      });
    },
    /** 查询药物处理信息列表 */
    getMedicineDealList() {
      let queryParams = {
        pageNum: 1,
        pageSize: 1000,
        registeredId: this.patientInfo.id,
      };
      listMedicineDeal(queryParams).then((response) => {
        this.dealMedicineList = response.rows;
        let amount = 0;
        for (let medicineDeal of this.dealMedicineList) {
          amount = amount + parseInt(medicineDeal.notes);
        }
        this.medicineTotalAmount = amount;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {};
      this.resetForm("form");
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    /** 提交按钮 */
    submitForm() {
      this.open = true;
      this.form.id = this.patientInfo.id;
    },
    submitRegistered() {
      this.$refs["form"].validate((valid) => {
        if (valid) {
          updateRegistered(this.form).then((response) => {
            this.$modal.msgSuccess("提交成功");
            this.open = false;
            this.$tab.refreshPage();
          });
        }
      });
    },
    handleRegistered(row) {
      this.showRegistered = false;
      this.showDealMedicine = true;
      this.patientInfo = row;
      this.getMedicineList();
      this.getMedicineDealList();
      this.getCheckItemList();
      this.getCheckItemDealList();
    },
    // 添加药物
    dealMedicine(row) {
      row.amount = row.amount - 1;
      updateMedicine(row).then(() => {
        let medicineDeal = {
          id: row.id,
          name: row.name,
          amount: 1,
          notes: row.unitPrice,
          unitPrice: row.unitPrice,
          registeredId: this.patientInfo.id,
        };
        addMedicineDeal(medicineDeal).then(() => {
          this.getMedicineDealList();
        });
      });
    },
    // 移除药物
    deleteMedicine(row) {
      row.amount = row.amount - 1;
      row.notes = row.amount * row.unitPrice;
      if (row.amount === 0) {
        delMedicineDeal(row.id).then((reponse) => {
          this.getMedicineDealList();
        });
      } else {
        updateMedicineDeal(row).then(() => {
          this.getMedicineDealList();
          getMedicine(row.id).then((reponse) => {
            reponse.data.amount = parseInt(reponse.data.amount) + 1;
            updateMedicine(reponse.data).then(() => {
              this.getMedicineList();
            });
          });
        });
      }
    },
    // 添加检查项
    dealCheckItem(row) {
      let checkItemDeal = {
        id: row.id,
        name: row.name,
        price: row.price,
        registeredId: this.patientInfo.id,
      };
      addCheckItemDeal(checkItemDeal).then(() => {
        this.getCheckItemDealList();
      });
    },
    // 移除检查项
    deleteCheckItem(row) {
      delCheckItemDeal(row.id).then((reponse) => {
        this.getCheckItemDealList();
      });
    },
    // 缴费
    pay(row) {
      let form = {
        id: row.id,
        registeredStatus: 1,
        payStatus: 1,
      };
      updateRegistered(form).then((response) => {
        this.$$modal.msgSucces("缴费成功");
        this.$tab.refreshPage();
      });
    },
  },
};
</script>
