package com.cl.entity.view;

import com.cl.entity.ShifujieshaoEntity;

import com.baomidou.mybatisplus.annotations.TableName;
import org.apache.commons.beanutils.BeanUtils;
import java.lang.reflect.InvocationTargetException;
import java.math.BigDecimal;

import java.io.Serializable;
import com.cl.utils.EncryptUtil;
 

/**
 * 师傅介绍
 * 后端返回视图实体辅助类   
 * （通常后端关联的表或者自定义的字段需要返回使用）
 * @author 
 * @email 
 * @date 2024-03-12 15:49:43
 */
@TableName("shifujieshao")
public class ShifujieshaoView  extends ShifujieshaoEntity implements Serializable {
	private static final long serialVersionUID = 1L;
	public Long getMonthCount() {
		return monthCount;
	}

	public void setMonthCount(Long monthCount) {
		this.monthCount = monthCount;
	}

	public Long getTotalCount() {
		return totalCount;
	}

	public void setTotalCount(Long totalCount) {
		this.totalCount = totalCount;
	}

	private Long monthCount;
	private Long totalCount;

	public ShifujieshaoView(){
	}
 
 	public ShifujieshaoView(ShifujieshaoEntity shifujieshaoEntity){
 	try {
			BeanUtils.copyProperties(this, shifujieshaoEntity);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
 		
	}


}
