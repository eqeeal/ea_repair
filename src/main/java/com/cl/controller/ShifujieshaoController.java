package com.cl.controller;

import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.*;
import javax.servlet.http.HttpServletRequest;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.entity.PingjiaxinxiEntity;
import com.cl.entity.YingshoufenxiEntity;
import com.cl.utils.*;


import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.cl.annotation.IgnoreAuth;
import com.cl.service.YuyueshifuService;
import com.cl.entity.YuyueshifuEntity;

import com.cl.entity.ShifujieshaoEntity;
import com.cl.entity.view.ShifujieshaoView;

import com.cl.service.ShifujieshaoService;

/**
 * 师傅介绍
 * 后端接口
 */
@RestController
@RequestMapping("/shifujieshao")

public class ShifujieshaoController {
    @Autowired
    private ShifujieshaoService shifujieshaoService;



    @Autowired
    private YuyueshifuService yuyueshifuService;
    


    /**
     * 后端列表
     */
    @RequestMapping("/page")

    public R page(@RequestParam Map<String, Object> params,ShifujieshaoEntity shifujieshao,
		HttpServletRequest request){
		String tableName = request.getSession().getAttribute("tableName").toString();
		if(tableName.equals("weixiuyuan")) {
			shifujieshao.setWeixiuyuangonghao((String)request.getSession().getAttribute("username"));
		}
        EntityWrapper<ShifujieshaoEntity> ew = new EntityWrapper<ShifujieshaoEntity>();

		PageUtils page = shifujieshaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shifujieshao), params), params));
//        List<PingjiaxinxiEntity> pingjiaxinxiEntities= (List<PingjiaxinxiEntity>) page.getList();
//
//        SensitiveWord sensitiveWord=new SensitiveWord("min_word.txt");
//        sensitiveWord.InitializationWork();
//        for (PingjiaxinxiEntity pingjiaxinxiEntity : pingjiaxinxiEntities) {
//            System.out.println(pingjiaxinxiEntity.getPinglunxinxi());
//            pingjiaxinxiEntity.setPinglunxinxi(sensitiveWord.filterInfo(pingjiaxinxiEntity.getPinglunxinxi()));
//        }
//        page.setList(pingjiaxinxiEntities);
        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")

    public R list(@RequestParam Map<String, Object> params,ShifujieshaoEntity shifujieshao, 
		HttpServletRequest request){
        EntityWrapper<ShifujieshaoEntity> ew = new EntityWrapper<ShifujieshaoEntity>();
		PageUtils page = shifujieshaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shifujieshao), params), params));
        System.out.println(page);
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")

    public R list( ShifujieshaoEntity shifujieshao){
       	EntityWrapper<ShifujieshaoEntity> ew = new EntityWrapper<ShifujieshaoEntity>();
      	ew.allEq(MPUtil.allEQMapPre( shifujieshao, "shifujieshao")); 
        return R.ok().put("data", shifujieshaoService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")

    public R query(ShifujieshaoEntity shifujieshao){
        EntityWrapper< ShifujieshaoEntity> ew = new EntityWrapper< ShifujieshaoEntity>();
 		ew.allEq(MPUtil.allEQMapPre( shifujieshao, "shifujieshao")); 
		ShifujieshaoView shifujieshaoView =  shifujieshaoService.selectView(ew);
		return R.ok("查询师傅介绍成功").put("data", shifujieshaoView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")

    public R info(@PathVariable("id") Long id){
        ShifujieshaoEntity shifujieshao = shifujieshaoService.selectById(id);
		shifujieshao = shifujieshaoService.selectView(new EntityWrapper<ShifujieshaoEntity>().eq("id", id));
        System.out.println(shifujieshao.getWeixiujineng());
        System.out.println(shifujieshao.getJinengzhengshu());
        return R.ok().put("data", shifujieshao);
    }

    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")

    public R detail(@PathVariable("id") Long id){
        System.out.println("进来了吗"+id);
        ShifujieshaoEntity shifujieshao = shifujieshaoService.selectById(id);
		shifujieshao = shifujieshaoService.selectView(new EntityWrapper<ShifujieshaoEntity>().eq("id", id));

        ShifujieshaoView shifujieshaoView = new ShifujieshaoView();
        BeanUtils.copyProperties(shifujieshao,shifujieshaoView);

        Wrapper<YuyueshifuEntity> ew = new EntityWrapper<YuyueshifuEntity>().eq("weixiuyuangonghao",shifujieshao.getWeixiuyuangonghao());
        Wrapper<YuyueshifuEntity> ew1=new EntityWrapper<YuyueshifuEntity>().eq("weixiuyuangonghao",shifujieshao.getWeixiuyuangonghao());
        ew1.like("status","已完成");
        ew.like("status","已完成");
        Long totalCount=yuyueshifuService.monthCount(ew1);
        shifujieshaoView.setTotalCount(totalCount);
        LocalDate start = LocalDate.now().withDayOfMonth(1);
        LocalDate endTime = LocalDate.now().with(TemporalAdjusters.lastDayOfMonth());
        ew.between("shangmenweixiushijian", start, endTime);
        Long monthCount = yuyueshifuService.monthCount(ew);

        shifujieshaoView.setMonthCount(monthCount);
        return R.ok().put("data", shifujieshaoView);
    }




    /**
     * 后端保存
     */
    @RequestMapping("/save")

    public R save(@RequestBody ShifujieshaoEntity shifujieshao, HttpServletRequest request){
    	shifujieshao.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(shifujieshao);
        shifujieshaoService.insert(shifujieshao);
        return R.ok();
    }
    
    /**
     * 前端保存
     */
    @RequestMapping("/add")

    public R add(@RequestBody ShifujieshaoEntity shifujieshao, HttpServletRequest request){
    	shifujieshao.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(shifujieshao);
        shifujieshaoService.insert(shifujieshao);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional

    public R update(@RequestBody ShifujieshaoEntity shifujieshao, HttpServletRequest request){
        //ValidatorUtils.validateEntity(shifujieshao);
        shifujieshaoService.updateById(shifujieshao);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")

    public R delete(@RequestBody Long[] ids){
        shifujieshaoService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }


    @RequestMapping("/getShifujieshaoList")

    public R totalShifu(){
        EntityWrapper<ShifujieshaoEntity> ew = new EntityWrapper<ShifujieshaoEntity>();
        ew.eq("zhuangtai","可预约");
        List<ShifujieshaoView> list = shifujieshaoService.selectListView(ew);
        double totalshifu=0.0;
        totalshifu=list.size();
        return R.ok().put("data", totalshifu);
    }



//	/**
//     * 前端智能排序
//     */
//	@IgnoreAuth
//    @RequestMapping("/autoSort")
//    public R autoSort(@RequestParam Map<String, Object> params,ShifujieshaoEntity shifujieshao, HttpServletRequest request,String pre){
//        EntityWrapper<ShifujieshaoEntity> ew = new EntityWrapper<ShifujieshaoEntity>();
//        Map<String, Object> newMap = new HashMap<String, Object>();
//        Map<String, Object> param = new HashMap<String, Object>();
//		Iterator<Map.Entry<String, Object>> it = param.entrySet().iterator();
//		while (it.hasNext()) {
//			Map.Entry<String, Object> entry = it.next();
//			String key = entry.getKey();
//			String newKey = entry.getKey();
//			if (pre.endsWith(".")) {
//				newMap.put(pre + newKey, entry.getValue());
//			} else if (StringUtils.isEmpty(pre)) {
//				newMap.put(newKey, entry.getValue());
//			} else {
//				newMap.put(pre + "." + newKey, entry.getValue());
//			}
//		}
//		params.put("sort", "clicktime");
//        params.put("order", "desc");
//		PageUtils page = shifujieshaoService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, shifujieshao), params), params));
//        return R.ok().put("data", page);
//    }

    /**
     * 协同算法（基于用户的协同算法）
     */
    @RequestMapping("/autoSort2")

    public R autoSort2(@RequestParam Map<String, Object> params,ShifujieshaoEntity shifujieshao, HttpServletRequest request){
        //获取当前用户名
        String userName = (String)request.getSession().getAttribute("username");
        // 将limit参数转换为整数
        Integer limit = params.get("limit")==null?10:Integer.parseInt(params.get("limit").toString());
        // 查询所有师傅师信息
        List<YuyueshifuEntity> yuyueshifuList = yuyueshifuService.selectList(new EntityWrapper<YuyueshifuEntity>());
        //创建一个存储用户评分的Map
        Map<String, Map<String, Double>> ratings = new HashMap<>();
        // 判断友有师列表是否为空
        if(yuyueshifuList!=null && yuyueshifuList.size()>0) {
            // 遍历所有师傅师信息
            for(YuyueshifuEntity yuyueshifu : yuyueshifuList) {
                Map<String, Double> userRatings = null;
                // 判断当前用户是否已经评过分
                if(ratings.containsKey(yuyueshifu.getYonghuzhanghao().toString())) {
                    userRatings = ratings.get(yuyueshifu.getYonghuzhanghao().toString());
                } else {
                    // 如果不存在，则创建一个新的Map
                    userRatings = new HashMap<>();
                    ratings.put(yuyueshifu.getYonghuzhanghao().toString(), userRatings);
                }
                // 判断该用户对该维修师是否已经打分
                if(userRatings.containsKey(yuyueshifu.getWeixiuyuanxingming().toString())) {
                    // 如果已经打分，则将该用户的评分加1
                    userRatings.put(yuyueshifu.getWeixiuyuanxingming().toString(), userRatings.get(yuyueshifu.getWeixiuyuanxingming().toString())+1.0);
                } else {
                    // 如果不打分，则将该用户的评分设置为1
                    userRatings.put(yuyueshifu.getWeixiuyuanxingming().toString(), 1.0);
                }

            }
        }
        // 创建协同过滤对象
        UserBasedCollaborativeFiltering filter = new UserBasedCollaborativeFiltering(ratings);

        // 为指定用户推荐物品
        String targetUser = userName;
        int numRecommendations = limit;
        List<String> recommendations = filter.recommendItems(targetUser, numRecommendations);

        // 输出推荐结果
        System.out.println("Recommendations for " + targetUser + ":");
        for (String item : recommendations) {
            System.out.println(item);
        }
        EntityWrapper<ShifujieshaoEntity> ew = new EntityWrapper<ShifujieshaoEntity>();
        ew.in("weixiuyuanxingming", String.join(",", recommendations));
        if(recommendations!=null && recommendations.size()>0) {
            ew.last("order by FIELD(weixiuyuanxingming, "+"'"+String.join("','", recommendations)+"'"+")");
        }

        // 查询该用户下的所有数据
        PageUtils page = shifujieshaoService.queryPage(params, ew);
        List<ShifujieshaoEntity> pageList = (List<ShifujieshaoEntity>)page.getList();
        // 如果推荐的数据量小于指定的limit，则从所有数据中添加剩余的数据
        if(pageList.size()<limit) {
            int toAddNum = limit-pageList.size();
            ew = new EntityWrapper<ShifujieshaoEntity>();
            ew.notIn("weixiuyuanxingming", recommendations);
            ew.orderBy("id", false);
            ew.last("limit "+toAddNum);
            pageList.addAll(shifujieshaoService.selectList(ew));
        } else if(pageList.size()>limit) {
            pageList = pageList.subList(0, limit);
        }
        page.setList(pageList);
        return R.ok().put("data", page);
    }




}
