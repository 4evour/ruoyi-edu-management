package com.ruoyi.system.domain.edu;

import java.util.Date;
import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.annotation.Excel.ColumnType;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 教师信息对象 edu_teacher
 *
 * @author guandong
 */
public class EduTeacher extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 教师ID */
    @Excel(name = "教师ID", cellType = ColumnType.NUMERIC)
    private Long teacherId;

    /** 教师工号 */
    @Excel(name = "教师工号")
    private String teacherCode;

    /** 教师姓名 */
    @Excel(name = "教师姓名")
    private String teacherName;

    /** 性别（0男 1女 2未知） */
    @Excel(name = "性别", readConverterExp = "0=男,1=女,2=未知")
    private String sex;

    /** 所属学院ID */
    private Long collegeId;

    /** 所属学院名称 */
    @Excel(name = "所属学院")
    private String collegeName;

    /** 职称 */
    @Excel(name = "职称")
    private String title;

    /** 联系电话 */
    @Excel(name = "联系电话")
    private String phone;

    /** 电子邮箱 */
    @Excel(name = "电子邮箱")
    private String email;

    /** 入职日期 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "入职日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date hireDate;

    /** 是否班主任（Y是 N否） */
    @Excel(name = "是否班主任", readConverterExp = "Y=是,N=否")
    private String isHeadTeacher;

    /** 状态（0在职 1离职 2停用） */
    @Excel(name = "状态", readConverterExp = "0=在职,1=离职,2=停用")
    private String status;

    public Long getTeacherId()
    {
        return teacherId;
    }

    public void setTeacherId(Long teacherId)
    {
        this.teacherId = teacherId;
    }

    @NotBlank(message = "教师工号不能为空")
    @Size(min = 0, max = 30, message = "教师工号长度不能超过30个字符")
    public String getTeacherCode()
    {
        return teacherCode;
    }

    public void setTeacherCode(String teacherCode)
    {
        this.teacherCode = teacherCode;
    }

    @NotBlank(message = "教师姓名不能为空")
    @Size(min = 0, max = 50, message = "教师姓名长度不能超过50个字符")
    public String getTeacherName()
    {
        return teacherName;
    }

    public void setTeacherName(String teacherName)
    {
        this.teacherName = teacherName;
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

    public String getCollegeName()
    {
        return collegeName;
    }

    public void setCollegeName(String collegeName)
    {
        this.collegeName = collegeName;
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }

    public String getPhone()
    {
        return phone;
    }

    public void setPhone(String phone)
    {
        this.phone = phone;
    }

    @Email(message = "电子邮箱格式不正确")
    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public Date getHireDate()
    {
        return hireDate;
    }

    public void setHireDate(Date hireDate)
    {
        this.hireDate = hireDate;
    }

    public String getIsHeadTeacher()
    {
        return isHeadTeacher;
    }

    public void setIsHeadTeacher(String isHeadTeacher)
    {
        this.isHeadTeacher = isHeadTeacher;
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
            .append("teacherId", getTeacherId())
            .append("teacherCode", getTeacherCode())
            .append("teacherName", getTeacherName())
            .append("sex", getSex())
            .append("collegeId", getCollegeId())
            .append("collegeName", getCollegeName())
            .append("title", getTitle())
            .append("phone", getPhone())
            .append("email", getEmail())
            .append("hireDate", getHireDate())
            .append("isHeadTeacher", getIsHeadTeacher())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
