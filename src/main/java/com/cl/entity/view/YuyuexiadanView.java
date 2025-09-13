package com.cl.entity.view;

import com.cl.entity.YuyuexiadanEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 预约下单
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2024-03-12 15:49:42
 */
@TableName("yuyuexiadan")
public class YuyuexiadanView  extends YuyuexiadanEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public YuyuexiadanView(){
	}
 
 	public YuyuexiadanView(YuyuexiadanEntity yuyuexiadanEntity){
 	try {
			BeanUtils.copyProperties(this, yuyuexiadanEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
