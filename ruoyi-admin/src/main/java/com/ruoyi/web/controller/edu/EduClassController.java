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
import com.ruoyi.system.domain.edu.EduClass;
import com.ruoyi.system.service.IEduClassService;

/**
 * 班级管理
 *
 * @author guandong
 */
@RestController
@RequestMapping("/edu/class")
public class EduClassController extends BaseController
{
    @Autowired
    private IEduClassService classService;

    @PreAuthorize("@ss.hasPermi('edu:class:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduClass eduClass)
    {
        startPage();
        List<EduClass> list = classService.selectClassList(eduClass);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('edu:class:export')")
    @Log(title = "班级管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduClass eduClass)
    {
        List<EduClass> list = classService.selectClassList(eduClass);
        ExcelUtil<EduClass> util = new ExcelUtil<EduClass>(EduClass.class);
        util.exportExcel(response, list, "班级数据");
    }

    @PreAuthorize("@ss.hasPermi('edu:class:query')")
    @GetMapping(value = "/{classId}")
    public AjaxResult getInfo(@PathVariable Long classId)
    {
        return success(classService.selectClassById(classId));
    }

    @PreAuthorize("@ss.hasPermi('edu:class:add')")
    @Log(title = "班级管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody EduClass eduClass)
    {
        if (!classService.checkClassCodeUnique(eduClass))
        {
            return error("新增班级'" + eduClass.getClassName() + "'失败，班级编号已存在");
        }
        eduClass.setCreateBy(getUsername());
        return toAjax(classService.insertClass(eduClass));
    }

    @PreAuthorize("@ss.hasPermi('edu:class:edit')")
    @Log(title = "班级管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody EduClass eduClass)
    {
        if (!classService.checkClassCodeUnique(eduClass))
        {
            return error("修改班级'" + eduClass.getClassName() + "'失败，班级编号已存在");
        }
        eduClass.setUpdateBy(getUsername());
        return toAjax(classService.updateClass(eduClass));
    }

    @PreAuthorize("@ss.hasPermi('edu:class:remove')")
    @Log(title = "班级管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{classIds}")
    public AjaxResult remove(@PathVariable Long[] classIds)
    {
        return toAjax(classService.deleteClassByIds(classIds));
    }
}
