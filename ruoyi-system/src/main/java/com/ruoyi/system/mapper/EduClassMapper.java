package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.edu.EduClass;

/**
 * 班级管理 数据层
 *
 * @author guandong
 */
public interface EduClassMapper
{
    public List<EduClass> selectClassList(EduClass eduClass);

    public EduClass selectClassById(Long classId);

    public EduClass checkClassCodeUnique(String classCode);

    public int insertClass(EduClass eduClass);

    public int updateClass(EduClass eduClass);

    public int deleteClassByIds(Long[] classIds);

    public int countStudentByClassId(Long classId);
}
