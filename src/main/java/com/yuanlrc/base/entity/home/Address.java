package com.yuanlrc.base.entity.home;

import com.yuanlrc.base.annotion.ValidateEntity;
import com.yuanlrc.base.entity.admin.BaseEntity;
import com.yuanlrc.base.entity.common.Account;
import com.yuanlrc.base.entity.common.PetGoods;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * 收货地址实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_address")
@EntityListeners(AuditingEntityListener.class)
public class Address extends BaseEntity{


	private static final long serialVersionUID = 1L;

	@ManyToOne
	@JoinColumn(name="account_id")
	private Account account;//用户

	@ValidateEntity(required = true,errorRequiredMsg = "请填写收货人姓名")
	@Column(name = "name",nullable = false,length = 12)
	private String name; //收货人姓名

	@ValidateEntity(required = true,errorRequiredMsg = "请填写收货地址")
	@Column(name = "addres",nullable = false,length = 50)
	private String addres;//收货地址

	@ValidateEntity(required = true,errorRequiredMsg = "请填写手机号码")
	@Column(name = "phone",nullable = false,length = 12)
	private String phone;//手机号码


	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddres() {
		return addres;
	}

	public void setAddres(String addres) {
		this.addres = addres;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	@Override
	public String toString() {
		return "Address{" +
				"account=" + account +
				", name='" + name + '\'' +
				", addres='" + addres + '\'' +
				", phone='" + phone + '\'' +
				'}';
	}
}
