package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;

import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;


/**
 * 营收分析
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email
 */
@TableName("yingshoufenxi")
public class YingshoufenxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public YingshoufenxiEntity() {
		
	}
	
	public YingshoufenxiEntity(T t) {
		try {
			BeanUtils.copyProperties(this, t);
		} catch (IllegalAccessException | InvocationTargetException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	/**
	 * 主键id
	 */
	@TableId
	private Long id;
	/**
	 * 月份
	 */
					
	private String yuefen;
	
	/**
	 * 预约下单总收入
	 */
					
	private Double yuyuexiadanzongshouru;

	/*
	*线下预约总收入
	 */



	private Double xianxiazongshouru;
	
	/**
	 * 用户购买零件总收入
	 */
					
	private Double yonghugoumailingjianzongshouru;
	
	/**
	 * 所有师傅工资
	 */
					
	private Double suoyoushifugongzi;
	
	/**
	 * 店铺的收入
	 */
					
	private Double dianpudeshouru;
	
	
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat
	private Date addtime;

	public Date getAddtime() {
		return addtime;
	}
	public void setAddtime(Date addtime) {
		this.addtime = addtime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}
	/**
	 * 设置：月份
	 *
	 * @return
	 */
	public int setYuefen(String yuefen) {
		this.yuefen = yuefen;
		return 0;
	}
	/**
	 * 获取：月份
	 */
	public String getYuefen() {
		return yuefen;
	}
	/**
	 * 设置：预约下单总收入
	 */
	public void setYuyuexiadanzongshouru(Double yuyuexiadanzongshouru) {
		this.yuyuexiadanzongshouru = yuyuexiadanzongshouru;
	}
	/**
	 * 获取：预约下单总收入
	 */
	public Double getYuyuexiadanzongshouru() {
		return yuyuexiadanzongshouru;
	}
	/**
	 * 设置：用户购买零件总收入
	 */
	public void setYonghugoumailingjianzongshouru(Double yonghugoumailingjianzongshouru) {
		this.yonghugoumailingjianzongshouru = yonghugoumailingjianzongshouru;
	}
	/**
	 * 获取：用户购买零件总收入
	 */
	public Double getYonghugoumailingjianzongshouru() {
		return yonghugoumailingjianzongshouru;
	}
	/**
	 * 设置：所有师傅工资
	 */
	public void setSuoyoushifugongzi(Double suoyoushifugongzi) {
		this.suoyoushifugongzi = suoyoushifugongzi;
	}
	/**
	 * 获取：所有师傅工资
	 */
	public Double getSuoyoushifugongzi() {
		return suoyoushifugongzi;
	}
	/**
	 * 设置：店铺的收入
	 */
	public void setDianpudeshouru(Double dianpudeshouru) {
		this.dianpudeshouru = dianpudeshouru;
	}
	/**
	 * 获取：店铺的收入
	 */
	public Double getDianpudeshouru() {
		return dianpudeshouru;
	}


	public Double getXianxiazongshouru() {
		return xianxiazongshouru;
	}

	public void setXianxiazongshouru(Double xianxiazongshouru) {
		this.xianxiazongshouru = xianxiazongshouru;
	}
}
