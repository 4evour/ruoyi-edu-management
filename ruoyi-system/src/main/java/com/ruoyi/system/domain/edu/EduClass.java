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
 * 班级信息对象 edu_class
 *
 * @author guandong
 */
public class EduClass extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 班级ID */
    @Excel(name = "班级ID", cellType = ColumnType.NUMERIC)
    private Long classId;

    /** 班级编号 */
    @Excel(name = "班级编号")
    private String classCode;

    /** 班级名称 */
    @Excel(name = "班级名称")
    private String className;

    /** 所属学院ID */
    private Long collegeId;

    /** 所属专业ID */
    private Long majorId;

    /** 年级 */
    @Excel(name = "年级")
    private String grade;

    /** 班主任ID */
    private Long headTeacherId;

    /** 学生人数 */
    @Excel(name = "学生人数")
    private Integer studentCount;

    /** 所属学院名称 */
    @Excel(name = "所属学院")
    private String collegeName;

    /** 所属专业名称 */
    @Excel(name = "所属专业")
    private String majorName;

    /** 班主任姓名 */
    @Excel(name = "班主任")
    private String headTeacherName;

    /** 状态（0正常 1停用） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    public Long getClassId()
    {
        return classId;
    }

    public void setClassId(Long classId)
    {
        this.classId = classId;
    }

    @NotBlank(message = "班级编号不能为空")
    @Size(min = 0, max = 30, message = "班级编号长度不能超过30个字符")
    public String getClassCode()
    {
        return classCode;
    }

    public void setClassCode(String classCode)
    {
        this.classCode = classCode;
    }

    @NotBlank(message = "班级名称不能为空")
    @Size(min = 0, max = 100, message = "班级名称长度不能超过100个字符")
    public String getClassName()
    {
        return className;
    }

    public void setClassName(String className)
    {
        this.className = className;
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

    public String getGrade()
    {
        return grade;
    }

    public void setGrade(String grade)
    {
        this.grade = grade;
    }

    public Long getHeadTeacherId()
    {
        return headTeacherId;
    }

    public void setHeadTeacherId(Long headTeacherId)
    {
        this.headTeacherId = headTeacherId;
    }

    public Integer getStudentCount()
    {
        return studentCount;
    }

    public void setStudentCount(Integer studentCount)
    {
        this.studentCount = studentCount;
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

    public String getHeadTeacherName()
    {
        return headTeacherName;
    }

    public void setHeadTeacherName(String headTeacherName)
    {
        this.headTeacherName = headTeacherName;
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
            .append("classId", getClassId())
            .append("classCode", getClassCode())
            .append("className", getClassName())
            .append("collegeId", getCollegeId())
            .append("majorId", getMajorId())
            .append("grade", getGrade())
            .append("headTeacherId", getHeadTeacherId())
            .append("studentCount", getStudentCount())
            .append("collegeName", getCollegeName())
            .append("majorName", getMajorName())
            .append("headTeacherName", getHeadTeacherName())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
