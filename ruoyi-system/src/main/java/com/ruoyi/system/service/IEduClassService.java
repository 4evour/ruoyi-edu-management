package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.edu.EduClass;

/**
 * 班级管理 服务层
 *
 * @author guandong
 */
public interface IEduClassService
{
    public List<EduClass> selectClassList(EduClass eduClass);

    public EduClass selectClassById(Long classId);

    public boolean checkClassCodeUnique(EduClass eduClass);

    public int insertClass(EduClass eduClass);

    public int updateClass(EduClass eduClass);

    public int deleteClassByIds(Long[] classIds);
}
