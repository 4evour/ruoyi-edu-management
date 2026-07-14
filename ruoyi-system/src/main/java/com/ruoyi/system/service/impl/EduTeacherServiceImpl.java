package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.edu.EduTeacher;
import com.ruoyi.system.mapper.EduTeacherMapper;
import com.ruoyi.system.service.IEduTeacherService;

/**
 * 教师管理 服务层处理
 *
 * @author guandong
 */
@Service
public class EduTeacherServiceImpl implements IEduTeacherService
{
    @Autowired
    private EduTeacherMapper teacherMapper;

    @Override
    public List<EduTeacher> selectTeacherList(EduTeacher teacher)
    {
        return teacherMapper.selectTeacherList(teacher);
    }

    @Override
    public EduTeacher selectTeacherById(Long teacherId)
    {
        return teacherMapper.selectTeacherById(teacherId);
    }

    @Override
    public boolean checkTeacherCodeUnique(EduTeacher teacher)
    {
        Long teacherId = StringUtils.isNull(teacher.getTeacherId()) ? -1L : teacher.getTeacherId();
        EduTeacher info = teacherMapper.checkTeacherCodeUnique(teacher.getTeacherCode());
        if (StringUtils.isNotNull(info) && info.getTeacherId().longValue() != teacherId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertTeacher(EduTeacher teacher)
    {
        return teacherMapper.insertTeacher(teacher);
    }

    @Override
    public int updateTeacher(EduTeacher teacher)
    {
        return teacherMapper.updateTeacher(teacher);
    }

    @Override
    public int deleteTeacherByIds(Long[] teacherIds)
    {
        return teacherMapper.deleteTeacherByIds(teacherIds);
    }
}
