package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.LingjianxinxiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.LingjianxinxiView;


/**
 * 零件信息
 *
 * @author 
 * @email
 */
public interface LingjianxinxiService extends IService<LingjianxinxiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<LingjianxinxiView> selectListView(Wrapper<LingjianxinxiEntity> wrapper);
   	
   	LingjianxinxiView selectView(@Param("ew") Wrapper<LingjianxinxiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<LingjianxinxiEntity> wrapper);
   	

}

