package com.ruoyi.web.controller.edu;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.edu.EduCollege;
import com.ruoyi.system.service.IEduCollegeService;

/**
 * 学院管理
 *
 * @author guandong
 */
@RestController
@RequestMapping("/edu/college")
public class EduCollegeController extends BaseController
{
    @Autowired
    private IEduCollegeService collegeService;

    @PreAuthorize("@ss.hasPermi('edu:college:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduCollege college)
    {
        startPage();
        List<EduCollege> list = collegeService.selectCollegeList(college);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('edu:college:export')")
    @Log(title = "学院管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduCollege college)
    {
        List<EduCollege> list = collegeService.selectCollegeList(college);
        ExcelUtil<EduCollege> util = new ExcelUtil<EduCollege>(EduCollege.class);
        util.exportExcel(response, list, "学院数据");
    }

    @PreAuthorize("@ss.hasPermi('edu:college:query')")
    @GetMapping(value = "/{collegeId}")
    public AjaxResult getInfo(@PathVariable Long collegeId)
    {
        return success(collegeService.selectCollegeById(collegeId));
    }

    @PreAuthorize("@ss.hasPermi('edu:college:add')")
    @Log(title = "学院管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody EduCollege college)
    {
        if (!collegeService.checkCollegeCodeUnique(college))
        {
            return error("新增学院'" + college.getCollegeName() + "'失败，学院编号已存在");
        }
        if (!collegeService.checkCollegeNameUnique(college))
        {
            return error("新增学院'" + college.getCollegeName() + "'失败，学院名称已存在");
        }
        college.setCreateBy(getUsername());
        return toAjax(collegeService.insertCollege(college));
    }

    @PreAuthorize("@ss.hasPermi('edu:college:edit')")
    @Log(title = "学院管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody EduCollege college)
    {
        if (!collegeService.checkCollegeCodeUnique(college))
        {
            return error("修改学院'" + college.getCollegeName() + "'失败，学院编号已存在");
        }
        if (!collegeService.checkCollegeNameUnique(college))
        {
            return error("修改学院'" + college.getCollegeName() + "'失败，学院名称已存在");
        }
        college.setUpdateBy(getUsername());
        return toAjax(collegeService.updateCollege(college));
    }

    @PreAuthorize("@ss.hasPermi('edu:college:remove')")
    @Log(title = "学院管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{collegeIds}")
    public AjaxResult remove(@PathVariable Long[] collegeIds)
    {
        return toAjax(collegeService.deleteCollegeByIds(collegeIds));
    }
}
