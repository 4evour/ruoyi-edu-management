package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.edu.EduStudent;

/**
 * 学生管理 服务层
 *
 * @author guandong
 */
public interface IEduStudentService
{
    public List<EduStudent> selectStudentList(EduStudent student);

    public EduStudent selectStudentById(Long studentId);

    public boolean checkStudentCodeUnique(EduStudent student);

    public int insertStudent(EduStudent student);

    public int updateStudent(EduStudent student);

    public int deleteStudentByIds(Long[] studentIds);
}
