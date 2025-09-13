package com.cl.dao;

import com.cl.entity.YuyuexiadanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YuyuexiadanView;


/**
 * 预约下单
 * 
 * @author 
 * @email
 */
public interface YuyuexiadanDao extends BaseMapper<YuyuexiadanEntity> {
	
	List<YuyuexiadanView> selectListView(@Param("ew") Wrapper<YuyuexiadanEntity> wrapper);

	List<YuyuexiadanView> selectListView(Pagination page,@Param("ew") Wrapper<YuyuexiadanEntity> wrapper);
	
	YuyuexiadanView selectView(@Param("ew") Wrapper<YuyuexiadanEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YuyuexiadanEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YuyuexiadanEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YuyuexiadanEntity> wrapper);



}
