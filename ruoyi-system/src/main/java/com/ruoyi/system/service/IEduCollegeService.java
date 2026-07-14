package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.edu.EduCollege;

/**
 * 学院管理 服务层
 *
 * @author guandong
 */
public interface IEduCollegeService
{
    public List<EduCollege> selectCollegeList(EduCollege college);

    public EduCollege selectCollegeById(Long collegeId);

    public boolean checkCollegeCodeUnique(EduCollege college);

    public boolean checkCollegeNameUnique(EduCollege college);

    public int insertCollege(EduCollege college);

    public int updateCollege(EduCollege college);

    public int deleteCollegeByIds(Long[] collegeIds);
}
