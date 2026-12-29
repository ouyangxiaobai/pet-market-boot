package com.yuanlrc.base.entity.common;

import com.yuanlrc.base.annotion.ValidateEntity;
import com.yuanlrc.base.entity.admin.BaseEntity;
import com.yuanlrc.base.entity.admin.User;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 新闻实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_blog")
@EntityListeners(AuditingEntityListener.class)
public class Blog extends BaseEntity{
	public static int BLOG_STATUS_ON = 0;//正常
	public static int BLOG_STATUS_OFF = 1;//禁用

	@ValidateEntity(required = true,errorRequiredMsg = "请填写标题")
	@Column(name = "title",nullable = false,length = 255)
	private String title;//标题


	@ValidateEntity(required = true,errorRequiredMsg = "请上传封面图")
	@Column(name = "picture",nullable = false,length = 255)
	private String picture;//图片

	@Lob
	@ValidateEntity(required = true,errorRequiredMsg = "请填写内容",minLength = 20,maxLength = 2000,errorMinLengthMsg = "新闻内容至少有20文字",errorMaxLengthMsg = "新闻内容最多2000文字")
	@Column(name = "content")
	private String content; //内容

	@ManyToOne
	@JoinColumn(name = "user_id")
	private User user;//发布用户

	@ManyToOne
	@JoinColumn(name = "blog_category_id")
	private BlogCategory blogCategory;//新闻分类

	@Column(name = "summary")
	private String summary;//总结

	@Column(name = "status",length = 2,nullable = false)
	private int status=BLOG_STATUS_ON;//状态

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getPicture() {
		return picture;
	}

	public void setPicture(String picture) {
		this.picture = picture;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public BlogCategory getBlogCategory() {
		return blogCategory;
	}

	public void setBlogCategory(BlogCategory blogCategory) {
		this.blogCategory = blogCategory;
	}

	public String getSummary() {
		return summary;
	}

	public void setSummary(String summary) {
		this.summary = summary;
	}

	@Override
	public String toString() {
		return "Blog{" +
				"title='" + title + '\'' +
				", picture='" + picture + '\'' +
				", content='" + content + '\'' +
				", user=" + user +
				", blogCategory=" + blogCategory +
				", summary='" + summary + '\'' +
				'}';
	}
}
