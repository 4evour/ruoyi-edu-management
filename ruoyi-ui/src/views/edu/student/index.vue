<template>
  <div class="app-container">
    <el-form :model="queryParams" ref="queryForm" size="small" :inline="true" v-show="showSearch" label-width="68px">
      <el-form-item label="学号" prop="studentCode">
        <el-input
          v-model="queryParams.studentCode"
          placeholder="请输入学号"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="学生姓名" prop="studentName">
        <el-input
          v-model="queryParams.studentName"
          placeholder="请输入学生姓名"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="所属学院" prop="collegeId">
        <el-select v-model="queryParams.collegeId" placeholder="请选择学院" clearable filterable @change="handleQueryCollegeChange">
          <el-option
            v-for="college in collegeOptions"
            :key="college.collegeId"
            :label="college.collegeName"
            :value="college.collegeId"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="所属专业" prop="majorId">
        <el-select v-model="queryParams.majorId" placeholder="请选择专业" clearable filterable @change="handleQueryMajorChange">
          <el-option
            v-for="major in queryMajorOptions"
            :key="major.majorId"
            :label="major.majorName"
            :value="major.majorId"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="所属班级" prop="classId">
        <el-select v-model="queryParams.classId" placeholder="请选择班级" clearable filterable>
          <el-option
            v-for="classItem in queryClassOptions"
            :key="classItem.classId"
            :label="classItem.className"
            :value="classItem.classId"
          />
        </el-select>
      </el-form-item>
      <el-form-item label="学籍状态" prop="schoolStatus">
        <el-select v-model="queryParams.schoolStatus" placeholder="请选择学籍状态" clearable>
          <el-option label="在籍" value="在籍" />
          <el-option label="休学" value="休学" />
          <el-option label="退学" value="退学" />
          <el-option label="毕业" value="毕业" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button type="primary" icon="el-icon-search" size="mini" @click="handleQuery">搜索</el-button>
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery">重置</el-button>
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['edu:student:add']"
        >新增</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['edu:student:edit']"
        >修改</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['edu:student:remove']"
        >删除</el-button>
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['edu:student:export']"
        >导出</el-button>
      </el-col>
      <right-toolbar :showSearch.sync="showSearch" @queryTable="getList"></right-toolbar>
    </el-row>

    <el-table v-loading="loading" :data="studentList" @selection-change="handleSelectionChange">
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="学号" align="center" prop="studentCode" width="120" />
      <el-table-column label="学生姓名" align="center" prop="studentName" />
      <el-table-column label="性别" align="center" prop="sex">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_user_sex" :value="scope.row.sex"/>
        </template>
      </el-table-column>
      <el-table-column label="所属学院" align="center" prop="collegeName" />
      <el-table-column label="所属专业" align="center" prop="majorName" />
      <el-table-column label="所属班级" align="center" prop="className" />
      <el-table-column label="入学年份" align="center" prop="enrollmentYear" />
      <el-table-column label="学籍状态" align="center" prop="schoolStatus" />
      <el-table-column label="学生状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.sys_normal_disable" :value="scope.row.status"/>
        </template>
      </el-table-column>
      <el-table-column label="操作" align="center" class-name="small-padding fixed-width" width="140">
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['edu:student:edit']"
          >修改</el-button>
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['edu:student:remove']"
          >删除</el-button>
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total>0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <el-dialog :title="title" :visible.sync="open" width="720px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="96px">
        <el-row>
          <el-col :span="12">
            <el-form-item label="学号" prop="studentCode">
              <el-input v-model="form.studentCode" placeholder="请输入学号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="学生姓名" prop="studentName">
              <el-input v-model="form.studentName" placeholder="请输入学生姓名" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="性别" prop="sex">
              <el-select v-model="form.sex" placeholder="请选择性别">
                <el-option
                  v-for="dict in dict.type.sys_user_sex"
                  :key="dict.value"
                  :label="dict.label"
                  :value="dict.value"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="入学年份" prop="enrollmentYear">
              <el-input v-model="form.enrollmentYear" placeholder="请输入入学年份" />
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="8">
            <el-form-item label="所属学院" prop="collegeId">
              <el-select v-model="form.collegeId" placeholder="请选择学院" filterable @change="handleFormCollegeChange">
                <el-option
                  v-for="college in collegeOptions"
                  :key="college.collegeId"
                  :label="college.collegeName"
                  :value="college.collegeId"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="所属专业" prop="majorId">
              <el-select v-model="form.majorId" placeholder="请选择专业" filterable @change="handleFormMajorChange">
                <el-option
                  v-for="major in formMajorOptions"
                  :key="major.majorId"
                  :label="major.majorName"
                  :value="major.majorId"
                />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="8">
            <el-form-item label="所属班级" prop="classId">
              <el-select v-model="form.classId" placeholder="请选择班级" filterable>
                <el-option
                  v-for="classItem in formClassOptions"
                  :key="classItem.classId"
                  :label="classItem.className"
                  :value="classItem.classId"
                />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-row>
          <el-col :span="12">
            <el-form-item label="联系电话" prop="phone">
              <el-input v-model="form.phone" placeholder="请输入联系电话" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="学籍状态" prop="schoolStatus">
              <el-select v-model="form.schoolStatus" placeholder="请选择学籍状态">
                <el-option label="在籍" value="在籍" />
                <el-option label="休学" value="休学" />
                <el-option label="退学" value="退学" />
                <el-option label="毕业" value="毕业" />
              </el-select>
            </el-form-item>
          </el-col>
        </el-row>
        <el-form-item label="家庭地址" prop="address">
          <el-input v-model="form.address" placeholder="请输入家庭地址" />
        </el-form-item>
        <el-form-item label="学生状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio
              v-for="dict in dict.type.sys_normal_disable"
              :key="dict.value"
              :label="dict.value"
            >{{dict.label}}</el-radio>
          </el-radio-group>
        </el-form-item>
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
import { listStudent, getStudent, delStudent, addStudent, updateStudent } from "@/api/edu/student"
import { listCollegeOptions, listMajorOptions, listClassOptions } from "@/api/edu/options"

export default {
  name: "EduStudent",
  dicts: ['sys_normal_disable', 'sys_user_sex'],
  data() {
    return {
      loading: true,
      ids: [],
      single: true,
      multiple: true,
      showSearch: true,
      total: 0,
      studentList: [],
      collegeOptions: [],
      queryMajorOptions: [],
      queryClassOptions: [],
      formMajorOptions: [],
      formClassOptions: [],
      title: "",
      open: false,
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        studentCode: undefined,
        studentName: undefined,
        collegeId: undefined,
        majorId: undefined,
        classId: undefined,
        schoolStatus: undefined,
        status: undefined
      },
      form: {},
      rules: {
        studentCode: [
          { required: true, message: "学号不能为空", trigger: "blur" }
        ],
        studentName: [
          { required: true, message: "学生姓名不能为空", trigger: "blur" }
        ],
        collegeId: [
          { required: true, message: "所属学院不能为空", trigger: "change" }
        ],
        majorId: [
          { required: true, message: "所属专业不能为空", trigger: "change" }
        ],
        classId: [
          { required: true, message: "所属班级不能为空", trigger: "change" }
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
    },
    getList() {
      this.loading = true
      listStudent(this.queryParams).then(response => {
        this.studentList = response.rows
        this.total = response.total
        this.loading = false
      })
    },
    handleQueryCollegeChange(collegeId) {
      this.queryParams.majorId = undefined
      this.queryParams.classId = undefined
      this.queryClassOptions = []
      this.queryMajorOptions = []
      if (collegeId) {
        listMajorOptions(collegeId).then(response => {
          this.queryMajorOptions = response.data
        })
      }
    },
    handleQueryMajorChange(majorId) {
      this.queryParams.classId = undefined
      this.queryClassOptions = []
      if (majorId) {
        listClassOptions(majorId).then(response => {
          this.queryClassOptions = response.data
        })
      }
    },
    handleFormCollegeChange(collegeId) {
      this.form.majorId = undefined
      this.form.classId = undefined
      this.formClassOptions = []
      this.formMajorOptions = []
      if (collegeId) {
        listMajorOptions(collegeId).then(response => {
          this.formMajorOptions = response.data
        })
      }
    },
    handleFormMajorChange(majorId) {
      this.form.classId = undefined
      this.formClassOptions = []
      if (majorId) {
        listClassOptions(majorId).then(response => {
          this.formClassOptions = response.data
        })
      }
    },
    loadFormCascade(row) {
      return listMajorOptions(row.collegeId).then(majorResponse => {
        this.formMajorOptions = majorResponse.data
        return listClassOptions(row.majorId)
      }).then(classResponse => {
        this.formClassOptions = classResponse.data
      })
    },
    cancel() {
      this.open = false
      this.reset()
    },
    reset() {
      this.form = {
        studentId: undefined,
        studentCode: undefined,
        studentName: undefined,
        sex: "2",
        collegeId: undefined,
        majorId: undefined,
        classId: undefined,
        enrollmentYear: undefined,
        phone: undefined,
        address: undefined,
        schoolStatus: "在籍",
        status: "0",
        remark: undefined
      }
      this.formMajorOptions = []
      this.formClassOptions = []
      this.resetForm("form")
    },
    handleQuery() {
      this.queryParams.pageNum = 1
      this.getList()
    },
    resetQuery() {
      this.resetForm("queryForm")
      this.queryMajorOptions = []
      this.queryClassOptions = []
      this.handleQuery()
    },
    handleSelectionChange(selection) {
      this.ids = selection.map(item => item.studentId)
      this.single = selection.length !== 1
      this.multiple = !selection.length
    },
    handleAdd() {
      this.reset()
      this.open = true
      this.title = "添加学生"
    },
    handleUpdate(row) {
      this.reset()
      const studentId = row.studentId || this.ids
      getStudent(studentId).then(response => {
        this.form = response.data
        return this.loadFormCascade(response.data)
      }).then(() => {
        this.open = true
        this.title = "修改学生"
      })
    },
    submitForm() {
      this.$refs["form"].validate(valid => {
        if (valid) {
          if (this.form.studentId !== undefined) {
            updateStudent(this.form).then(() => {
              this.$modal.msgSuccess("修改成功")
              this.open = false
              this.getList()
            })
          } else {
            addStudent(this.form).then(() => {
              this.$modal.msgSuccess("新增成功")
              this.open = false
              this.getList()
            })
          }
        }
      })
    },
    handleDelete(row) {
      const studentIds = row.studentId || this.ids
      this.$modal.confirm('是否确认删除学生编号为"' + studentIds + '"的数据项？').then(function() {
        return delStudent(studentIds)
      }).then(() => {
        this.getList()
        this.$modal.msgSuccess("删除成功")
      }).catch(() => {})
    },
    handleExport() {
      this.download('edu/student/export', {
        ...this.queryParams
      }, `student_${new Date().getTime()}.xlsx`)
    }
  }
}
</script>
