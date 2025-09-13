package com.cl.controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.Date;
import java.util.List;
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

import com.cl.entity.YuyueshifuEntity;
import com.cl.entity.view.YuyueshifuView;

import com.cl.service.YuyueshifuService;
import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;

/**
 * 预约师傅
 * 后端接口
 */
@RestController
@RequestMapping("/yuyueshifu")

public class YuyueshifuController {
    @Autowired
    private YuyueshifuService yuyueshifuService;



    


    /**
     * 后端列表
     */
    @RequestMapping("/page")

    public R page(@RequestParam Map<String, Object> params,YuyueshifuEntity yuyueshifu,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
        System.out.println(tableName);
		if(tableName.equals("weixiuyuan")) {
			yuyueshifu.setWeixiuyuangonghao((String)request.getSession().getAttribute("username"));
            System.out.println(yuyueshifu.toString());
            System.out.println((String)request.getSession().getAttribute("username"));
		}
		if(tableName.equals("yonghu")) {
			yuyueshifu.setYonghuzhanghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<YuyueshifuEntity> ew = new EntityWrapper<YuyueshifuEntity>();

		PageUtils page = yuyueshifuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuyueshifu), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")

    public R list(@RequestParam Map<String, Object> params,YuyueshifuEntity yuyueshifu, 
		HttpServletRequest request){
        EntityWrapper<YuyueshifuEntity> ew = new EntityWrapper<YuyueshifuEntity>();

		PageUtils page = yuyueshifuService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yuyueshifu), params), params));

        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")

    public R list( YuyueshifuEntity yuyueshifu){
       	EntityWrapper<YuyueshifuEntity> ew = new EntityWrapper<YuyueshifuEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yuyueshifu, "yuyueshifu")); 
        return R.ok().put("data", yuyueshifuService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")

    public R query(YuyueshifuEntity yuyueshifu){
        EntityWrapper< YuyueshifuEntity> ew = new EntityWrapper< YuyueshifuEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yuyueshifu, "yuyueshifu")); 
		YuyueshifuView yuyueshifuView =  yuyueshifuService.selectView(ew);
		return R.ok("查询预约师傅成功").put("data", yuyueshifuView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")

    public R info(@PathVariable("id") Long id){
        YuyueshifuEntity yuyueshifu = yuyueshifuService.selectById(id);
		yuyueshifu = yuyueshifuService.selectView(new EntityWrapper<YuyueshifuEntity>().eq("id", id));
        return R.ok().put("data", yuyueshifu);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")

    public R detail(@PathVariable("id") Long id){
        YuyueshifuEntity yuyueshifu = yuyueshifuService.selectById(id);
		yuyueshifu = yuyueshifuService.selectView(new EntityWrapper<YuyueshifuEntity>().eq("id", id));
        return R.ok().put("data", yuyueshifu);
    }
    
    


    /**
     * 后端保存
     */
    @RequestMapping("/save")

    public R save(@RequestBody YuyueshifuEntity yuyueshifu, HttpServletRequest request){
    	yuyueshifu.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yuyueshifu);
        yuyueshifuService.insert(yuyueshifu);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")

    public R add(@RequestBody YuyueshifuEntity yuyueshifu, HttpServletRequest request){
    	yuyueshifu.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yuyueshifu);
        yuyueshifuService.insert(yuyueshifu);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional

    public R update(@RequestBody YuyueshifuEntity yuyueshifu, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yuyueshifu);
        yuyueshifuService.updateById(yuyueshifu);//全部更新
        return R.ok();
    }

    /**
     * 审核
     */
    @RequestMapping("/shBatch")
    @Transactional

    public R update(@RequestBody Long[] ids, @RequestParam String sfsh, @RequestParam String shhf){
        List<YuyueshifuEntity> list = new ArrayList<YuyueshifuEntity>();
        for(Long id : ids) {
            YuyueshifuEntity yuyueshifu = yuyueshifuService.selectById(id);
            yuyueshifu.setSfsh(sfsh);
            yuyueshifu.setShhf(shhf);
            list.add(yuyueshifu);
        }
        yuyueshifuService.updateBatchById(list);
        return R.ok();
    }


    

    /**
     * 删除
     */
    @RequestMapping("/delete")

    public R delete(@RequestBody Long[] ids){
        yuyueshifuService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }
    
	








}
