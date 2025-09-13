package com.cl.dao;

import com.cl.entity.YingshoufenxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YingshoufenxiView;


/**
 * 营收分析
 * 
 * @author 
 * @email
 */
public interface YingshoufenxiDao extends BaseMapper<YingshoufenxiEntity> {
	
	List<YingshoufenxiView> selectListView(@Param("ew") Wrapper<YingshoufenxiEntity> wrapper);

	List<YingshoufenxiView> selectListView(Pagination page,@Param("ew") Wrapper<YingshoufenxiEntity> wrapper);
	
	YingshoufenxiView selectView(@Param("ew") Wrapper<YingshoufenxiEntity> wrapper);
	

    List<Map<String, Object>> selectValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YingshoufenxiEntity> wrapper);

    List<Map<String, Object>> selectTimeStatValue(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YingshoufenxiEntity> wrapper);

    List<Map<String, Object>> selectGroup(@Param("params") Map<String, Object> params,@Param("ew") Wrapper<YingshoufenxiEntity> wrapper);



}
