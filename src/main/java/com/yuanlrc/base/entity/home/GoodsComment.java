package com.yuanlrc.base.entity.home;

import com.yuanlrc.base.entity.admin.BaseEntity;
import com.yuanlrc.base.entity.common.Account;
import com.yuanlrc.base.entity.common.PetGoods;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;

/**
 * 商品评论实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_goods_comment")
@EntityListeners(AuditingEntityListener.class)
public class GoodsComment extends BaseEntity{


	private static final long serialVersionUID = 1L;

	@ManyToOne
	@JoinColumn(name="account_id")
	private Account account;//用户


	@Column(name = "score",nullable = false,length = 2)
	private int score;//评分

	@ManyToOne
	@JoinColumn(name="pet_goods_id")
	private PetGoods petGoods;//商品

	@Column(name = "content",length = 255)
	private String content;//内容

	public Account getAccount() {
		return account;
	}

	public void setAccount(Account account) {
		this.account = account;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public PetGoods getPetGoods() {
		return petGoods;
	}

	public void setPetGoods(PetGoods petGoods) {
		this.petGoods = petGoods;
	}

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	@Override
	public String toString() {
		return "GoodsComment{" +
				"account=" + account +
				", score=" + score +
				", petGoods=" + petGoods +
				", content='" + content + '\'' +
				'}';
	}
}
