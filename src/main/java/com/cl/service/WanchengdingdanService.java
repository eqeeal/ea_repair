package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.WanchengdingdanEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.WanchengdingdanView;


/**
 * 完成订单
 *
 * @author 
 * @email
 */
public interface WanchengdingdanService extends IService<WanchengdingdanEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<WanchengdingdanView> selectListView(Wrapper<WanchengdingdanEntity> wrapper);
   	
   	WanchengdingdanView selectView(@Param("ew") Wrapper<WanchengdingdanEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<WanchengdingdanEntity> wrapper);
   	

}

