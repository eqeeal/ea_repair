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


import com.cl.dao.WeihushangpinDao;
import com.cl.entity.WeihushangpinEntity;
import com.cl.service.WeihushangpinService;
import com.cl.entity.view.WeihushangpinView;

@Service("weihushangpinService")
public class WeihushangpinServiceImpl extends ServiceImpl<WeihushangpinDao, WeihushangpinEntity> implements WeihushangpinService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<WeihushangpinEntity> page = this.selectPage(
                new Query<WeihushangpinEntity>(params).getPage(),
                new EntityWrapper<WeihushangpinEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<WeihushangpinEntity> wrapper) {
		  Page<WeihushangpinView> page =new Query<WeihushangpinView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<WeihushangpinView> selectListView(Wrapper<WeihushangpinEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public WeihushangpinView selectView(Wrapper<WeihushangpinEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
