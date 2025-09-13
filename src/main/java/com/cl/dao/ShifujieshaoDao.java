package com.cl.dao;

import com.cl.entity.ShifujieshaoEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.ShifujieshaoView;


/**
 * 师傅介绍
 * 
 * @author 
 * @email
 */
public interface ShifujieshaoDao extends BaseMapper<ShifujieshaoEntity> {
	
	List<ShifujieshaoView> selectListView(@Param("ew") Wrapper<ShifujieshaoEntity> wrapper);

	List<ShifujieshaoView> selectListView(Pagination page,@Param("ew") Wrapper<ShifujieshaoEntity> wrapper);
	
	ShifujieshaoView selectView(@Param("ew") Wrapper<ShifujieshaoEntity> wrapper);
	

}
