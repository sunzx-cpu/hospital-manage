<template>
  <div class="app-container">
    <div>
      <el-carousel height="300px" arrow="always">
        <el-carousel-item>
          <el-image style="width: 100%; height: 300px" :src="require('@/assets/images/banner1.png')"></el-image>
        </el-carousel-item>
        <el-carousel-item>
          <el-image style="width: 100%; height: 300px" :src="require('@/assets/images/banner2.png')"></el-image>
        </el-carousel-item>
        <el-carousel-item>
          <el-image style="width: 100%; height: 300px" :src="require('@/assets/images/banner3.png')"></el-image>
        </el-carousel-item>
      </el-carousel>
    </div>
    <div style="margin-top: 20px;">
      <el-row>
        <el-card class="box-card">
          <div slot="header" class="clearfix">
            <span>公告信息</span>
          </div>
          <el-col :span="24" v-for="(item, index) in noticeList" :key="index">
            <div style="margin-bottom: 10px;">
              <el-link icon="el-icon-caret-right" @click="toNoticeDetial(item.noticeId)" target="_blank"
                style="font-size: 20px;">{{ item.noticeTitle }}</el-link>
            </div>
          </el-col>
        </el-card>
      </el-row>
    </div>
  </div>
</template>

<script>
import { listNotice, getNotice } from "@/api/system/notice";

export default {
  name: "Index",
  data() {
    return {
      queryParams: {
        pageNum: 1,
        pageSize: 10
      },
      noticeList: [],
      // 总条数
      total: 0,
    };
  },
  created() {
    this.getNoticeList()
  },
  methods: {
    getNoticeList() {
      listNotice(this.queryParams).then(response => {
        this.noticeList = response.rows;
        this.total = response.total;
      });
    },
    toNoticeDetial(noticeId) {
      console.log("/notice/noticeDetial/" + noticeId)
      this.$router.push("/notice/noticeDetial/" + noticeId);
    }
  },
};
</script>

<style></style>

