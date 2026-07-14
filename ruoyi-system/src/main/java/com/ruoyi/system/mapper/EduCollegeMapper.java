package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.edu.EduCollege;

/**
 * 学院管理 数据层
 *
 * @author guandong
 */
public interface EduCollegeMapper
{
    public List<EduCollege> selectCollegeList(EduCollege college);

    public EduCollege selectCollegeById(Long collegeId);

    public EduCollege checkCollegeCodeUnique(String collegeCode);

    public EduCollege checkCollegeNameUnique(String collegeName);

    public int insertCollege(EduCollege college);

    public int updateCollege(EduCollege college);

    public int deleteCollegeByIds(Long[] collegeIds);

    public int countMajorByCollegeId(Long collegeId);

    public int countClassByCollegeId(Long collegeId);

    public int countTeacherByCollegeId(Long collegeId);

    public int countStudentByCollegeId(Long collegeId);
}
