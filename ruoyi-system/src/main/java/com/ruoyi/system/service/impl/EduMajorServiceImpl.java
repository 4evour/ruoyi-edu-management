package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.common.constant.UserConstants;
import com.ruoyi.common.exception.ServiceException;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.edu.EduMajor;
import com.ruoyi.system.mapper.EduMajorMapper;
import com.ruoyi.system.service.IEduMajorService;

/**
 * 专业管理 服务层处理
 *
 * @author guandong
 */
@Service
public class EduMajorServiceImpl implements IEduMajorService
{
    @Autowired
    private EduMajorMapper majorMapper;

    @Override
    public List<EduMajor> selectMajorList(EduMajor major)
    {
        return majorMapper.selectMajorList(major);
    }

    @Override
    public EduMajor selectMajorById(Long majorId)
    {
        return majorMapper.selectMajorById(majorId);
    }

    @Override
    public boolean checkMajorCodeUnique(EduMajor major)
    {
        Long majorId = StringUtils.isNull(major.getMajorId()) ? -1L : major.getMajorId();
        EduMajor info = majorMapper.checkMajorCodeUnique(major.getMajorCode());
        if (StringUtils.isNotNull(info) && info.getMajorId().longValue() != majorId.longValue())
        {
            return UserConstants.NOT_UNIQUE;
        }
        return UserConstants.UNIQUE;
    }

    @Override
    public int insertMajor(EduMajor major)
    {
        return majorMapper.insertMajor(major);
    }

    @Override
    public int updateMajor(EduMajor major)
    {
        return majorMapper.updateMajor(major);
    }

    @Override
    public int deleteMajorByIds(Long[] majorIds)
    {
        for (Long majorId : majorIds)
        {
            if (majorMapper.countClassByMajorId(majorId) > 0 || majorMapper.countStudentByMajorId(majorId) > 0)
            {
                throw new ServiceException("专业已关联班级或学生，不允许直接删除");
            }
        }
        return majorMapper.deleteMajorByIds(majorIds);
    }
}
