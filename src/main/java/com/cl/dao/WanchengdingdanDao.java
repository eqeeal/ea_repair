package com.cl.dao;

import com.cl.entity.WanchengdingdanEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.WanchengdingdanView;


/**
 * 完成订单
 * 
 * @author 
 * @email
 */
public interface WanchengdingdanDao extends BaseMapper<WanchengdingdanEntity> {
	
	List<WanchengdingdanView> selectListView(@Param("ew") Wrapper<WanchengdingdanEntity> wrapper);

	List<WanchengdingdanView> selectListView(Pagination page,@Param("ew") Wrapper<WanchengdingdanEntity> wrapper);
	
	WanchengdingdanView selectView(@Param("ew") Wrapper<WanchengdingdanEntity> wrapper);
	

}
