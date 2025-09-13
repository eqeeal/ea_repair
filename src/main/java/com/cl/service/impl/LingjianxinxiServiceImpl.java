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


import com.cl.dao.LingjianxinxiDao;
import com.cl.entity.LingjianxinxiEntity;
import com.cl.service.LingjianxinxiService;
import com.cl.entity.view.LingjianxinxiView;

@Service("lingjianxinxiService")
public class LingjianxinxiServiceImpl extends ServiceImpl<LingjianxinxiDao, LingjianxinxiEntity> implements LingjianxinxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<LingjianxinxiEntity> page = this.selectPage(
                new Query<LingjianxinxiEntity>(params).getPage(),
                new EntityWrapper<LingjianxinxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<LingjianxinxiEntity> wrapper) {
		  Page<LingjianxinxiView> page =new Query<LingjianxinxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<LingjianxinxiView> selectListView(Wrapper<LingjianxinxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public LingjianxinxiView selectView(Wrapper<LingjianxinxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
