package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.edu.EduClass;
import com.ruoyi.system.mapper.EduClassMapper;
import com.ruoyi.system.service.IEduClassService;

/**
 * 班级管理 服务层处理
 *
 * @author guandong
 */
@Service
public class EduClassServiceImpl implements IEduClassService
{
    @Autowired
    private EduClassMapper classMapper;

    @Override
    public List<EduClass> selectClassList(EduClass eduClass)
    {
        return classMapper.selectClassList(eduClass);
    }

    @Override
    public EduClass selectClassById(Long classId)
    {
        return classMapper.selectClassById(classId);
    }

    @Override
    public boolean checkClassCodeUnique(EduClass eduClass)
    {
        Long classId = StringUtils.isNull(eduClass.getClassId()) ? -1L : eduClass.getClassId();
        EduClass info = classMapper.checkClassCodeUnique(eduClass.getClassCode());
        if (StringUtils.isNotNull(info) && info.getClassId().longValue() != classId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertClass(EduClass eduClass)
    {
        return classMapper.insertClass(eduClass);
    }

    @Override
    public int updateClass(EduClass eduClass)
    {
        return classMapper.updateClass(eduClass);
    }

    @Override
    public int deleteClassByIds(Long[] classIds)
    {
        for (Long classId : classIds)
        {
            if (classMapper.countStudentByClassId(classId) > 0)
            {
                throw new ServiceException("班级已关联学生，不允许直接删除");
            }
        }
        return classMapper.deleteClassByIds(classIds);
    }
}
