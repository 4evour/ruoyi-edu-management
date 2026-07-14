package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.edu.EduMajor;

/**
 * 专业管理 数据层
 *
 * @author guandong
 */
public interface EduMajorMapper
{
    public List<EduMajor> selectMajorList(EduMajor major);

    public EduMajor selectMajorById(Long majorId);

    public EduMajor checkMajorCodeUnique(String majorCode);

    public int insertMajor(EduMajor major);

    public int updateMajor(EduMajor major);

    public int deleteMajorByIds(Long[] majorIds);

    public int countClassByMajorId(Long majorId);

    public int countStudentByMajorId(Long majorId);
}
