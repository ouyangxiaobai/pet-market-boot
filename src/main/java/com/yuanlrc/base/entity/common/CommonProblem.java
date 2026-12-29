package com.yuanlrc.base.entity.common;

import com.yuanlrc.base.annotion.ValidateEntity;
import com.yuanlrc.base.entity.admin.BaseEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;

/**
 * 常见问题实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_problem")
@EntityListeners(AuditingEntityListener.class)
public class CommonProblem extends BaseEntity{

	@ValidateEntity(required = true,errorRequiredMsg = "请填写问题标题")
	@Column(name = "title",nullable = false,length = 32)
	private String title;//问题标题

	@ValidateEntity(required = true,errorRequiredMsg = "请填写问题答案")
	@Column(name = "answer",nullable = false,length = 255)
	private String answer;//问题答案

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getAnswer() {
		return answer;
	}

	public void setAnswer(String answer) {
		this.answer = answer;
	}

	@Override
	public String toString() {
		return "CommonProblem{" +
				"title='" + title + '\'' +
				", answer='" + answer + '\'' +
				'}';
	}
}
