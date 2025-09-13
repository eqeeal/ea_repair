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


import com.cl.dao.YingshoufenxiDao;
import com.cl.entity.YingshoufenxiEntity;
import com.cl.service.YingshoufenxiService;
import com.cl.entity.view.YingshoufenxiView;

@Service("yingshoufenxiService")
public class YingshoufenxiServiceImpl extends ServiceImpl<YingshoufenxiDao, YingshoufenxiEntity> implements YingshoufenxiService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YingshoufenxiEntity> page = this.selectPage(
                new Query<YingshoufenxiEntity>(params).getPage(),
                new EntityWrapper<YingshoufenxiEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YingshoufenxiEntity> wrapper) {
		  Page<YingshoufenxiView> page =new Query<YingshoufenxiView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}
    
	@Override
	public List<YingshoufenxiView> selectListView(Wrapper<YingshoufenxiEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YingshoufenxiView selectView(Wrapper<YingshoufenxiEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}

    @Override
    public List<Map<String, Object>> selectValue(Map<String, Object> params, Wrapper<YingshoufenxiEntity> wrapper) {
        return baseMapper.selectValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectTimeStatValue(Map<String, Object> params, Wrapper<YingshoufenxiEntity> wrapper) {
        return baseMapper.selectTimeStatValue(params, wrapper);
    }

    @Override
    public List<Map<String, Object>> selectGroup(Map<String, Object> params, Wrapper<YingshoufenxiEntity> wrapper) {
        return baseMapper.selectGroup(params, wrapper);
    }




}
