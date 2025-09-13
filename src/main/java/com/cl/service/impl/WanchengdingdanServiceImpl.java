package com.cl.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.WanchengdingdanDao;
import com.cl.entity.WanchengdingdanEntity;
import com.cl.service.WanchengdingdanService;
import com.cl.entity.view.WanchengdingdanView;

@Service("wanchengdingdanService")
public class WanchengdingdanServiceImpl extends ServiceImpl<WanchengdingdanDao, WanchengdingdanEntity> implements WanchengdingdanService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<WanchengdingdanEntity> page = this.selectPage(
                new Query<WanchengdingdanEntity>(params).getPage(),
                new EntityWrapper<WanchengdingdanEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<WanchengdingdanEntity> wrapper) {
		  Page<WanchengdingdanView> page =new Query<WanchengdingdanView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<WanchengdingdanView> selectListView(Wrapper<WanchengdingdanEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public WanchengdingdanView selectView(Wrapper<WanchengdingdanEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
