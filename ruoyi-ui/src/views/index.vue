<template>
  <div class="app-container home">
    <el-row :gutter="16">
      <el-col :xs="24" :sm="12" :lg="6" v-for="item in modules" :key="item.title">
        <el-card class="module-card" shadow="hover">
          <div class="module-card__icon">
            <svg-icon :icon-class="item.icon" />
          </div>
          <div class="module-card__body">
            <div class="module-card__title">{{ item.title }}</div>
            <div class="module-card__desc">{{ item.desc }}</div>
          </div>
          <el-button type="text" @click="goTarget(item.path)">进入模块</el-button>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="16" class="home-section">
      <el-col :xs="24" :lg="16">
        <el-card shadow="never">
          <div slot="header" class="clearfix">
            <span>教务管理系统</span>
          </div>
          <el-descriptions :column="1" border>
            <el-descriptions-item label="项目定位">
              基于若依框架开发的基础教务管理系统，用于统一维护学院、专业、班级、教师和学生信息。
            </el-descriptions-item>
            <el-descriptions-item label="核心功能">
              支持基础数据的新增、修改、删除、条件查询、分页显示、状态管理和表单验证。
            </el-descriptions-item>
            <el-descriptions-item label="数据关系">
              围绕学院与专业、专业与班级、学院与教师、班级与学生、教师与班级建立关联。
            </el-descriptions-item>
          </el-descriptions>
        </el-card>
      </el-col>

      <el-col :xs="24" :lg="8">
        <el-card shadow="never">
          <div slot="header" class="clearfix">
            <span>基础模块</span>
          </div>
          <el-timeline>
            <el-timeline-item v-for="item in modules" :key="item.title" :timestamp="item.title">
              {{ item.desc }}
            </el-timeline-item>
          </el-timeline>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
export default {
  name: "Index",
  data() {
    return {
      modules: [
        { title: "学院管理", desc: "维护学院编号、名称、负责人和状态。", icon: "school", path: "/edu/college" },
        { title: "专业管理", desc: "维护专业信息并关联所属学院。", icon: "education", path: "/edu/major" },
        { title: "班级管理", desc: "维护班级、年级、班主任和人数。", icon: "tree-table", path: "/edu/class" },
        { title: "教师管理", desc: "维护教师工号、职称、学院和状态。", icon: "peoples", path: "/edu/teacher" },
        { title: "学生管理", desc: "维护学生学号、班级、专业和学籍状态。", icon: "user", path: "/edu/student" }
      ]
    }
  },
  methods: {
    goTarget(path) {
      this.$router.push(path)
    }
  }
}
</script>

<style scoped lang="scss">
.home {
  .module-card {
    position: relative;
    min-height: 156px;
    margin-bottom: 16px;
  }

  .module-card__icon {
    display: inline-flex;
    align-items: center;
    justify-content: center;
    width: 42px;
    height: 42px;
    margin-bottom: 12px;
    border-radius: 6px;
    color: #409eff;
    background: #ecf5ff;
    font-size: 22px;
  }

  .module-card__title {
    margin-bottom: 8px;
    color: #303133;
    font-size: 16px;
    font-weight: 600;
  }

  .module-card__desc {
    min-height: 40px;
    color: #606266;
    font-size: 13px;
    line-height: 20px;
  }

  .home-section {
    margin-top: 4px;
  }
}
</style>
