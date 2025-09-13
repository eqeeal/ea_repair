package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YuyuexiadanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YuyuexiadanView;


/**
 * 预约下单
 *
 * @author 
 * @email
 */
public interface YuyuexiadanService extends IService<YuyuexiadanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YuyuexiadanView> selectListView(Wrapper<YuyuexiadanEntity> wrapper);
   	
   	YuyuexiadanView selectView(@Param("ew") Wrapper<YuyuexiadanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YuyuexiadanEntity> wrapper);
   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<YuyuexiadanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<YuyuexiadanEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<YuyuexiadanEntity> wrapper);



}

