package com.cl.entity.view;

import com.cl.entity.WeihushangpinEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 维护商品
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2024-03-12 15:49:42
 */
@TableName("weihushangpin")
public class WeihushangpinView  extends WeihushangpinEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public WeihushangpinView(){
	}
 
 	public WeihushangpinView(WeihushangpinEntity weihushangpinEntity){
 	try {
			BeanUtils.copyProperties(this, weihushangpinEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
