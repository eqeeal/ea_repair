package com.cl.service;

import com.baomidou.mybatisplus.mapper.Wrapper;
import com.baomidou.mybatisplus.service.IService;
import com.cl.entity.YuyueshifuEntity;
import com.cl.entity.view.YuyueshifuView;
import com.cl.utils.PageUtils;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;


/**
 * 预约师傅
 *
 * @author
 * @email
 */
public interface YuyueshifuService extends IService<YuyueshifuEntity> {

    PageUtils queryPage(Map<String, Object> params);

    List<YuyueshifuView> selectListView(Wrapper<YuyueshifuEntity> wrapper);

    YuyueshifuView selectView(@Param("ew") Wrapper<YuyueshifuEntity> wrapper);

    PageUtils queryPage(Map<String, Object> params, Wrapper<YuyueshifuEntity> wrapper);

	Long monthCount(Wrapper<YuyueshifuEntity> wrapper);


}

