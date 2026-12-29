package com.yuanlrc.base.controller.common;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.common.GoodsPackage;
import com.yuanlrc.base.entity.common.PetGoods;
import com.yuanlrc.base.service.admin.PetGoodsService;
import com.yuanlrc.base.service.common.GoodsPackageService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * 商品套餐管理控制器
 * @author Administrator
 *
 */
@RequestMapping("/admin/goods_package")
@Controller
public class GoodsPackageController {

	@Autowired
	private GoodsPackageService goodsPackageService;

	@Autowired
	private PetGoodsService petGoodsService;
	/**
	 * 商品套餐列表展示页面
	 * @param model
	 * @return
	 */
	@RequestMapping(value="/list")
	public String list(Model model, GoodsPackage goodsPackage, PageBean<GoodsPackage> pageBean){
		model.addAttribute("title", "商品套餐列表");
		model.addAttribute("currentTitle", goodsPackage.getTitle());
		model.addAttribute("pageBean", goodsPackageService.findList(goodsPackage, pageBean));
		return "admin/goods_package/list";
	}

	/**
	 * 添加套餐页面
	 * @param model
	 * @return
	 */
	@GetMapping("/add")
	public String add(Model model){
		model.addAttribute("goodsList",petGoodsService.findByStatus(PetGoods.PET_GOODS_STATUS_ENABLE));
		return "admin/goods_package/add";
	}

	/**
	 * 添加商品套餐操作
	 * @param goodsPackage
	 * @return
	 */
	@ResponseBody
	@PostMapping("/add")
	public Result<Boolean> add(GoodsPackage goodsPackage){
		//用统一验证实体方法验证是否合法
		CodeMsg validate = ValidateEntityUtil.validate(goodsPackage);
		if(validate.getCode() != CodeMsg.SUCCESS.getCode()){
			return Result.error(validate);
		}
		//用前端填写的金额 和 0 去比较 如果小于或者等于0 那说明是非法数据 填写错误
		if(goodsPackage.getMoney().compareTo(BigDecimal.ZERO)==-1){
			return Result.error(CodeMsg.ADMIN_GOODS_PACKAGE_MONEY_ERROR);
		}
		if(goodsPackage.getGoods().size()<=0){
			return  Result.error(CodeMsg.ADMIN_GOODS_PACKAGE_GOODS_LIST_ERROR);
		}
		if(goodsPackageService.findByTitle(goodsPackage.getTitle())!=null){
			return Result.error(CodeMsg.ADMIN_GOODS_PACKAGE_TITLE_EXIST_ERROR);
		}
		List<PetGoods> goods = goodsPackage.getGoods();
		for(PetGoods g : goods){
			if(g.getStock()-1<0){
				return Result.error(CodeMsg.ADMIN_GOODS_PACKAGE_GOODS_STOCK_ERROR);
			}
		}
		if(goodsPackageService.save(goodsPackage)==null){
			return Result.error(CodeMsg.ADMIN_GOODS_PACKAGE_ADD_ERROR);
		}
		return Result.success(true);
	}

	/**
	 * 编辑套餐页面
	 * @param model
	 * @return
	 */
	@GetMapping("/edit")
	public String edit(Model model, @RequestParam(name = "id")Long id){
		GoodsPackage goodsPackage = goodsPackageService.find(id);
		model.addAttribute("goodsPackage",goodsPackage);
		model.addAttribute("goodsList",petGoodsService.findByStatus(PetGoods.PET_GOODS_STATUS_ENABLE));
		model.addAttribute("currentGoods",goodsPackage.getGoods());
		return "admin/goods_package/edit";
	}
	/**
	 * 编辑商品套餐操作
	 * @param goodsPackage
	 * @return
	 */
	@ResponseBody
	@PostMapping("/edit")
	public Result<Boolean> edit(GoodsPackage goodsPackage){
		//用统一验证实体方法验证是否合法
		CodeMsg validate = ValidateEntityUtil.validate(goodsPackage);
		if(validate.getCode() != CodeMsg.SUCCESS.getCode()){
			return Result.error(validate);
		}
		if(goodsPackage.getMoney().compareTo(BigDecimal.ZERO)==-1){
			return Result.error(CodeMsg.ADMIN_GOODS_PACKAGE_MONEY_ERROR);
		}
		if(goodsPackage.getGoods().size()<=0){
			return  Result.error(CodeMsg.ADMIN_GOODS_PACKAGE_GOODS_LIST_ERROR);
		}
		List<PetGoods> goods = goodsPackage.getGoods();
		for(PetGoods g : goods){
			if(g.getStock()-1<0){
				return Result.error(CodeMsg.ADMIN_GOODS_PACKAGE_GOODS_STOCK_ERROR);
			}
		}
		Long id = goodsPackage.getId();
		GoodsPackage byTitle = goodsPackageService.findByTitle(goodsPackage.getTitle());
		if(byTitle!=null){
			if(!byTitle.getId().equals(id)){
				return Result.error(CodeMsg.ADMIN_GOODS_PACKAGE_TITLE_EXIST_ERROR);
			}
		}
		GoodsPackage goodsPackage1 = goodsPackageService.find(id);
		if(goodsPackage1==null){
			return Result.error(CodeMsg.ADMIN_GOODS_PACKAGE_NOT_EXIST_ERROR);
		}
		BeanUtils.copyProperties(goodsPackage,goodsPackage1,"createTime","updateTime","id");
		if(goodsPackageService.save(goodsPackage1)==null){
			return Result.error(CodeMsg.ADMIN_GOODS_PACKAGE_ADD_ERROR);
		}
		return Result.success(true);
	}

	/**
	 * 根据id删除商品套餐
	 * @param id
	 * @return
	 */
	@ResponseBody
	@PostMapping("/delete")
	public Result<Boolean> delete(@RequestParam("id")Long id ){
		try {
			goodsPackageService.delete(id);
			return Result.success(true);
		}catch (Exception e){
			return Result.error(CodeMsg.ADMIN_GOODS_PACKAGE_DELETE_ERROR);
		}
	}

	/**
	 * 查看商品
	 * @param pid
	 * @param model
	 * @return
	 */
	@GetMapping("/getPackageGoods")
	public String getPackageGoods(@RequestParam(name = "pid")Long pid,Model model){
		GoodsPackage goodsPackage = goodsPackageService.find(pid);
		model.addAttribute("goodsList",goodsPackage.getGoods());
		return "/admin/goods_package/get_goods";
	}
}
