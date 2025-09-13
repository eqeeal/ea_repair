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

import com.cl.entity.WanchengdingdanEntity;
import com.cl.entity.view.WanchengdingdanView;

import com.cl.service.WanchengdingdanService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;

/**
 * 完成订单
 * 后端接口
 */
@RestController
@RequestMapping("/wanchengdingdan")

public class WanchengdingdanController {
    @Autowired
    private WanchengdingdanService wanchengdingdanService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")

    public R page(@RequestParam Map<String, Object> params,WanchengdingdanEntity wanchengdingdan,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("weixiuyuan")) {
			wanchengdingdan.setWeixiuyuangonghao((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yonghu")) {
			wanchengdingdan.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<WanchengdingdanEntity> ew = new EntityWrapper<WanchengdingdanEntity>();

		PageUtils page = wanchengdingdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wanchengdingdan), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")

    public R list(@RequestParam Map<String, Object> params,WanchengdingdanEntity wanchengdingdan, 
		HttpServletRequest request){
        EntityWrapper<WanchengdingdanEntity> ew = new EntityWrapper<WanchengdingdanEntity>();

		PageUtils page = wanchengdingdanService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, wanchengdingdan), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")

    public R list( WanchengdingdanEntity wanchengdingdan){
       	EntityWrapper<WanchengdingdanEntity> ew = new EntityWrapper<WanchengdingdanEntity>();
      	ew.allEq(MPUtil.allEQMapPre( wanchengdingdan, "wanchengdingdan")); 
        return R.ok().put("data", wanchengdingdanService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")

    public R query(WanchengdingdanEntity wanchengdingdan){
        EntityWrapper< WanchengdingdanEntity> ew = new EntityWrapper< WanchengdingdanEntity>();
 		ew.allEq(MPUtil.allEQMapPre( wanchengdingdan, "wanchengdingdan")); 
		WanchengdingdanView wanchengdingdanView =  wanchengdingdanService.selectView(ew);
		return R.ok("查询完成订单成功").put("data", wanchengdingdanView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")

    public R info(@PathVariable("id") Long id){
        WanchengdingdanEntity wanchengdingdan = wanchengdingdanService.selectById(id);
		wanchengdingdan = wanchengdingdanService.selectView(new EntityWrapper<WanchengdingdanEntity>().eq("id", id));
        return R.ok().put("data", wanchengdingdan);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")

    public R detail(@PathVariable("id") Long id){
        WanchengdingdanEntity wanchengdingdan = wanchengdingdanService.selectById(id);
		wanchengdingdan = wanchengdingdanService.selectView(new EntityWrapper<WanchengdingdanEntity>().eq("id", id));
        return R.ok().put("data", wanchengdingdan);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")

    public R save(@RequestBody WanchengdingdanEntity wanchengdingdan, HttpServletRequest request){
    	wanchengdingdan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(wanchengdingdan);
        wanchengdingdanService.insert(wanchengdingdan);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")

    public R add(@RequestBody WanchengdingdanEntity wanchengdingdan, HttpServletRequest request){
    	wanchengdingdan.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(wanchengdingdan);
        wanchengdingdanService.insert(wanchengdingdan);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional

    public R update(@RequestBody WanchengdingdanEntity wanchengdingdan, HttpServletRequest request){
        //ValidatorUtils.validateEntity(wanchengdingdan);
        wanchengdingdanService.updateById(wanchengdingdan);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")

    public R delete(@RequestBody Long[] ids){
        wanchengdingdanService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
