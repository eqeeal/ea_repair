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
 * 预约师傅
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email
 */
@TableName("yuyueshifu")
public class YuyueshifuEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public YuyueshifuEntity() {
		
	}
	
	public YuyueshifuEntity(T t) {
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
	 * 维修员姓名
	 */
					
	private String weixiuyuanxingming;
	
	/**
	 * 维修员工号
	 */
					
	private String weixiuyuangonghao;

	/*
	*维修员手机
	 */

	private String phone;



	/*
	*人工费
	 */
	private Long feiyong;
	
	/**
	 * 维修技能
	 */
					
	private String weixiujineng;
	
	/**
	 * 从业时间
	 */
					
	private String congyeshijian;
	
	/**
	 * 图片
	 */
					
	private String tupian;
	
	/**
	 * 上门维修时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date shangmenweixiushijian;
	
	/**
	 * 故障原因
	 */
					
	private String guzhangyuanyin;



	/*
	*是否支付
	 */
	private String ispay;

	@Override
	public String toString() {
		return "YuyueshifuEntity{" +
				"id=" + id +
				", weixiuyuanxingming='" + weixiuyuanxingming + '\'' +
				", weixiuyuangonghao='" + weixiuyuangonghao + '\'' +
				", phone='" + phone + '\'' +
				", feiyong=" + feiyong +
				", weixiujineng='" + weixiujineng + '\'' +
				", congyeshijian='" + congyeshijian + '\'' +
				", tupian='" + tupian + '\'' +
				", shangmenweixiushijian=" + shangmenweixiushijian +
				", guzhangyuanyin='" + guzhangyuanyin + '\'' +
				", weixiudizhidizhi='" + weixiudizhidizhi + '\'' +
				", yonghuzhanghao='" + yonghuzhanghao + '\'' +
				", yonghuxingming='" + yonghuxingming + '\'' +
				", yonghushouji='" + yonghushouji + '\'' +
				", sfsh='" + sfsh + '\'' +
				", shhf='" + shhf + '\'' +
				", addtime=" + addtime +
				'}';
	}

	/**
	 * 维修地址地址
	 */
					
	private String weixiudizhidizhi;
	
	/**
	 * 用户账号
	 */
					
	private String yonghuzhanghao;
	
	/**
	 * 用户姓名
	 */
					
	private String yonghuxingming;
	
	/**
	 * 用户手机
	 */

	private String yonghushouji;
	
	/**
	 * 是否审核
	 */
					
	private String sfsh;
	
	/**
	 * 回复内容
	 */
					
	private String shhf;

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	/*
	*订单状态
	 */
	private String status;
	
	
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
	 * 设置：维修员姓名
	 */
	public void setWeixiuyuanxingming(String weixiuyuanxingming) {
		this.weixiuyuanxingming = weixiuyuanxingming;
	}
	/**
	 * 获取：维修员姓名
	 */
	public String getWeixiuyuanxingming() {
		return weixiuyuanxingming;
	}
	/**
	 * 设置：维修员工号
	 */
	public void setWeixiuyuangonghao(String weixiuyuangonghao) {
		this.weixiuyuangonghao = weixiuyuangonghao;
	}
	/**
	 * 获取：维修员工号
	 */
	public String getWeixiuyuangonghao() {
		return weixiuyuangonghao;
	}
	/**
	 * 设置：维修技能
	 */
	public void setWeixiujineng(String weixiujineng) {
		this.weixiujineng = weixiujineng;
	}
	/**
	 * 获取：维修技能
	 */
	public String getWeixiujineng() {
		return weixiujineng;
	}
	/**
	 * 设置：从业时间
	 */
	public void setCongyeshijian(String congyeshijian) {
		this.congyeshijian = congyeshijian;
	}
	/**
	 * 获取：从业时间
	 */
	public String getCongyeshijian() {
		return congyeshijian;
	}
	/**
	 * 设置：图片
	 */
	public void setTupian(String tupian) {
		this.tupian = tupian;
	}
	/**
	 * 获取：图片
	 */
	public String getTupian() {
		return tupian;
	}
	/**
	 * 设置：上门维修时间
	 */
	public void setShangmenweixiushijian(Date shangmenweixiushijian) {
		this.shangmenweixiushijian = shangmenweixiushijian;
	}
	/**
	 * 获取：上门维修时间
	 */
	public Date getShangmenweixiushijian() {
		return shangmenweixiushijian;
	}
	/**
	 * 设置：故障原因
	 */
	public void setGuzhangyuanyin(String guzhangyuanyin) {
		this.guzhangyuanyin = guzhangyuanyin;
	}
	/**
	 * 获取：故障原因
	 */
	public String getGuzhangyuanyin() {
		return guzhangyuanyin;
	}
	/**
	 * 设置：维修地址地址
	 */
	public void setWeixiudizhidizhi(String weixiudizhidizhi) {
		this.weixiudizhidizhi = weixiudizhidizhi;
	}
	/**
	 * 获取：维修地址地址
	 */
	public String getWeixiudizhidizhi() {
		return weixiudizhidizhi;
	}
	/**
	 * 设置：用户账号
	 */
	public void setYonghuzhanghao(String yonghuzhanghao) {
		this.yonghuzhanghao = yonghuzhanghao;
	}
	/**
	 * 获取：用户账号
	 */
	public String getYonghuzhanghao() {
		return yonghuzhanghao;
	}
	/**
	 * 设置：用户姓名
	 */
	public void setYonghuxingming(String yonghuxingming) {
		this.yonghuxingming = yonghuxingming;
	}
	/**
	 * 获取：用户姓名
	 */
	public String getYonghuxingming() {
		return yonghuxingming;
	}
	/**
	 * 设置：用户手机
	 */
	public void setYonghushouji(String yonghushouji) {
		this.yonghushouji = yonghushouji;
	}
	/**
	 * 获取：用户手机
	 */
	public String getYonghushouji() {
		return yonghushouji;
	}
	/**
	 * 设置：是否审核
	 */
	public void setSfsh(String sfsh) {
		this.sfsh = sfsh;
	}
	/**
	 * 获取：是否审核
	 */
	public String getSfsh() {
		return sfsh;
	}
	/**
	 * 设置：回复内容
	 */
	public void setShhf(String shhf) {
		this.shhf = shhf;
	}
	/**
	 * 获取：回复内容
	 */
	public String getShhf() {
		return shhf;
	}

	//获取手机号
	public String getPhone() {
		return phone;
	}
	//设置手机号
	public void setPhone(String phone) {
		this.phone = phone;
	}
	//获取费用
	public Long getFeiyong() {
		return feiyong;
	}
	//设置费用
	public void setFeiyong(Long feiyong) {
		this.feiyong = feiyong;
	}

	//获取支付状态
	public String getIspay() {
		return ispay;
	}
	//设置支付状态
	public void setIspay(String ispay) {
		this.ispay = ispay;
	}

}
