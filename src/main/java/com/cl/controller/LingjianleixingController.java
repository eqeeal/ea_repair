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

import com.cl.entity.LingjianleixingEntity;
import com.cl.entity.view.LingjianleixingView;

import com.cl.service.LingjianleixingService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;

/**
 * 零件类型
 * 后端接口
 */
@RestController
@RequestMapping("/lingjianleixing")
public class LingjianleixingController {
    @Autowired
    private LingjianleixingService lingjianleixingService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")
    public R page(@RequestParam Map<String, Object> params,LingjianleixingEntity lingjianleixing,
		HttpServletRequest request){
        EntityWrapper<LingjianleixingEntity> ew = new EntityWrapper<LingjianleixingEntity>();

		PageUtils page = lingjianleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lingjianleixing), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")
    public R list(@RequestParam Map<String, Object> params,LingjianleixingEntity lingjianleixing, 
		HttpServletRequest request){
        EntityWrapper<LingjianleixingEntity> ew = new EntityWrapper<LingjianleixingEntity>();

		PageUtils page = lingjianleixingService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, lingjianleixing), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")
    public R list( LingjianleixingEntity lingjianleixing){
       	EntityWrapper<LingjianleixingEntity> ew = new EntityWrapper<LingjianleixingEntity>();
      	ew.allEq(MPUtil.allEQMapPre( lingjianleixing, "lingjianleixing")); 
        return R.ok().put("data", lingjianleixingService.selectListView(ew));
    }

    @RequestMapping("/leixinglists")
    public R leixinglist( LingjianleixingEntity lingjianleixing){
        EntityWrapper<LingjianleixingEntity> ew = new EntityWrapper<LingjianleixingEntity>();
        ew.allEq(MPUtil.allEQMapPre( lingjianleixing, "lingjianleixing"));
        return R.ok().put("data", lingjianleixingService.selectList(ew));

    }

	 /**
     * 查询
     */
    @RequestMapping("/query")
    public R query(LingjianleixingEntity lingjianleixing){
        EntityWrapper< LingjianleixingEntity> ew = new EntityWrapper< LingjianleixingEntity>();
 		ew.allEq(MPUtil.allEQMapPre( lingjianleixing, "lingjianleixing")); 
		LingjianleixingView lingjianleixingView =  lingjianleixingService.selectView(ew);
		return R.ok("查询零件类型成功").put("data", lingjianleixingView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")
    public R info(@PathVariable("id") Long id){
        LingjianleixingEntity lingjianleixing = lingjianleixingService.selectById(id);
		lingjianleixing = lingjianleixingService.selectView(new EntityWrapper<LingjianleixingEntity>().eq("id", id));
        return R.ok().put("data", lingjianleixing);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")
    public R detail(@PathVariable("id") Long id){
        LingjianleixingEntity lingjianleixing = lingjianleixingService.selectById(id);
		lingjianleixing = lingjianleixingService.selectView(new EntityWrapper<LingjianleixingEntity>().eq("id", id));
        return R.ok().put("data", lingjianleixing);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")
    public R save(@RequestBody LingjianleixingEntity lingjianleixing, HttpServletRequest request){
    	lingjianleixing.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(lingjianleixing);
        lingjianleixingService.insert(lingjianleixing);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")
    public R add(@RequestBody LingjianleixingEntity lingjianleixing, HttpServletRequest request){
    	lingjianleixing.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(lingjianleixing);
        lingjianleixingService.insert(lingjianleixing);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional
    public R update(@RequestBody LingjianleixingEntity lingjianleixing, HttpServletRequest request){
        //ValidatorUtils.validateEntity(lingjianleixing);
        lingjianleixingService.updateById(lingjianleixing);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")
    public R delete(@RequestBody Long[] ids){
        lingjianleixingService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
