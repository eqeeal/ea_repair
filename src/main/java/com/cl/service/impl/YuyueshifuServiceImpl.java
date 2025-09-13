package com.cl.service.impl;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.Month;
import java.util.Date;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.mapper.EntityWrapper;
import com.baomidou.mybatisplus.plugins.Page;
import com.baomidou.mybatisplus.service.impl.ServiceImpl;
import com.cl.utils.PageUtils;
import com.cl.utils.Query;


import com.cl.dao.YuyueshifuDao;
import com.cl.entity.YuyueshifuEntity;
import com.cl.service.YuyueshifuService;
import com.cl.entity.view.YuyueshifuView;

@Service("yuyueshifuService")
public class YuyueshifuServiceImpl extends ServiceImpl<YuyueshifuDao, YuyueshifuEntity> implements YuyueshifuService {
	
	
    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<YuyueshifuEntity> page = this.selectPage(
                new Query<YuyueshifuEntity>(params).getPage(),
                new EntityWrapper<YuyueshifuEntity>()
        );
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, Wrapper<YuyueshifuEntity> wrapper) {
		  Page<YuyueshifuView> page =new Query<YuyueshifuView>(params).getPage();
	        page.setRecords(baseMapper.selectListView(page,wrapper));
	    	PageUtils pageUtil = new PageUtils(page);
	    	return pageUtil;
 	}

	@Override
	public Long monthCount(Wrapper<YuyueshifuEntity> wrapper) {

		return baseMapper.selectNumbers(wrapper);
	}

	@Override
	public List<YuyueshifuView> selectListView(Wrapper<YuyueshifuEntity> wrapper) {

		return baseMapper.selectListView(wrapper);
	}

	@Override
	public YuyueshifuView selectView(Wrapper<YuyueshifuEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
