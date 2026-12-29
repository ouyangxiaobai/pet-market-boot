package com.yuanlrc.base.entity.common;

import com.yuanlrc.base.annotion.ValidateEntity;
import com.yuanlrc.base.entity.admin.BaseEntity;
import com.yuanlrc.base.entity.home.Address;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.math.BigDecimal;
import java.util.List;

/**
 * 关于我们实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_about")
@EntityListeners(AuditingEntityListener.class)
public class About extends BaseEntity{

	@ValidateEntity(required = true,errorRequiredMsg = "请填写标题")
	@Column(name = "title",nullable = false,length = 16)
	private String title;//标题

	@ValidateEntity(required = true,errorRequiredMsg = "请填写关于内容")
	@Column(name = "about_content")
	private String aboutContent;//内容

	@ValidateEntity(required = true,errorRequiredMsg = "请填写使命信息")
	@Column(name = "mission")
	private String mission;//我们的使命

	@ValidateEntity(required = true,errorRequiredMsg = "请填写我们的目标")
	@Column(name = "goals")
	private String goals;//我们的目标

	@ValidateEntity(required = true,errorRequiredMsg = "请上传图片")
	@Column(name = "picture",nullable = false)
	private String picture;//图片


	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAboutContent() {
		return aboutContent;
	}

	public void setAboutContent(String aboutContent) {
		this.aboutContent = aboutContent;
	}

	public String getMission() {
		return mission;
	}

	public void setMission(String mission) {
		this.mission = mission;
	}

	public String getGoals() {
		return goals;
	}

	public void setGoals(String goals) {
		this.goals = goals;
	}

	public String getPicture() {
		return picture;
	}

	public void setPicture(String picture) {
		this.picture = picture;
	}

	@Override
	public String toString() {
		return "About{" +
				"title='" + title + '\'' +
				", aboutContent='" + aboutContent + '\'' +
				", mission='" + mission + '\'' +
				", goals='" + goals + '\'' +
				", picture='" + picture + '\'' +
				'}';
	}
}
