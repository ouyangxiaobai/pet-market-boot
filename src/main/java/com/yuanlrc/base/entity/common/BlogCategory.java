package com.yuanlrc.base.entity.common;

import com.yuanlrc.base.annotion.ValidateEntity;
import com.yuanlrc.base.entity.admin.BaseEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;

/**
 * 新闻分类实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_blog_category")
@EntityListeners(AuditingEntityListener.class)
public class BlogCategory extends BaseEntity{
	public static int BLOG_CATEGORY_STATUS_ON = 0;//正常
	public static int BLOG_CATEGORY_STATUS_OFF = 0;//禁用

	@ValidateEntity(required = true,errorRequiredMsg = "请填写新闻分类名称")
	@Column(name = "name",nullable = false,length = 10)
	private String name;//名称

	@Column(name = "status",length = 2)
	private int status=BLOG_CATEGORY_STATUS_ON;//状态

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "BlogCategory{" +
				"name='" + name + '\'' +
				", status=" + status +
				'}';
	}
}
