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
 * 专业信息对象 edu_major
 *
 * @author guandong
 */
public class EduMajor extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 专业ID */
    @Excel(name = "专业ID", cellType = ColumnType.NUMERIC)
    private Long majorId;

    /** 专业编号 */
    @Excel(name = "专业编号")
    private String majorCode;

    /** 专业名称 */
    @Excel(name = "专业名称")
    private String majorName;

    /** 所属学院ID */
    private Long collegeId;

    /** 所属学院名称 */
    @Excel(name = "所属学院")
    private String collegeName;

    /** 负责人 */
    @Excel(name = "负责人")
    private String manager;

    /** 培养层次 */
    @Excel(name = "培养层次")
    private String educationLevel;

    /** 学制 */
    @Excel(name = "学制")
    private Integer lengthOfSchooling;

    /** 状态（0正常 1停用） */
    @Excel(name = "状态", readConverterExp = "0=正常,1=停用")
    private String status;

    public Long getMajorId()
    {
        return majorId;
    }

    public void setMajorId(Long majorId)
    {
        this.majorId = majorId;
    }

    @NotBlank(message = "专业编号不能为空")
    @Size(min = 0, max = 30, message = "专业编号长度不能超过30个字符")
    public String getMajorCode()
    {
        return majorCode;
    }

    public void setMajorCode(String majorCode)
    {
        this.majorCode = majorCode;
    }

    @NotBlank(message = "专业名称不能为空")
    @Size(min = 0, max = 100, message = "专业名称长度不能超过100个字符")
    public String getMajorName()
    {
        return majorName;
    }

    public void setMajorName(String majorName)
    {
        this.majorName = majorName;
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

    public String getManager()
    {
        return manager;
    }

    public void setManager(String manager)
    {
        this.manager = manager;
    }

    public String getEducationLevel()
    {
        return educationLevel;
    }

    public void setEducationLevel(String educationLevel)
    {
        this.educationLevel = educationLevel;
    }

    public Integer getLengthOfSchooling()
    {
        return lengthOfSchooling;
    }

    public void setLengthOfSchooling(Integer lengthOfSchooling)
    {
        this.lengthOfSchooling = lengthOfSchooling;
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
            .append("majorId", getMajorId())
            .append("majorCode", getMajorCode())
            .append("majorName", getMajorName())
            .append("collegeId", getCollegeId())
            .append("collegeName", getCollegeName())
            .append("manager", getManager())
            .append("educationLevel", getEducationLevel())
            .append("lengthOfSchooling", getLengthOfSchooling())
            .append("status", getStatus())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
