package com.ruoyi.web.controller.edu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.system.service.IEduBaseOptionService;

/**
 * 教务基础选项接口
 *
 * @author guandong
 */
@RestController
@RequestMapping("/edu/options")
public class EduOptionController extends BaseController
{
    @Autowired
    private IEduBaseOptionService optionService;

    /**
     * 查询学院选项
     */
    @GetMapping("/colleges")
    public AjaxResult colleges()
    {
        return success(optionService.selectCollegeOptions());
    }

    /**
     * 查询专业选项
     */
    @GetMapping("/majors")
    public AjaxResult majors(@RequestParam(value = "collegeId", required = false) Long collegeId)
    {
        return success(optionService.selectMajorOptions(collegeId));
    }

    /**
     * 查询班级选项
     */
    @GetMapping("/classes")
    public AjaxResult classes(@RequestParam(value = "majorId", required = false) Long majorId)
    {
        return success(optionService.selectClassOptions(majorId));
    }

    /**
     * 查询教师选项
     */
    @GetMapping("/teachers")
    public AjaxResult teachers(@RequestParam(value = "collegeId", required = false) Long collegeId)
    {
        return success(optionService.selectTeacherOptions(collegeId));
    }
}
