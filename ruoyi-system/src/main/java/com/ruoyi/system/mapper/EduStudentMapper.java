package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.edu.EduStudent;

/**
 * 学生管理 数据层
 *
 * @author guandong
 */
public interface EduStudentMapper
{
    /**
     * 查询学生列表
     *
     * @param student 学生信息
     * @return 学生集合
     */
    public List<EduStudent> selectStudentList(EduStudent student);

    /**
     * 查询学生详细信息
     *
     * @param studentId 学生ID
     * @return 学生信息
     */
    public EduStudent selectStudentById(Long studentId);

    /**
     * 根据学号查询学生
     *
     * @param studentCode 学号
     * @return 学生信息
     */
    public EduStudent checkStudentCodeUnique(String studentCode);

    /**
     * 新增学生
     *
     * @param student 学生信息
     * @return 结果
     */
    public int insertStudent(EduStudent student);

    /**
     * 修改学生
     *
     * @param student 学生信息
     * @return 结果
     */
    public int updateStudent(EduStudent student);

    /**
     * 批量删除学生
     *
     * @param studentIds 学生ID数组
     * @return 结果
     */
    public int deleteStudentByIds(Long[] studentIds);
}
