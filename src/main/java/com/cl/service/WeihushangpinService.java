package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.WeihushangpinEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.WeihushangpinView;


/**
 * 维护商品
 *
 * @author 
 * @email
 */
public interface WeihushangpinService extends IService<WeihushangpinEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<WeihushangpinView> selectListView(Wrapper<WeihushangpinEntity> wrapper);
   	
   	WeihushangpinView selectView(@Param("ew") Wrapper<WeihushangpinEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<WeihushangpinEntity> wrapper);
   	

}

