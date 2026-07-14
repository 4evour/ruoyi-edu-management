package com.ruoyi.system.service;

import java.util.List;
import com.ruoyi.system.domain.edu.EduMajor;

/**
 * 专业管理 服务层
 *
 * @author guandong
 */
public interface IEduMajorService
{
    public List<EduMajor> selectMajorList(EduMajor major);

    public EduMajor selectMajorById(Long majorId);

    public boolean checkMajorCodeUnique(EduMajor major);

    public int insertMajor(EduMajor major);

    public int updateMajor(EduMajor major);

    public int deleteMajorByIds(Long[] majorIds);
}
