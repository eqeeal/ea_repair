package com.cl.dao;

import com.cl.entity.LingjianxinxiEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.LingjianxinxiView;


/**
 * 零件信息
 * 
 * @author 
 * @email
 */
public interface LingjianxinxiDao extends BaseMapper<LingjianxinxiEntity> {
	
	List<LingjianxinxiView> selectListView(@Param("ew") Wrapper<LingjianxinxiEntity> wrapper);

	List<LingjianxinxiView> selectListView(Pagination page,@Param("ew") Wrapper<LingjianxinxiEntity> wrapper);
	
	LingjianxinxiView selectView(@Param("ew") Wrapper<LingjianxinxiEntity> wrapper);
	

}
