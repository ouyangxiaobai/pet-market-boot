package com.yuanlrc.base.entity.common;

import com.yuanlrc.base.annotion.ValidateEntity;
import com.yuanlrc.base.entity.admin.BaseEntity;
import com.yuanlrc.base.entity.admin.Role;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 宠物类型实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_pet_category")
@EntityListeners(AuditingEntityListener.class)
public class PetCategory extends BaseEntity{


	private static final long serialVersionUID = 1L;

	public static final int CATEGORY_STATUS_ENABLE = 1;//分类状态正常可用
	public static final int CATEGORY_STATUS_UNABLE = 0;//分类状态不可用
	@ValidateEntity(required = true,errorRequiredMsg = "分类名称不能为空")
	@Column(name = "name",length = 6,nullable = false)
	private String name;//分类名称

	@Column(name = "status",nullable = false,length = 3)
	private int status=CATEGORY_STATUS_ENABLE;//状态

	@Column(name="bind_count")
	private int bindCount=0;//总数量

	public int getBindCount() {
		return bindCount;
	}

	public void setBindCount(int bindCount) {
		this.bindCount = bindCount;
	}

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
		return "PetCategory{" +
				"name='" + name + '\'' +
				", status=" + status +
				'}';
	}
}
