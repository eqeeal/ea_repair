package com.cl.controller;

import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.cl.entity.*;
import com.cl.entity.view.*;
import com.cl.service.*;


import org.apache.ibatis.annotations.Param;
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

import com.cl.utils.PageUtils;
import com.cl.utils.R;
import com.cl.utils.MPUtil;

/**
 * 营收分析
 * 后端接口
 */
@RestController
@RequestMapping("/yingshoufenxi")

public class YingshoufenxiController {
    @Autowired
    private YingshoufenxiService yingshoufenxiService;

    @Autowired
    private YuyueshifuService yuyueshifuService;

    @Autowired
    private OrdersService ordersService;

    @Autowired
    private YuyuexiadanService yuyuexiadanService;

    @Autowired
    private GongzixinxiService gongzixinxiService;

    /**
     * 后端列表
     */
    @RequestMapping("/page")

    public R page(@RequestParam Map<String, Object> params,YingshoufenxiEntity yingshoufenxi,
		HttpServletRequest request){
        EntityWrapper<YingshoufenxiEntity> ew = new EntityWrapper<YingshoufenxiEntity>();

		PageUtils page = yingshoufenxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yingshoufenxi), params), params));

        return R.ok().put("data", page);
    }
    
    /**
     * 前端列表
     */
	@IgnoreAuth
    @RequestMapping("/list")

    public R list(@RequestParam Map<String, Object> params,YingshoufenxiEntity yingshoufenxi, 
		HttpServletRequest request){
        EntityWrapper<YingshoufenxiEntity> ew = new EntityWrapper<YingshoufenxiEntity>();

		PageUtils page = yingshoufenxiService.queryPage(params, MPUtil.sort(MPUtil.between(MPUtil.likeOrEq(ew, yingshoufenxi), params), params));
        return R.ok().put("data", page);
    }

	/**
     * 列表
     */
    @RequestMapping("/lists")

    public R list( YingshoufenxiEntity yingshoufenxi){
       	EntityWrapper<YingshoufenxiEntity> ew = new EntityWrapper<YingshoufenxiEntity>();
      	ew.allEq(MPUtil.allEQMapPre( yingshoufenxi, "yingshoufenxi")); 
        return R.ok().put("data", yingshoufenxiService.selectListView(ew));
    }

	 /**
     * 查询
     */
    @RequestMapping("/query")

    public R query(YingshoufenxiEntity yingshoufenxi){
        EntityWrapper< YingshoufenxiEntity> ew = new EntityWrapper< YingshoufenxiEntity>();
 		ew.allEq(MPUtil.allEQMapPre( yingshoufenxi, "yingshoufenxi")); 
		YingshoufenxiView yingshoufenxiView =  yingshoufenxiService.selectView(ew);
		return R.ok("查询营收分析成功").put("data", yingshoufenxiView);
    }
	
    /**
     * 后端详情
     */
    @RequestMapping("/info/{id}")

    public R info(@PathVariable("id") Long id){
        YingshoufenxiEntity yingshoufenxi = yingshoufenxiService.selectById(id);
		yingshoufenxi = yingshoufenxiService.selectView(new EntityWrapper<YingshoufenxiEntity>().eq("id", id));
        return R.ok().put("data", yingshoufenxi);
    }

    /**
     * 后端首页本月线上，线下，零件订单数量以及总收入
     */
    @RequestMapping("/getMonthDatas")

    public R info1(){
        EntityWrapper<YuyuexiadanEntity> ew = new EntityWrapper<YuyuexiadanEntity>();
        EntityWrapper<YuyueshifuEntity> ew1 = new EntityWrapper<YuyueshifuEntity>();
        EntityWrapper<OrdersEntity> ew2 = new EntityWrapper<OrdersEntity>();
        LocalDate today = LocalDate.now();
        int month = today.getMonthValue();
        LocalDate start = LocalDate.now().withMonth(month).withDayOfMonth(1);
        LocalDate endTime = LocalDate.now().withMonth(month).with(TemporalAdjusters.lastDayOfMonth());
        ew1.between("addtime", start, endTime);//限制当月线上预约师傅时间
        ew.between("addtime", start, endTime);
        ew2.between("addtime", start, endTime);
        ew.eq("ispay","已支付");
        ew2.eq("status","已支付");
        List<Double> datas = new ArrayList<>();
        datas.add(0,(double) yuyueshifuService.selectCount(ew1) );
        datas.add(1,(double) yuyuexiadanService.selectCount(ew) );
        datas.add(2,(double) ordersService.selectCount(ew2));
        List<YuyueshifuEntity> wanchengdingdan=yuyueshifuService.selectList(ew1);
        List<YuyuexiadanView> yuyuexiadanView=yuyuexiadanService.selectListView(ew);
        List<OrdersEntity> orders=ordersService.selectList(ew2);
        double xianshangtotal = 0.0;
        double xianxiatol=0.0;
        double lingjiantotal=0.0;
        double jiaoyiMoney = 0.0;
        for (YuyueshifuEntity item : wanchengdingdan) {
            xianshangtotal += item.getFeiyong();
        }
        for (YuyuexiadanView item1 : yuyuexiadanView) {
            xianxiatol+=item1.getJiage();
        }
        for (OrdersEntity item2 : orders) {
            lingjiantotal+=item2.getTotal();
        }
        jiaoyiMoney=xianshangtotal+xianxiatol+lingjiantotal;
        datas.add(3,jiaoyiMoney);
        return R.ok().put("data", datas);

    }


    /**
     * 前端详情
     */
	@IgnoreAuth
    @RequestMapping("/detail/{id}")

    public R detail(@PathVariable("id") Long id){
        YingshoufenxiEntity yingshoufenxi = yingshoufenxiService.selectById(id);
		yingshoufenxi = yingshoufenxiService.selectView(new EntityWrapper<YingshoufenxiEntity>().eq("id", id));
        return R.ok().put("data", yingshoufenxi);
    }
    



    /**
     * 后端保存
     */
    @RequestMapping("/save")

    public R save(@RequestBody YingshoufenxiEntity yingshoufenxi, HttpServletRequest request){
    	yingshoufenxi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yingshoufenxi);
        yingshoufenxiService.insert(yingshoufenxi);
        return R.ok();
    }


    /**
     *根据时间统计各项数据
     */
    @RequestMapping("/getAdd")

    public R getAdd(@Param("yuefen") String yuefen){
        YingshoufenxiEntity yingshou = new YingshoufenxiEntity<>();
        yingshou.setYuefen(yuefen);
        int yuefen1= Integer.parseInt(yuefen);

        EntityWrapper<YuyueshifuEntity> ew = new EntityWrapper<YuyueshifuEntity>();
        EntityWrapper<OrdersEntity> ew1 = new EntityWrapper<OrdersEntity>();
        EntityWrapper<YuyuexiadanEntity> ew2 = new EntityWrapper<YuyuexiadanEntity>();
        EntityWrapper<GongzixinxiEntity> ew3 = new EntityWrapper<GongzixinxiEntity>();
        //先传当前月份
        LocalDate start = LocalDate.now().withMonth(yuefen1).withDayOfMonth(1);
        LocalDate endTime = LocalDate.now().withMonth(yuefen1).with(TemporalAdjusters.lastDayOfMonth());
        ew.between("shangmenweixiushijian", start, endTime);//限制当月线上预约师傅时间
        ew1.between("addtime",start,endTime);//限制当月购买零件时间
        ew2.between("addtime",start,endTime);//限制当月线下时间
        ew3.between("addtime",start,endTime);
        ew.eq("status","已完成");
        ew1.eq("status","已支付");
        ew2.eq("ispay","已支付");
        ew3.eq("yuefen",yuefen);
        List<YuyueshifuView> yuyueshifu=yuyueshifuService.selectListView(ew);
        List<OrdersView> ordersView=ordersService.selectListView(ew1);
        List<YuyuexiadanView> xianxiaView=yuyuexiadanService.selectListView(ew2);
        List<GongzixinxiEntity> gongzi= gongzixinxiService.selectList(ew3);

        // 定义一个变量来存储费用总和
        double xianshangtotal = 0.0;
        double lingjiantotal=0.0;
        double xianxiatotal=0.0;
        double gongzitotal=0.0;
        // 遍历当前月份和状态符合条件的yuyueshifu列表，并将其feiyong求和
        for (YuyueshifuView item : yuyueshifu) {
            xianshangtotal += item.getFeiyong();
        }
        for (OrdersView item1 : ordersView) {
            lingjiantotal+=item1.getTotal();
        }
        for (YuyuexiadanView itme2 : xianxiaView) {
            xianxiatotal+=itme2.getJiage();
        }
        for (GongzixinxiEntity tem3 : gongzi) {
            gongzitotal+=Double.parseDouble(tem3.getShifagongzi());
        }
        // 将费用总和存储在yingshou对象中，或者按照你的业务逻辑进行处理
        yingshou.setYuyuexiadanzongshouru(xianshangtotal);
        yingshou.setYonghugoumailingjianzongshouru(lingjiantotal);
        yingshou.setXianxiazongshouru(xianxiatotal);
        yingshou.setSuoyoushifugongzi(gongzitotal);
        return R.ok().put("data",yingshou);
    }




    /**
     * 前端保存
     */
    @RequestMapping("/add")

    public R add(@RequestBody YingshoufenxiEntity yingshoufenxi, HttpServletRequest request){
    	yingshoufenxi.setId(new Date().getTime()+new Double(Math.floor(Math.random()*1000)).longValue());
    	//ValidatorUtils.validateEntity(yingshoufenxi);
        yingshoufenxiService.insert(yingshoufenxi);
        return R.ok();
    }



    /**
     * 修改
     */
    @RequestMapping("/update")
    @Transactional

    public R update(@RequestBody YingshoufenxiEntity yingshoufenxi, HttpServletRequest request){
        //ValidatorUtils.validateEntity(yingshoufenxi);
        yingshoufenxiService.updateById(yingshoufenxi);//全部更新
        return R.ok();
    }



    

    /**
     * 删除
     */
    @RequestMapping("/delete")

    public R delete(@RequestBody Long[] ids){
        yingshoufenxiService.deleteBatchIds(Arrays.asList(ids));
        return R.ok();
    }

    /**
     * 获取店铺总收入
     */
    @RequestMapping("/getZongshouru")

    public R totalShouru(){
        EntityWrapper<YingshoufenxiEntity> ew = new EntityWrapper<YingshoufenxiEntity>();
        List<YingshoufenxiEntity> yingshoufenxi=yingshoufenxiService.selectList(ew);
        double total=0.0;
        for(YingshoufenxiEntity yingshoufenxiEntity:yingshoufenxi){
            total+=yingshoufenxiEntity.getDianpudeshouru();
        }
        return R.ok().put("data",total);
    }




    /**
     * （按值统计）
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}")

    public R value(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName,HttpServletRequest request) {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        EntityWrapper<YingshoufenxiEntity> ew = new EntityWrapper<YingshoufenxiEntity>();
        List<Map<String, Object>> result = yingshoufenxiService.selectValue(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }

    /**
     * （按值统计(多)）
     */
    @RequestMapping("/valueMul/{xColumnName}")

    public R valueMul(@PathVariable("xColumnName") String xColumnName,@RequestParam String yColumnNameMul, HttpServletRequest request) {
        String[] yColumnNames = yColumnNameMul.split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        EntityWrapper<YingshoufenxiEntity> ew = new EntityWrapper<YingshoufenxiEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);

            List<Map<String, Object>> result = yingshoufenxiService.selectValue(params, ew);
            // 初始化一个包含所有月份的列表
            List<Integer> allMonths = new ArrayList<>();
            for (int j = 1; j <= 12; j++) {
                allMonths.add(j);
            }
// 创建一个新的结果列表，用于存储补充完整后的数据
            List<Map<String, Object>> completeResult = new ArrayList<>();

// 遍历所有月份
            for (int month : allMonths) {
                // 标记当前月份是否在原始数据中存在，默认为false
                boolean found = false;

                // 遍历原始数据，检查当前月份是否已存在于原始数据中
                for (Map<String, Object> entry : result) {
                    int yuefen = Integer.parseInt((String) entry.get("yuefen"));

                    // 如果当前月份已存在于原始数据中，则将标记设置为true，并将该条数据添加到补充完整的结果列表中
                    if (yuefen == month) {
                        completeResult.add(entry);
                        found = true;
                        break;
                    }
                }

                // 如果当前月份在原始数据中不存在，则创建一个新的包含默认值的条目，并添加到补充完整的结果列表中
                if (!found) {
                    Map<String, Object> entry = new HashMap<>();

                    entry.put("yuefen", String.valueOf(month));
                    entry.put("total", 0.0); // 默认总数为0.0
                    completeResult.add(entry);
                }
            }

// 将补充完整的结果列表添加到result2中
            result2.add(completeResult);
//            for (int j=1;j<13;j++){
//                Map<String, Object> map1= new HashMap<String, Object>();
//                for (Map<String, Object> map : result) {
//                    if(!map.get("yuefen").equals(j)){
//                        map1.put("yuefen",j);
//                        map1.put("total",0.0);
//                        result.add(map1);
//                        break;
//                    }
//                }
//            }
//            System.out.println(result.toString());
//            for(Map<String, Object> m : result) {
//                for(String k : m.keySet()) {
//                    if(m.get(k) instanceof Date) {
//                        m.put(k, sdf.format((Date)m.get(k)));
//                    }
//                }
//            }
//            result2.add(result);
        }
        return R.ok().put("data", result2);
    }

    /**
     * （按值统计）时间统计类型
     */
    @RequestMapping("/value/{xColumnName}/{yColumnName}/{timeStatType}")
    public R valueDay(@PathVariable("yColumnName") String yColumnName, @PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType,HttpServletRequest request) {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("yColumn", yColumnName);
        params.put("timeStatType", timeStatType);
        EntityWrapper<YingshoufenxiEntity> ew = new EntityWrapper<YingshoufenxiEntity>();
        List<Map<String, Object>> result = yingshoufenxiService.selectTimeStatValue(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }

    /**
     * （按值统计）时间统计类型(多)
     */
    @RequestMapping("/valueMul/{xColumnName}/{timeStatType}")
    public R valueMulDay(@PathVariable("xColumnName") String xColumnName, @PathVariable("timeStatType") String timeStatType,@RequestParam String yColumnNameMul,HttpServletRequest request) {
        String[] yColumnNames = yColumnNameMul.split(",");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("xColumn", xColumnName);
        params.put("timeStatType", timeStatType);
        List<List<Map<String, Object>>> result2 = new ArrayList<List<Map<String,Object>>>();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        EntityWrapper<YingshoufenxiEntity> ew = new EntityWrapper<YingshoufenxiEntity>();
        for(int i=0;i<yColumnNames.length;i++) {
            params.put("yColumn", yColumnNames[i]);
            List<Map<String, Object>> result = yingshoufenxiService.selectTimeStatValue(params, ew);
            for(Map<String, Object> m : result) {
                for(String k : m.keySet()) {
                    if(m.get(k) instanceof Date) {
                        m.put(k, sdf.format((Date)m.get(k)));
                    }
                }
            }
            result2.add(result);
        }
        return R.ok().put("data", result2);
    }

    /**
     * 分组统计
     */
    @RequestMapping("/group/{columnName}")
    public R group(@PathVariable("columnName") String columnName,HttpServletRequest request) {
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("column", columnName);
        EntityWrapper<YingshoufenxiEntity> ew = new EntityWrapper<YingshoufenxiEntity>();
        List<Map<String, Object>> result = yingshoufenxiService.selectGroup(params, ew);
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        for(Map<String, Object> m : result) {
            for(String k : m.keySet()) {
                if(m.get(k) instanceof Date) {
                    m.put(k, sdf.format((Date)m.get(k)));
                }
            }
        }
        return R.ok().put("data", result);
    }






}
