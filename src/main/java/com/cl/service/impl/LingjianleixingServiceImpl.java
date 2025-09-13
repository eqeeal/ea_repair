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


import com.cl.dao.LingjianleixingDao;
import com.cl.entity.LingjianleixingEntity;
import com.cl.service.LingjianleixingService;
import com.cl.entity.view.LingjianleixingView;

@Service("lingjianleixingService")
public class LingjianleixingServiceImpl extends ServiceImpl<LingjianleixingDao, LingjianleixingEntity> implements LingjianleixingService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LingjianleixingEntity> page = this.selectPage(
                new Query<LingjianleixingEntity>(params).getPage(),
                new EntityWrapper<LingjianleixingEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<LingjianleixingEntity> wrapper) {
		  Page<LingjianleixingView> page =new Query<LingjianleixingView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<LingjianleixingView> selectListView(Wrapper<LingjianleixingEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LingjianleixingView selectView(Wrapper<LingjianleixingEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
