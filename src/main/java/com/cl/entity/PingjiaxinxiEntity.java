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
 * 评价信息
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email
 */
@TableName("pingjiaxinxi")
public class PingjiaxinxiEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public PingjiaxinxiEntity() {
		
	}
	
	public PingjiaxinxiEntity(T t) {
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
	 * 评价
	 */
					
	private String pinglunxinxi;
	
	/**
	 * 评分
	 */
					
	private Double pingfen;
	
	/**
	 * 评价图
	 */
					
	private String pingjiatu;
	
	/**
	 * 跨表用户id
	 */
					
	private Long crossuserid;

	public String getWeixiuyuangonghao() {
		return weixiuyuangonghao;
	}

	public void setWeixiuyuangonghao(String weixiuyuangonghao) {
		this.weixiuyuangonghao = weixiuyuangonghao;
	}

	/**
	 * 维修员工号
	 */
					
	private String weixiuyuangonghao;

	/*
	*不同订单类型的id
	 */
	private Long dingdanid;

	public Long getYuyueshifuid() {
		return yuyueshifuid;
	}

	public void setYuyueshifuid(Long yuyueshifuid) {
		this.yuyueshifuid = yuyueshifuid;
	}

	/**
	 * 预约师傅订单id
	 */
	private Long yuyueshifuid;

	/*
	*获取评论信息
	 */
	public String getPinglunxinxi() {
		return pinglunxinxi;
	}

	//设置评论信息
	public void setPinglunxinxi(String pinglunxinxi) {
		this.pinglunxinxi = pinglunxinxi;
	}
	//获取订单id
	public Long getDingdanid() {
		return dingdanid;
	}
	//设置订单id
	public void setDingdanid(Long dingdanid) {
		this.dingdanid = dingdanid;
	}
	//获取订单类型
	public String getDingdanleixin() {
		return dingdanleixin;
	}
	//设置订单类型
	public void setDingdanleixin(String dingdanleixin) {
		this.dingdanleixin = dingdanleixin;
	}

	/*
	*订单类型
	 */
	private String dingdanleixin;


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
	 * 设置：评分
	 */
	public void setPingfen(Double pingfen) {
		this.pingfen = pingfen;
	}
	/**
	 * 获取：评分
	 */
	public Double getPingfen() {
		return pingfen;
	}
	/**
	 * 设置：评价图
	 */
	public void setPingjiatu(String pingjiatu) {
		this.pingjiatu = pingjiatu;
	}
	/**
	 * 获取：评价图
	 */
	public String getPingjiatu() {
		return pingjiatu;
	}
	/**
	 * 设置：跨表用户id
	 */
	public void setCrossuserid(Long crossuserid) {
		this.crossuserid = crossuserid;
	}
	/**
	 * 获取：跨表用户id
	 */
	public Long getCrossuserid() {
		return crossuserid;
	}


}
