package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.utils.PageUtils;
import com.cl.entity.ShifujieshaoEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShifujieshaoView;


/**
 * 师傅介绍
 *
 * @author 
 * @email
 */
public interface ShifujieshaoService extends IService<ShifujieshaoEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<ShifujieshaoView> selectListView(Wrapper<ShifujieshaoEntity> wrapper);
   	
   	ShifujieshaoView selectView(@Param("ew") Wrapper<ShifujieshaoEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,Wrapper<ShifujieshaoEntity> wrapper);
   	

}

