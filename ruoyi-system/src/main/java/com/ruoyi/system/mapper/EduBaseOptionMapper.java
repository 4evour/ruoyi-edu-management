package com.ruoyi.system.mapper;

import java.util.List;
import org.apache.ibatis.annotations.Param;
import com.ruoyi.system.domain.edu.EduClass;
import com.ruoyi.system.domain.edu.EduCollege;
import com.ruoyi.system.domain.edu.EduMajor;
import com.ruoyi.system.domain.edu.EduTeacher;

/**
 * 教务基础选项 数据层
 *
 * @author guandong
 */
public interface EduBaseOptionMapper
{
    /**
     * 查询启用学院选项
     *
     * @return 学院列表
     */
    public List<EduCollege> selectCollegeOptions();

    /**
     * 查询启用专业选项
     *
     * @param collegeId 学院ID
     * @return 专业列表
     */
    public List<EduMajor> selectMajorOptions(@Param("collegeId") Long collegeId);

    /**
     * 查询启用班级选项
     *
     * @param majorId 专业ID
     * @return 班级列表
     */
    public List<EduClass> selectClassOptions(@Param("majorId") Long majorId);

    /**
     * 查询在职教师选项
     *
     * @param collegeId 学院ID
     * @return 教师列表
     */
    public List<EduTeacher> selectTeacherOptions(@Param("collegeId") Long collegeId);
}
