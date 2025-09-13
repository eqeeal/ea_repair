package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.LingjianleixingEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.LingjianleixingView;


/**
 * 零件类型
 *
 * @author 
 * @email
 */
public interface LingjianleixingService extends IService<LingjianleixingEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LingjianleixingView> selectListView(Wrapper<LingjianleixingEntity> wrapper);
   	
   	LingjianleixingView selectView(@Param("ew") Wrapper<LingjianleixingEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<LingjianleixingEntity> wrapper);
   	

}

