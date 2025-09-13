package com.cl.dao;

import com.cl.entity.LingjianleixingEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.LingjianleixingView;


/**
 * 零件类型
 * 
 * @author 
 * @email
 */
public interface LingjianleixingDao extends BaseMapper<LingjianleixingEntity> {
	
	List<LingjianleixingView> selectListView(@Param("ew") Wrapper<LingjianleixingEntity> wrapper);

	List<LingjianleixingView> selectListView(Pagination page,@Param("ew") Wrapper<LingjianleixingEntity> wrapper);
	
	LingjianleixingView selectView(@Param("ew") Wrapper<LingjianleixingEntity> wrapper);
	

}
