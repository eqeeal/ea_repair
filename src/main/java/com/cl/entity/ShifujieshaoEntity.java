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
 * 师傅介绍
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email
 */
@TableName("shifujieshao")
public class ShifujieshaoEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public ShifujieshaoEntity() {
		
	}
	
	public ShifujieshaoEntity(T t) {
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
	 * 维修员工号
	 */
					
	private String weixiuyuangonghao;
	/**
	 * 维修员姓名
	 */

	private String weixiuyuanxingming;


	/**
	 * 维修员手机
	 */
	private String phone;


	/**
	 *学历
	 */
	private String xueli;

	/**
	 *性别
	 */
	private String sex;

	/**
	 *年龄
	 */
	private Long age;

	/**
	 *技能证书
	 */
	private String jinengzhengshu;

	/**
	 *接单量
	 */
	private Long jiedanliang;

	/**
	 * 总接单量
	 */
	private Long zongjiedanliang;

	/**
	 * 总的评分
	 */
	private Float pingfen;

	/**
	 *人工费用
	 */
	private Long feiyong;


	/**
	 * 维修技能
	 */
					
	private String weixiujineng;
	
	/**
	 * 从业时间
	 */
					
	private Long congyeshijian;
	
	/**
	 * 详情介绍
	 */
					
	private String xiangqingjieshao;
	
	/**
	 * 图片
	 */
					
	private String tupian;
	
	/**
	 * 状态
	 */
					
	private String zhuangtai;
	
	/**
	 * 最近点击时间
	 */
				
	@JsonFormat(locale="zh", timezone="GMT+8", pattern="yyyy-MM-dd HH:mm:ss")
	@DateTimeFormat 		
	private Date clicktime;
	
	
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
	public void setCongyeshijian(Long congyeshijian) {
		this.congyeshijian = congyeshijian;
	}
	/**
	 * 获取：从业时间
	 */
	public Long getCongyeshijian() {
		return congyeshijian;
	}
	/**
	 * 设置：详情介绍
	 */
	public void setXiangqingjieshao(String xiangqingjieshao) {
		this.xiangqingjieshao = xiangqingjieshao;
	}
	/**
	 * 获取：详情介绍
	 */
	public String getXiangqingjieshao() {
		return xiangqingjieshao;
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
	 * 设置：状态
	 */
	public void setZhuangtai(String zhuangtai) {
		this.zhuangtai = zhuangtai;
	}
	/**
	 * 获取：状态
	 */
	public String getZhuangtai() {
		return zhuangtai;
	}
	/**
	 * 设置：最近点击时间
	 */
	public void setClicktime(Date clicktime) {
		this.clicktime = clicktime;
	}
	/**
	 * 获取：最近点击时间
	 */
	public Date getClicktime() {
		return clicktime;
	}

	/**
	 *获取性别
	 */
	public String getSex() {
		return sex;
	}
	/**
	 *设置性别
	 */
	public void setSex(String sex) {
		this.sex = sex;
	}
	/**
	 *获取年龄
	 */
	public Long getAge() {
		return age;
	}
	/**
	 *设置年龄
	 */
	public void setAge(Long age) {
		this.age = age;
	}
	/**
	 *获取技能证书
	 */
	public String getJinengzhengshu() {
		return jinengzhengshu;
	}
	/**
	 *设置技能证书
	 */
	public void setJinengzhengshu(String jinengzhengshu) {
		this.jinengzhengshu = jinengzhengshu;
	}
	/**
	 *获取接单量
	 */
	public Long getJiedanliang() {
		return jiedanliang;
	}
	/**
	 *设置接单量
	 */
	public void setJiedanliang(Long jiedanliang) {
		this.jiedanliang = jiedanliang;
	}
	/**
	 *获取总接单量
	 */
	public Long getZongjiedanliang() {
		return zongjiedanliang;
	}
	/**
	 *设置总接单量
	 */
	public void setZongjiedanliang(Long zongjiedanliang) {
		this.zongjiedanliang = zongjiedanliang;
	}
	/**
	 *获取评分
	 */
	public Float getPingfen() {
		return pingfen;
	}
	/**
	 *设置评分
	 */
	public void setPingfen(Float pingfen) {
		this.pingfen = pingfen;
	}
	/**
	 *获取预约费用
	 */
	public Long getFeiyong() {
		return feiyong;
	}
	/**
	 *设置预约费用
	 */
	public void setFeiyong(Long feiyong) {
		this.feiyong = feiyong;
	}

	/**
	 *获取学历
	 */
	public String getXueli() {
		return xueli;
	}
	/**
	 *设置学历
	 */
	public void setXueli(String xueli) {
		this.xueli = xueli;
	}

	/**
	 *获取手机号
	 */
	public String getPhone() {
		return phone;
	}

	/**
	 * 设置手机号
	 * @param phone
	 */
	public void setPhone(String phone) {
		this.phone = phone;
	}

}
