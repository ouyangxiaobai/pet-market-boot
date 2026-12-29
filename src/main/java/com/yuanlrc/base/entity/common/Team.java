package com.yuanlrc.base.entity.common;

import com.yuanlrc.base.annotion.ValidateEntity;
import com.yuanlrc.base.entity.admin.BaseEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;

/**
 * 我们的团队实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_team")
@EntityListeners(AuditingEntityListener.class)
public class Team extends BaseEntity{

	@ValidateEntity(required = true,errorRequiredMsg = "请填写姓名")
	@Column(name = "name",nullable = false,length = 16)
	private String name;//姓名

	@ValidateEntity(required = true,errorRequiredMsg = "请上传头像")
	@Column(name = "head_portrait")
	private String headPortrait;//头像

	@ValidateEntity(required = true,errorRequiredMsg = "请填写内容")
	@Column(name = "content")
	private String content;//内容


	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getHeadPortrait() {
		return headPortrait;
	}

	public void setHeadPortrait(String headPortrait) {
		this.headPortrait = headPortrait;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	@Override
	public String toString() {
		return "Team{" +
				"name='" + name + '\'' +
				", headPortrait='" + headPortrait + '\'' +
				", content='" + content + '\'' +
				'}';
	}
}
