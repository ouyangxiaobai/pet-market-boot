package com.yuanlrc.base.entity.common;

import com.yuanlrc.base.annotion.ValidateEntity;
import com.yuanlrc.base.entity.admin.BaseEntity;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.math.BigDecimal;

/**
 * 商品实体类
 * @author Administrator
 *
 */
@Entity
@Table(name="ylrc_pet_goods")
@EntityListeners(AuditingEntityListener.class)
public class PetGoods extends BaseEntity{


	private static final long serialVersionUID = 1L;

	public static final int PET_GOODS_STATUS_ENABLE = 1;//状态正常可用
	public static final int PET_GOODS_STATUS_UNABLE = 0;//状态不可用

	@ValidateEntity(required = true,errorRequiredMsg = "商品名称不能为空")
	@Column(name = "name",length = 32,nullable = false)
	private String name;//商品名称

	@ValidateEntity(required = true,errorRequiredMsg = "商品价格不能为空")
	@Column(name = "price",length = 5,nullable = false)
	private BigDecimal price=BigDecimal.ZERO;//商品价格

	@Column(name = "rate",length = 5,nullable = false)
	private BigDecimal rate=BigDecimal.ZERO;//评分

	@ValidateEntity(required = true,errorRequiredMsg = "请填写商品描述")
	@Column(name = "describes",nullable = false)
	private String describes;//描述


	@ManyToOne
	@JoinColumn(name="pet_category_id")
	private PetCategory petCategory; //商品分类

	@Column(name = "weight")
	private String weight;//重量

	@Column(name = "goods_size")
	private String goodsSize;//长度

	@ValidateEntity(required = true,errorRequiredMsg = "请上传封面图")
	@Column(name = "cover_picture",length = 32,nullable = false)
	private String coverPicture;//封面图

	@Lob
	@ValidateEntity(required = true,errorRequiredMsg = "请填写商品详情",minLength = 30,maxLength = 2000,errorMinLengthMsg = "商品详情至少30个文字",errorMaxLengthMsg = "商品详情最多2000个文字")
	@Column(name = "details",nullable = false)
	private String details;//商品详情

	@Column(name = "additional_detail")
	private String additionalDetail;//附加信息

	@Column(name = "status",nullable = false,length = 2)
	private int status=PET_GOODS_STATUS_ENABLE;//状态

	@Column(name = "stock",nullable = false,length = 5)
	private int stock=0;//库存

	@Column(name = "deal")
	private int deal=0;//成交

	@ValidateEntity(required = true,errorRequiredMsg = "请上传图片")
	@Column(name = "image",nullable = false,length = 255)
	private String images;//图片

	@Column(name = "view")
	private int view=0;//浏览量


	@Transient
	private int minPrice; //最小金额

	@Transient
	private int maxPrice;//最大金额

	//加上这个注解意思是 不自动创建字段了
	@Transient
	private String categoryIds;//分类ids

	public String getCategoryIds() {
		return categoryIds;
	}

	public void setCategoryIds(String categoryIds) {
		this.categoryIds = categoryIds;
	}

	public int getMinPrice() {
		return minPrice;
	}

	public void setMinPrice(int minPrice) {
		this.minPrice = minPrice;
	}

	public int getMaxPrice() {
		return maxPrice;
	}

	public void setMaxPrice(int maxPrice) {
		this.maxPrice = maxPrice;
	}

	public int getView() {
		return view;
	}

	public void setView(int view) {
		this.view = view;
	}

	public int getDeal() {
		return deal;
	}

	public void setDeal(int deal) {
		this.deal = deal;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public BigDecimal getRate() {
		return rate;
	}

	public void setRate(BigDecimal rate) {
		this.rate = rate;
	}



	public PetCategory getPetCategory() {
		return petCategory;
	}

	public void setPetCategory(PetCategory petCategory) {
		this.petCategory = petCategory;
	}

	public String getWeight() {
		return weight;
	}

	public void setWeight(String weight) {
		this.weight = weight;
	}


	public String getCoverPicture() {
		return coverPicture;
	}

	public void setCoverPicture(String coverPicture) {
		this.coverPicture = coverPicture;
	}



	public String getAdditionalDetail() {
		return additionalDetail;
	}

	public void setAdditionalDetail(String additionalDetail) {
		this.additionalDetail = additionalDetail;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public String getImages() {
		return images;
	}

	public void setImages(String images) {
		this.images = images;
	}

	public String getDescribes() {
		return describes;
	}

	public void setDescribes(String describes) {
		this.describes = describes;
	}

	public String getGoodsSize() {
		return goodsSize;
	}

	public void setGoodsSize(String goodsSize) {
		this.goodsSize = goodsSize;
	}

	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	@Override
	public String toString() {
		return "PetGoods{" +
				"name='" + name + '\'' +
				", price=" + price +
				", rate=" + rate +
				", describes='" + describes + '\'' +
				", petCategory=" + petCategory +
				", weight='" + weight + '\'' +
				", goodsSize='" + goodsSize + '\'' +
				", coverPicture='" + coverPicture + '\'' +
				", details='" + details + '\'' +
				", additionalDetail='" + additionalDetail + '\'' +
				", status=" + status +
				", stock=" + stock +
				", images='" + images + '\'' +
				'}';
	}
}
