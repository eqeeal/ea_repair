package com.cl.dao;

import com.cl.entity.YuyueshifuEntity;
import com.baomidou.mybatisplus.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.plugins.pagination.Pagination;

import org.apache.ibatis.annotations.Param;
import com.cl.entity.view.YuyueshifuView;


/**
 * 预约师傅
 * 
 * @author 
 * @email
 */
public interface YuyueshifuDao extends BaseMapper<YuyueshifuEntity> {
	
	List<YuyueshifuView> selectListView(@Param("ew") Wrapper<YuyueshifuEntity> wrapper);

	List<YuyueshifuView> selectListView(Pagination page,@Param("ew") Wrapper<YuyueshifuEntity> wrapper);
	
	YuyueshifuView selectView(@Param("ew") Wrapper<YuyueshifuEntity> wrapper);
	
	Long selectNumbers(@Param("ew")Wrapper<YuyueshifuEntity> wrapper);
}
