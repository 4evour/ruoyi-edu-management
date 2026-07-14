package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.domain.edu.EduClass;
import com.ruoyi.system.domain.edu.EduCollege;
import com.ruoyi.system.domain.edu.EduMajor;
import com.ruoyi.system.domain.edu.EduTeacher;
import com.ruoyi.system.mapper.EduBaseOptionMapper;
import com.ruoyi.system.service.IEduBaseOptionService;

/**
 * 教务基础选项 服务层处理
 *
 * @author guandong
 */
@Service
public class EduBaseOptionServiceImpl implements IEduBaseOptionService
{
    @Autowired
    private EduBaseOptionMapper optionMapper;

    @Override
    public List<EduCollege> selectCollegeOptions()
    {
        return optionMapper.selectCollegeOptions();
    }

    @Override
    public List<EduMajor> selectMajorOptions(Long collegeId)
    {
        return optionMapper.selectMajorOptions(collegeId);
    }

    @Override
    public List<EduClass> selectClassOptions(Long majorId)
    {
        return optionMapper.selectClassOptions(majorId);
    }

    @Override
    public List<EduTeacher> selectTeacherOptions(Long collegeId)
    {
        return optionMapper.selectTeacherOptions(collegeId);
    }
}
