package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.edu.EduTeacher;

/**
 * 教师管理 数据层
 *
 * @author guandong
 */
public interface EduTeacherMapper
{
    /**
     * 查询教师列表
     *
     * @param teacher 教师信息
     * @return 教师集合
     */
    public List<EduTeacher> selectTeacherList(EduTeacher teacher);

    /**
     * 查询教师详细信息
     *
     * @param teacherId 教师ID
     * @return 教师信息
     */
    public EduTeacher selectTeacherById(Long teacherId);

    /**
     * 根据教师工号查询教师
     *
     * @param teacherCode 教师工号
     * @return 教师信息
     */
    public EduTeacher checkTeacherCodeUnique(String teacherCode);

    /**
     * 新增教师
     *
     * @param teacher 教师信息
     * @return 结果
     */
    public int insertTeacher(EduTeacher teacher);

    /**
     * 修改教师
     *
     * @param teacher 教师信息
     * @return 结果
     */
    public int updateTeacher(EduTeacher teacher);

    /**
     * 批量删除教师
     *
     * @param teacherIds 教师ID数组
     * @return 结果
     */
    public int deleteTeacherByIds(Long[] teacherIds);
}
