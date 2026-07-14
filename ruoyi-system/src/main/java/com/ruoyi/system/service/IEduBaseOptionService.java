package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.edu.EduClass;
import com.ruoyi.system.domain.edu.EduCollege;
import com.ruoyi.system.domain.edu.EduMajor;
import com.ruoyi.system.domain.edu.EduTeacher;

/**
 * 教务基础选项 服务层
 *
 * @author guandong
 */
public interface IEduBaseOptionService
{
    public List<EduCollege> selectCollegeOptions();

    public List<EduMajor> selectMajorOptions(Long collegeId);

    public List<EduClass> selectClassOptions(Long majorId);

    public List<EduTeacher> selectTeacherOptions(Long collegeId);
}
