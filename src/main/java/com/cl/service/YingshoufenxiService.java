package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.YingshoufenxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YingshoufenxiView;


/**
 * 营收分析
 *
 * @author 
 * @email
 */
public interface YingshoufenxiService extends IService<YingshoufenxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<YingshoufenxiView> selectListView(Wrapper<YingshoufenxiEntity> wrapper);
   	
   	YingshoufenxiView selectView(@Param("ew") Wrapper<YingshoufenxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<YingshoufenxiEntity> wrapper);
   	

    List<Map<String, Object>> selectValue(Map<String, Object> params,Wrapper<YingshoufenxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params,Wrapper<YingshoufenxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(Map<String, Object> params,Wrapper<YingshoufenxiEntity> wrapper);



}

