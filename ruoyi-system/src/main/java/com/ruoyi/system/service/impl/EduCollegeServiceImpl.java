package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.edu.EduCollege;
import com.ruoyi.system.mapper.EduCollegeMapper;
import com.ruoyi.system.service.IEduCollegeService;

/**
 * 学院管理 服务层处理
 *
 * @author guandong
 */
@Service
public class EduCollegeServiceImpl implements IEduCollegeService
{
    @Autowired
    private EduCollegeMapper collegeMapper;

    @Override
    public List<EduCollege> selectCollegeList(EduCollege college)
    {
        return collegeMapper.selectCollegeList(college);
    }

    @Override
    public EduCollege selectCollegeById(Long collegeId)
    {
        return collegeMapper.selectCollegeById(collegeId);
    }

    @Override
    public boolean checkCollegeCodeUnique(EduCollege college)
    {
        Long collegeId = StringUtils.isNull(college.getCollegeId()) ? -1L : college.getCollegeId();
        EduCollege info = collegeMapper.checkCollegeCodeUnique(college.getCollegeCode());
        if (StringUtils.isNotNull(info) && info.getCollegeId().longValue() != collegeId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public boolean checkCollegeNameUnique(EduCollege college)
    {
        Long collegeId = StringUtils.isNull(college.getCollegeId()) ? -1L : college.getCollegeId();
        EduCollege info = collegeMapper.checkCollegeNameUnique(college.getCollegeName());
        if (StringUtils.isNotNull(info) && info.getCollegeId().longValue() != collegeId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertCollege(EduCollege college)
    {
        return collegeMapper.insertCollege(college);
    }

    @Override
    public int updateCollege(EduCollege college)
    {
        return collegeMapper.updateCollege(college);
    }

    @Override
    public int deleteCollegeByIds(Long[] collegeIds)
    {
        for (Long collegeId : collegeIds)
        {
            if (collegeMapper.countMajorByCollegeId(collegeId) > 0
                    || collegeMapper.countClassByCollegeId(collegeId) > 0
                    || collegeMapper.countTeacherByCollegeId(collegeId) > 0
                    || collegeMapper.countStudentByCollegeId(collegeId) > 0)
            {
                throw new ServiceException("学院已关联专业、班级、教师或学生，不允许直接删除");
            }
        }
        return collegeMapper.deleteCollegeByIds(collegeIds);
    }
}
