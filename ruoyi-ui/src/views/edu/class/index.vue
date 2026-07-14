<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="班级编号" prop="classCode">
        <el-input v-model="queryParams.classCode" placeholder="请输入班级编号" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="班级名称" prop="className">
        <el-input v-model="queryParams.className" placeholder="请输入班级名称" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item label="所属学院" prop="collegeId">
        <el-select v-model="queryParams.collegeId" placeholder="请选择学院" clearable filterable @change="handleQueryCollegeChange">
          <el-option v-for="college in collegeOptions" :key="college.collegeId" :label="college.collegeName" :value="college.collegeId" />
        </el-select>
      </el-form-item>
      <el-form-item label="所属专业" prop="majorId">
        <el-select v-model="queryParams.majorId" placeholder="请选择专业" clearable filterable>
          <el-option v-for="major in queryMajorOptions" :key="major.majorId" :label="major.majorName" :value="major.majorId" />
        </el-select>
      </el-form-item>
      <el-form-item label="年级" prop="grade">
        <el-input v-model="queryParams.grade" placeholder="请输入年级" clearable @keyup.enter.native="handleQuery" />
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button type="primary" plain icon="el-icon-plus" size="mini" @click="handleAdd" v-hasPermi="['edu:class:add']">新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="success" plain icon="el-icon-edit" size="mini" :disabled="single" @click="handleUpdate" v-hasPermi="['edu:class:edit']">修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="danger" plain icon="el-icon-delete" size="mini" :disabled="multiple" @click="handleDelete" v-hasPermi="['edu:class:remove']">删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button type="warning" plain icon="el-icon-download" size="mini" @click="handleExport" v-hasPermi="['edu:class:export']">导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="classList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="班级编号" align="center" prop="classCode" />
      <el-table-column label="班级名称" align="center" prop="className" min-width="140" />
      <el-table-column label="所属学院" align="center" prop="collegeName" min-width="160" />
      <el-table-column label="所属专业" align="center" prop="majorName" min-width="140" />
      <el-table-column label="年级" align="center" prop="grade" width="90" />
      <el-table-column label="班主任" align="center" prop="headTeacherName" />
      <el-table-column label="学生人数" align="center" prop="studentCount" width="90" />
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="140">
        <template slot-scope="scope">
          <el-button size="mini" type="text" icon="el-icon-edit" @click="handleUpdate(scope.row)" v-hasPermi="['edu:class:edit']">修改</el-button>
          <el-button size="mini" type="text" icon="el-icon-delete" @click="handleDelete(scope.row)" v-hasPermi="['edu:class:remove']">删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination v-show="total>0" :total="total" :page.sync="queryParams.pageNum" :limit.sync="queryParams.pageSize" @pagination="getList" />

    <el-dialog :title="title" :visible.sync="open" width="720px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="96px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="班级编号" prop="classCode">
              <el-input v-model="form.classCode" placeholder="请输入班级编号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="班级名称" prop="className">
              <el-input v-model="form.className" placeholder="请输入班级名称" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="所属学院" prop="collegeId">
              <el-select v-model="form.collegeId" placeholder="请选择学院" filterable @change="handleFormCollegeChange">
                <el-option v-for="college in collegeOptions" :key="college.collegeId" :label="college.collegeName" :value="college.collegeId" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="所属专业" prop="majorId">
              <el-select v-model="form.majorId" placeholder="请选择专业" filterable>
                <el-option v-for="major in formMajorOptions" :key="major.majorId" :label="major.majorName" :value="major.majorId" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="年级" prop="grade">
              <el-input v-model="form.grade" placeholder="请输入年级" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="班主任" prop="headTeacherId">
              <el-select v-model="form.headTeacherId" placeholder="请选择班主任" clearable filterable>
                <el-option
                  v-for="teacher in teacherOptions"
                  :key="teacher.teacherId"
                  :label="teacher.teacherName + '（' + teacher.teacherCode + '）'"
                  :value="teacher.teacherId"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="学生人数" prop="studentCount">
              <el-input-number v-model="form.studentCount" :min="0" :max="999" controls-position="right" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="班级状态" prop="status">
              <el-radio-group v-model="form.status">
                <el-radio v-for="dict in dict.type.sys_normal_disable" :key="dict.value" :label="dict.value">{{dict.label}}</el-radio>
              </el-radio-group>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" placeholder="请输入内容" />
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
import { listClass, getClass, delClass, addClass, updateClass } from "@/api/edu/class"
import { listCollegeOptions, listMajorOptions, listTeacherOptions } from "@/api/edu/options"

export default {
  name: "EduClass",
  dicts: ['sys_normal_disable'],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      classList: [],
      collegeOptions: [],
      queryMajorOptions: [],
      formMajorOptions: [],
      teacherOptions: [],
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        classCode: undefined,
        className: undefined,
        collegeId: undefined,
        majorId: undefined,
        grade: undefined,
        status: undefined
      },
      form: {},
      rules: {
        classCode: [
          { required: true, message: "班级编号不能为空", trigger: "blur" }
        ],
        className: [
          { required: true, message: "班级名称不能为空", trigger: "blur" }
        ],
        collegeId: [
          { required: true, message: "所属学院不能为空", trigger: "change" }
        ],
        majorId: [
          { required: true, message: "所属专业不能为空", trigger: "change" }
        ]
      }
    }
  },
  created() {
    this.getOptions()
    this.getList()
  },
  methods: {
    getOptions() {
      listCollegeOptions().then(response => {
        this.collegeOptions = response.data
      })
      listTeacherOptions().then(response => {
        this.teacherOptions = response.data
      })
    },
    getList() {
      this.loading = true
      listClass(this.queryParams).then(response => {
        this.classList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    handleQueryCollegeChange(collegeId) {
      this.queryParams.majorId = undefined
      this.queryMajorOptions = []
      if (collegeId) {
        listMajorOptions(collegeId).then(response => {
          this.queryMajorOptions = response.data
        })
      }
    },
    handleFormCollegeChange(collegeId) {
      this.form.majorId = undefined
      this.form.headTeacherId = undefined
      this.formMajorOptions = []
      this.teacherOptions = []
      if (collegeId) {
        listMajorOptions(collegeId).then(response => {
          this.formMajorOptions = response.data
        })
        listTeacherOptions(collegeId).then(response => {
          this.teacherOptions = response.data
        })
      }
    },
    loadFormCascade(row) {
      return listMajorOptions(row.collegeId).then(majorResponse => {
        this.formMajorOptions = majorResponse.data
        return listTeacherOptions(row.collegeId)
      }).then(teacherResponse => {
        this.teacherOptions = teacherResponse.data
      })
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        classId: undefined,
        classCode: undefined,
        className: undefined,
        collegeId: undefined,
        majorId: undefined,
        grade: undefined,
        headTeacherId: undefined,
        studentCount: 0,
        status: "0",
        remark: undefined
      }
      this.formMajorOptions = []
      this.teacherOptions = []
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm("queryForm")
      this.queryMajorOptions = []
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.classId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加班级"
    },
    handleUpdate(row) {
      this.reset()
      const classId = row.classId || this.ids
      getClass(classId).then(response => {
        this.form = response.data
        return this.loadFormCascade(response.data)
      }).then(() => {
        this.open = true
        this.title = "修改班级"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.classId !== undefined) {
            updateClass(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addClass(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const classIds = row.classId || this.ids
      this.$modal.confirm('是否确认删除班级编号为"' + classIds + '"的数据项？').then(function() {
        return delClass(classIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('edu/class/export', {
        ...this.queryParams
      }, `class_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
