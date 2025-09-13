package com.cl.entity.view;

import com.cl.entity.YingshoufenxiEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 营收分析
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2024-03-12 15:49:43
 */
@TableName("yingshoufenxi")
public class YingshoufenxiView  extends YingshoufenxiEntity implements Serializable {
	private static final long serialVersionUID = 1L;

	public YingshoufenxiView(){
	}
 
 	public YingshoufenxiView(YingshoufenxiEntity yingshoufenxiEntity){
 	try {
			BeanUtils.copyProperties(this, yingshoufenxiEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
