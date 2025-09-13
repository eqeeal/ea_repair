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

import com.cl.entity.WeihushangpinEntity;
import com.cl.entity.view.WeihushangpinView;

import com.cl.service.WeihushangpinService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;

/**
 * 维护商品
 * 后端接口
 */
@RestController
@RequestMapping("/weihushangpin")

public class WeihushangpinController {
    @Autowired
    private WeihushangpinService weihushangpinService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")

    public R page(@RequestParam Map<String, Object> params,WeihushangpinEntity weihushangpin,
		HttpServletRequest request){
        EntityWrapper<WeihushangpinEntity> ew = new EntityWrapper<WeihushangpinEntity>();

		PageUtils page = weihushangpinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, weihushangpin), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")

    public R list(@RequestParam Map<String, Object> params,WeihushangpinEntity weihushangpin, 
		HttpServletRequest request){
        EntityWrapper<WeihushangpinEntity> ew = new EntityWrapper<WeihushangpinEntity>();

		PageUtils page = weihushangpinService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, weihushangpin), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")

    public R list( WeihushangpinEntity weihushangpin){
       	EntityWrapper<WeihushangpinEntity> ew = new EntityWrapper<WeihushangpinEntity>();
      	ew.allEq(MPUtil.allEQMapPre( weihushangpin, "weihushangpin")); 
        return R.ok().put("data", weihushangpinService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")

    public R query(WeihushangpinEntity weihushangpin){
        EntityWrapper< WeihushangpinEntity> ew = new EntityWrapper< WeihushangpinEntity>();
 		ew.allEq(MPUtil.allEQMapPre( weihushangpin, "weihushangpin")); 
		WeihushangpinView weihushangpinView =  weihushangpinService.selectView(ew);
		return R.ok("查询维护商品成功").put("data", weihushangpinView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")

    public R info(@PathVariable("id") Long id){
        WeihushangpinEntity weihushangpin = weihushangpinService.selectById(id);
		weihushangpin = weihushangpinService.selectView(new EntityWrapper<WeihushangpinEntity>().eq("id", id));
        return R.ok().put("data", weihushangpin);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")

    public R detail(@PathVariable("id") Long id){
        WeihushangpinEntity weihushangpin = weihushangpinService.selectById(id);
		weihushangpin = weihushangpinService.selectView(new EntityWrapper<WeihushangpinEntity>().eq("id", id));
        return R.ok().put("data", weihushangpin);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")

    public R save(@RequestBody WeihushangpinEntity weihushangpin, HttpServletRequest request){
    	weihushangpin.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(weihushangpin);
        weihushangpinService.insert(weihushangpin);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")

    public R add(@RequestBody WeihushangpinEntity weihushangpin, HttpServletRequest request){
    	weihushangpin.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(weihushangpin);
        weihushangpinService.insert(weihushangpin);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional

    public R update(@RequestBody WeihushangpinEntity weihushangpin, HttpServletRequest request){
        //ValidatorUtils.validateEntity(weihushangpin);
        weihushangpinService.updateById(weihushangpin);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")

    public R delete(@RequestBody Long[] ids){
        weihushangpinService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
