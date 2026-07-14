package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.edu.EduTeacher;

/**
 * 教师管理 服务层
 *
 * @author guandong
 */
public interface IEduTeacherService
{
    public List<EduTeacher> selectTeacherList(EduTeacher teacher);

    public EduTeacher selectTeacherById(Long teacherId);

    public boolean checkTeacherCodeUnique(EduTeacher teacher);

    public int insertTeacher(EduTeacher teacher);

    public int updateTeacher(EduTeacher teacher);

    public int deleteTeacherByIds(Long[] teacherIds);
}
