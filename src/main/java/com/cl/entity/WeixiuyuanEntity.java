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
 * 维修员
 * 数据库通用操作实体类（普通增删改查）
 * @author 
 * @email
 */
@TableName("weixiuyuan")
public class WeixiuyuanEntity<T> implements Serializable {
	private static final long serialVersionUID = 1L;


	public WeixiuyuanEntity() {
		
	}
	
	public WeixiuyuanEntity(T t) {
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
	 * 密码
	 */
					
	private String mima;
	
	/**
	 * 维修技能
	 */
					
	private String weixiujineng;
	
	/**
	 * 维修员手机
	 */
					
	private String weixiuyuanshouji;
	
	/**
	 * 维修员姓名
	 */
					
	private String weixiuyuanxingming;
	
	/**
	 * 身份证
	 */
					
	private String shenfenzheng;

	/**
	* 性别
	*/
	private String sex;

	/**
	 * 年龄
	 */
	private Long age;

	/**
	 * 技能证书
	 */
	private String jinengzhengshu;

	/**
	 * 从业时间
	 */
	private Long cysj;

	/**
	 * 工作经历
	 */
	private String gongzuojingli;

	/**
	 * 学历
	 */
	private String xueli;

	/**
	 * 头像
	 */
					
	private String touxiang;
	
	/**
	 * 是否审核
	 */
					
	private String sfsh;
	
	/**
	 * 回复内容
	 */
					
	private String shhf;
	
	/**
	 * 余额
	 */
					
	private Double money;

	/**
	 * 是否禁用
	 */

	private Long disabled;
	
	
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
	 * 设置：密码
	 */
	public void setMima(String mima) {
		this.mima = mima;
	}
	/**
	 * 获取：密码
	 */
	public String getMima() {
		return mima;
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
	 * 设置：维修员手机
	 */
	public void setWeixiuyuanshouji(String weixiuyuanshouji) {
		this.weixiuyuanshouji = weixiuyuanshouji;
	}
	/**
	 * 获取：维修员手机
	 */
	public String getWeixiuyuanshouji() {
		return weixiuyuanshouji;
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
	 * 设置：身份证
	 */
	public void setShenfenzheng(String shenfenzheng) {
		this.shenfenzheng = shenfenzheng;
	}
	/**
	 * 获取：身份证
	 */
	public String getShenfenzheng() {
		return shenfenzheng;
	}
	/**
	 * 设置：头像
	 */
	public void setTouxiang(String touxiang) {
		this.touxiang = touxiang;
	}
	/**
	 * 获取：头像
	 */
	public String getTouxiang() {
		return touxiang;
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
	/**
	 * 设置：余额
	 */
	public void setMoney(Double money) {
		this.money = money;
	}
	/**
	 * 获取：余额
	 */
	public Double getMoney() {
		return money;
	}
	/**
	 * 设置：是否禁用
	 */
	public void setDisabled(Long disabled) {
		this.disabled = disabled;
	}
	/**
	 * 获取：是否禁用
	 */
	public Long getDisabled() {
		return disabled;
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
	 *获取从业时间
	 */
	public Long getCysj() {
		return cysj;
	}

	/**
	 *设置从业时间
	 */
	public void setCysj(Long cysj) {
		this.cysj = cysj;
	}

	/**
	 *获取工作经历
	 */
	public String getGongzuojingli() {
		return gongzuojingli;
	}

	/**
	 *设置工作经历
	 */
	public void setGongzuojingli(String gongzuojingli) {
		this.gongzuojingli = gongzuojingli;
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
}
