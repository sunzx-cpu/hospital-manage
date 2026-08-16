<template>
    <div class="app-container" style="display: flex;justify-content: center;text-align: center;">
        <div v-html="notice.noticeContent"></div>
    </div>
</template>
  
<script>
import { getNotice } from "@/api/system/notice";

export default {
    name: "NoticeDetial",
    data() {
        return {
            notice: {}
        };
    },
    created() {
        const noticeId = this.$route.params && this.$route.params.noticeId;
        getNotice(noticeId).then(response => {
        this.notice = response.data;
      });
    },
    methods: {

    },
};
</script>