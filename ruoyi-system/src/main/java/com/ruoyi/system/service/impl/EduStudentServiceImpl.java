package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.edu.EduStudent;
import com.ruoyi.system.mapper.EduStudentMapper;
import com.ruoyi.system.service.IEduStudentService;

/**
 * 学生管理 服务层处理
 *
 * @author guandong
 */
@Service
public class EduStudentServiceImpl implements IEduStudentService
{
    @Autowired
    private EduStudentMapper studentMapper;

    @Override
    public List<EduStudent> selectStudentList(EduStudent student)
    {
        return studentMapper.selectStudentList(student);
    }

    @Override
    public EduStudent selectStudentById(Long studentId)
    {
        return studentMapper.selectStudentById(studentId);
    }

    @Override
    public boolean checkStudentCodeUnique(EduStudent student)
    {
        Long studentId = StringUtils.isNull(student.getStudentId()) ? -1L : student.getStudentId();
        EduStudent info = studentMapper.checkStudentCodeUnique(student.getStudentCode());
        if (StringUtils.isNotNull(info) && info.getStudentId().longValue() != studentId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertStudent(EduStudent student)
    {
        return studentMapper.insertStudent(student);
    }

    @Override
    public int updateStudent(EduStudent student)
    {
        return studentMapper.updateStudent(student);
    }

    @Override
    public int deleteStudentByIds(Long[] studentIds)
    {
        return studentMapper.deleteStudentByIds(studentIds);
    }
}
