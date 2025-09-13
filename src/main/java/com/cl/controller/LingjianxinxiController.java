package com.cl.controller;

import java.util.Arrays;
import java.util.Map;
import java.util.Date;
import javax.servlet.http.HttpServletRequest;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.cl.annotation.IgnoreAuth;

import com.cl.entity.LingjianxinxiEntity;
import com.cl.entity.view.LingjianxinxiView;

import com.cl.service.LingjianxinxiService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;

/**
 * 零件信息
 * 后端接口
 */
@RestController
@RequestMapping("/lingjianxinxi")

public class LingjianxinxiController {
    @Autowired
    private LingjianxinxiService lingjianxinxiService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")

    public R page(@RequestParam Map<String, Object> params,LingjianxinxiEntity lingjianxinxi,
		HttpServletRequest request){
        EntityWrapper<LingjianxinxiEntity> ew = new EntityWrapper<LingjianxinxiEntity>();

		PageUtils page = lingjianxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lingjianxinxi), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")

    public R list(@RequestParam Map<String, Object> params,LingjianxinxiEntity lingjianxinxi, 
		HttpServletRequest request){
        EntityWrapper<LingjianxinxiEntity> ew = new EntityWrapper<LingjianxinxiEntity>();

		PageUtils page = lingjianxinxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lingjianxinxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")

    public R list( LingjianxinxiEntity lingjianxinxi){
       	EntityWrapper<LingjianxinxiEntity> ew = new EntityWrapper<LingjianxinxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( lingjianxinxi, "lingjianxinxi")); 
        return R.ok().put("data", lingjianxinxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")

    public R query(LingjianxinxiEntity lingjianxinxi){
        EntityWrapper< LingjianxinxiEntity> ew = new EntityWrapper< LingjianxinxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( lingjianxinxi, "lingjianxinxi")); 
		LingjianxinxiView lingjianxinxiView =  lingjianxinxiService.selectView(ew);
		return R.ok("查询零件信息成功").put("data", lingjianxinxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")

    public R info(@PathVariable("id") Long id){
        LingjianxinxiEntity lingjianxinxi = lingjianxinxiService.selectById(id);
		lingjianxinxi = lingjianxinxiService.selectView(new EntityWrapper<LingjianxinxiEntity>().eq("id", id));
        return R.ok().put("data", lingjianxinxi);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")

    public R detail(@PathVariable("id") Long id){
        LingjianxinxiEntity lingjianxinxi = lingjianxinxiService.selectById(id);
		lingjianxinxi = lingjianxinxiService.selectView(new EntityWrapper<LingjianxinxiEntity>().eq("id", id));
        return R.ok().put("data", lingjianxinxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")

    public R save(@RequestBody LingjianxinxiEntity lingjianxinxi, HttpServletRequest request){
    	lingjianxinxi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(lingjianxinxi);
        lingjianxinxiService.insert(lingjianxinxi);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")

    public R add(@RequestBody LingjianxinxiEntity lingjianxinxi, HttpServletRequest request){
    	lingjianxinxi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(lingjianxinxi);
        lingjianxinxiService.insert(lingjianxinxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional

    public R update(@RequestBody LingjianxinxiEntity lingjianxinxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(lingjianxinxi);
        lingjianxinxiService.updateById(lingjianxinxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")

    public R delete(@RequestBody Long[] ids){
        lingjianxinxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
