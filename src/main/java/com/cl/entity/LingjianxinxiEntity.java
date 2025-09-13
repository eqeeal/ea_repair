package com.cl.entity;

import com.baomidou.mybatisplus.annotations.TableId;
import com.baomidou.mybatisplus.annotations.TableName;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.lang.reflect.InvocationTargetException;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.beanutils.BeanUtils;
import com.baomidou.mybatisplus.annotations.TableField;
import com.baomidou.mybatisplus.enums.FieldFill;
import com.baomidou.mybatisplus.enums.IdType;


/**
 * 零件信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email
 */
@TableName("lingjianxinxi")
public class LingjianxinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public LingjianxinxiEntity() {
		
	}
	
	public LingjianxinxiEntity(T t) {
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
	 * 零件名称
	 */
					
	private String lingjianmingcheng;
	
	/**
	 * 零件类型
	 */
					
	private String lingjianleixing;
	
	/**
	 * 零件规格
	 */
					
	private String lingjianguige;
	
	/**
	 * 数量
	 */
					
	private Integer shuliang;
	
	/**
	 * 零件详情
	 */
					
	private String lingjianxiangqing;
	
	/**
	 * 零件图
	 */
					
	private String lingjiantu;
	
	/**
	 * 价格
	 */
					
	private Double price;
	
	/**
	 * 单限
	 */
					
	private Integer onelimittimes;
	
	/**
	 * 库存
	 */
					
	private Integer alllimittimes;

	/**
	 *获取安装费
	 */
	public Double getAnzhuangfei() {
		return anzhuangfei;
	}

	/**
	 *设置安装费
	 */
	public void setAnzhuangfei(Double anzhuangfei) {
		this.anzhuangfei = anzhuangfei;
	}

	/**
	 * 零件安装费用
	 */
	private Double anzhuangfei;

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
	 * 设置：零件名称
	 */
	public void setLingjianmingcheng(String lingjianmingcheng) {
		this.lingjianmingcheng = lingjianmingcheng;
	}
	/**
	 * 获取：零件名称
	 */
	public String getLingjianmingcheng() {
		return lingjianmingcheng;
	}
	/**
	 * 设置：零件类型
	 */
	public void setLingjianleixing(String lingjianleixing) {
		this.lingjianleixing = lingjianleixing;
	}
	/**
	 * 获取：零件类型
	 */
	public String getLingjianleixing() {
		return lingjianleixing;
	}
	/**
	 * 设置：零件规格
	 */
	public void setLingjianguige(String lingjianguige) {
		this.lingjianguige = lingjianguige;
	}
	/**
	 * 获取：零件规格
	 */
	public String getLingjianguige() {
		return lingjianguige;
	}
	/**
	 * 设置：数量
	 */
	public void setShuliang(Integer shuliang) {
		this.shuliang = shuliang;
	}
	/**
	 * 获取：数量
	 */
	public Integer getShuliang() {
		return shuliang;
	}
	/**
	 * 设置：零件详情
	 */
	public void setLingjianxiangqing(String lingjianxiangqing) {
		this.lingjianxiangqing = lingjianxiangqing;
	}
	/**
	 * 获取：零件详情
	 */
	public String getLingjianxiangqing() {
		return lingjianxiangqing;
	}
	/**
	 * 设置：零件图
	 */
	public void setLingjiantu(String lingjiantu) {
		this.lingjiantu = lingjiantu;
	}
	/**
	 * 获取：零件图
	 */
	public String getLingjiantu() {
		return lingjiantu;
	}
	/**
	 * 设置：价格
	 */
	public void setPrice(Double price) {
		this.price = price;
	}
	/**
	 * 获取：价格
	 */
	public Double getPrice() {
		return price;
	}
	/**
	 * 设置：单限
	 */
	public void setOnelimittimes(Integer onelimittimes) {
		this.onelimittimes = onelimittimes;
	}
	/**
	 * 获取：单限
	 */
	public Integer getOnelimittimes() {
		return onelimittimes;
	}
	/**
	 * 设置：库存
	 */
	public void setAlllimittimes(Integer alllimittimes) {
		this.alllimittimes = alllimittimes;
	}
	/**
	 * 获取：库存
	 */
	public Integer getAlllimittimes() {
		return alllimittimes;
	}

}
