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
import com.ruoyi.system.domain.edu.EduMajor;
import com.ruoyi.system.service.IEduMajorService;

/**
 * 专业管理
 *
 * @author guandong
 */
@RestController
@RequestMapping("/edu/major")
public class EduMajorController extends BaseController
{
    @Autowired
    private IEduMajorService majorService;

    @PreAuthorize("@ss.hasPermi('edu:major:list')")
    @GetMapping("/list")
    public TableDataInfo list(EduMajor major)
    {
        startPage();
        List<EduMajor> list = majorService.selectMajorList(major);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('edu:major:export')")
    @Log(title = "专业管理", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, EduMajor major)
    {
        List<EduMajor> list = majorService.selectMajorList(major);
        ExcelUtil<EduMajor> util = new ExcelUtil<EduMajor>(EduMajor.class);
        util.exportExcel(response, list, "专业数据");
    }

    @PreAuthorize("@ss.hasPermi('edu:major:query')")
    @GetMapping(value = "/{majorId}")
    public AjaxResult getInfo(@PathVariable Long majorId)
    {
        return success(majorService.selectMajorById(majorId));
    }

    @PreAuthorize("@ss.hasPermi('edu:major:add')")
    @Log(title = "专业管理", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@Validated @RequestBody EduMajor major)
    {
        if (!majorService.checkMajorCodeUnique(major))
        {
            return error("新增专业'" + major.getMajorName() + "'失败，专业编号已存在");
        }
        major.setCreateBy(getUsername());
        return toAjax(majorService.insertMajor(major));
    }

    @PreAuthorize("@ss.hasPermi('edu:major:edit')")
    @Log(title = "专业管理", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody EduMajor major)
    {
        if (!majorService.checkMajorCodeUnique(major))
        {
            return error("修改专业'" + major.getMajorName() + "'失败，专业编号已存在");
        }
        major.setUpdateBy(getUsername());
        return toAjax(majorService.updateMajor(major));
    }

    @PreAuthorize("@ss.hasPermi('edu:major:remove')")
    @Log(title = "专业管理", businessType = BusinessType.DELETE)
    @DeleteMapping("/{majorIds}")
    public AjaxResult remove(@PathVariable Long[] majorIds)
    {
        return toAjax(majorService.deleteMajorByIds(majorIds));
    }
}
