package com.ruoyi.system.domain.edu;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 学生信息对象 edu_student
 *
 * @author guandong
 */
public class EduStudent extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 学生ID */
    @Excel(name = "学生ID", cellType = ColumnType.NUMERIC)
    private Long studentId;

    /** 学号 */
    @Excel(name = "学号")
    private String studentCode;

    /** 学生姓名 */
    @Excel(name = "学生姓名")
    private String studentName;

    /** 性别（0男 1女 2未知） */
    @Excel(name = "性别", readConverterExp = "0=男,1=女,2=未知")
    private String sex;

    /** 所属学院ID */
    private Long collegeId;

    /** 所属专业ID */
    private Long majorId;

    /** 所属班级ID */
    private Long classId;

    /** 所属学院名称 */
    @Excel(name = "所属学院")
    private String collegeName;

    /** 所属专业名称 */
    @Excel(name = "所属专业")
    private String majorName;

    /** 所属班级名称 */
    @Excel(name = "所属班级")
    private String className;

    /** 入学年份 */
    @Excel(name = "入学年份")
    private String enrollmentYear;

    /** 联系电话 */
    @Excel(name = "联系电话")
    private String phone;

    /** 家庭地址 */
    @Excel(name = "家庭地址")
    private String address;

    /** 学籍状态 */
    @Excel(name = "学籍状态")
    private String schoolStatus;

    /** 学生状态（0正常 1停用） */
    @Excel(name = "学生状态", readConverterExp = "0=正常,1=停用")
    private String status;

    public Long getStudentId()
    {
        return studentId;
    }

    public void setStudentId(Long studentId)
    {
        this.studentId = studentId;
    }

    @NotBlank(message = "学号不能为空")
    @Size(min = 0, max = 30, message = "学号长度不能超过30个字符")
    public String getStudentCode()
    {
        return studentCode;
    }

    public void setStudentCode(String studentCode)
    {
        this.studentCode = studentCode;
    }

    @NotBlank(message = "学生姓名不能为空")
    @Size(min = 0, max = 50, message = "学生姓名长度不能超过50个字符")
    public String getStudentName()
    {
        return studentName;
    }

    public void setStudentName(String studentName)
    {
        this.studentName = studentName;
    }

    public String getSex()
    {
        return sex;
    }

    public void setSex(String sex)
    {
        this.sex = sex;
    }

    @NotNull(message = "所属学院不能为空")
    public Long getCollegeId()
    {
        return collegeId;
    }

    public void setCollegeId(Long collegeId)
    {
        this.collegeId = collegeId;
    }

    @NotNull(message = "所属专业不能为空")
    public Long getMajorId()
    {
        return majorId;
    }

    public void setMajorId(Long majorId)
    {
        this.majorId = majorId;
    }

    @NotNull(message = "所属班级不能为空")
    public Long getClassId()
    {
        return classId;
    }

    public void setClassId(Long classId)
    {
        this.classId = classId;
    }

    public String getCollegeName()
    {
        return collegeName;
    }

    public void setCollegeName(String collegeName)
    {
        this.collegeName = collegeName;
    }

    public String getMajorName()
    {
        return majorName;
    }

    public void setMajorName(String majorName)
    {
        this.majorName = majorName;
    }

    public String getClassName()
    {
        return className;
    }

    public void setClassName(String className)
    {
        this.className = className;
    }

    public String getEnrollmentYear()
    {
        return enrollmentYear;
    }

    public void setEnrollmentYear(String enrollmentYear)
    {
        this.enrollmentYear = enrollmentYear;
    }

    public String getPhone()
    {
        return phone;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    public String getAddress()
    {
        return address;
    }

    public void setAddress(String address)
    {
        this.address = address;
    }

    public String getSchoolStatus()
    {
        return schoolStatus;
    }

    public void setSchoolStatus(String schoolStatus)
    {
        this.schoolStatus = schoolStatus;
    }

    public String getStatus()
    {
        return status;
    }

    public void setStatus(String status)
    {
        this.status = status;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("studentId", getStudentId())
            .append("studentCode", getStudentCode())
            .append("studentName", getStudentName())
            .append("sex", getSex())
            .append("collegeId", getCollegeId())
            .append("majorId", getMajorId())
            .append("classId", getClassId())
            .append("collegeName", getCollegeName())
            .append("majorName", getMajorName())
            .append("className", getClassName())
            .append("enrollmentYear", getEnrollmentYear())
            .append("phone", getPhone())
            .append("address", getAddress())
            .append("schoolStatus", getSchoolStatus())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
