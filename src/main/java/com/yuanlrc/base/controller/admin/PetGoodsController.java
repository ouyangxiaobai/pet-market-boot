package com.yuanlrc.base.controller.admin;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.common.PetCategory;
import com.yuanlrc.base.entity.common.PetGoods;
import com.yuanlrc.base.service.admin.OperaterLogService;
import com.yuanlrc.base.service.admin.PetCategoryService;
import com.yuanlrc.base.service.admin.PetGoodsService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * 商品管理控制器
 * @author Administrator
 *
 */
@RequestMapping("/admin/pet_goods")
@Controller
public class PetGoodsController {

	@Autowired
	private PetGoodsService petGoodsService;

	@Autowired
	private PetCategoryService petCategoryService;
	
	@Autowired
	private OperaterLogService operaterLogService;
	
	/**
	 * 商品列表展示页面
	 * @param model
	 * @return
	 */
	@RequestMapping(value="/list")
	public String list(Model model, PetGoods petGoods, PageBean<PetGoods> pageBean){
		petGoods.setStatus(PetGoods.PET_GOODS_STATUS_UNABLE);
		model.addAttribute("title", "商品列表");
		model.addAttribute("name", petGoods.getName());
		model.addAttribute("pageBean", petGoodsService.findList(petGoods, pageBean));
		return "admin/pet_goods/list";
	}
	
	/**
	 * 商品添加页面
	 * @param model
	 * @return
	 */
	@RequestMapping(value="/add",method=RequestMethod.GET)
	public String add(Model model){
		//查询出所有的宠物分类 放到model里
		model.addAttribute("petCategoryList",petCategoryService.findByStatus(PetCategory.CATEGORY_STATUS_ENABLE));
		return "admin/pet_goods/add";
	}
	
	/**
	 * 商品添加提交表单处理
	 * @param petGoods
	 * @return
	 */
	@RequestMapping(value="/add",method=RequestMethod.POST)
	@ResponseBody
	public Result<Boolean> add(PetGoods petGoods){
		if(petGoods == null){
			Result.error(CodeMsg.ADMIN_PET_GOODS_ERROR);
		}
		//用统一验证实体方法验证是否合法
		CodeMsg validate = ValidateEntityUtil.validate(petGoods);
		if(validate.getCode() != CodeMsg.SUCCESS.getCode()){
			return Result.error(validate);
		}
		if(petGoodsService.isExistName(petGoods.getName(), 0l)){
			return Result.error(CodeMsg.ADMIN_PET_GOODS_NAME_EXIST_ERROR);
		}
		//表示验证都通过，开始添加数据库
		if(petGoodsService.save(petGoods) == null){
			Result.error(CodeMsg.ADMIN_PET_GOODS_ADD_ERROR);
		}
		petCategoryService.updateAddCount(petGoods.getPetCategory().getId());
		//数据库添加操作成功,记录日志
		operaterLogService.add("添加商品信息【" + petGoods.getName() + "】");
		return Result.success(true);
	}
	
	/**
	 * 商品编辑页面
	 * @param model
	 * @param id
	 * @return
	 */
	@RequestMapping(value="/edit",method=RequestMethod.GET)
	public String edit(Model model,@RequestParam(name="id",required=true)Long id){
		model.addAttribute("title","编辑商品");
		model.addAttribute("petGoods",petGoodsService.find(id));
		//查询出所有的宠物分类 放到model里
		model.addAttribute("petCategoryList",petCategoryService.findByStatus(PetCategory.CATEGORY_STATUS_ENABLE));
		return "admin/pet_goods/edit";
	}
	
	/**
	 * 商品编辑页面表单提交处理
	 * @param petGoods
	 * @return
	 */
	@RequestMapping(value="/edit",method=RequestMethod.POST)
	@ResponseBody
	public Result<Boolean> edit(PetGoods petGoods,@RequestParam(name = "cid")Long cid){
		if(petGoods == null){//
			Result.error(CodeMsg.ADMIN_PET_GOODS_ERROR);
		}
		if(petGoods.getId() == null){
			Result.error(CodeMsg.ADMIN_PET_GOODS_ID_ERROR);
		}
		//用统一验证实体方法验证是否合法
		CodeMsg validate = ValidateEntityUtil.validate(petGoods);
		if(validate.getCode() != CodeMsg.SUCCESS.getCode()){
			return Result.error(validate);
		}
		if(petGoodsService.isExistName(petGoods.getName(), petGoods.getId())){
			return Result.error(CodeMsg.ADMIN_PET_GOODS_NAME_EXIST_ERROR);
		}
		if(!cid.equals(petGoods.getPetCategory().getId())){
			petCategoryService.updateReduceCount(cid);
			petCategoryService.updateAddCount(petGoods.getPetCategory().getId());
		}

		//到这说明一切符合条件，进行数据库保存
		PetGoods petGoods1 = petGoodsService.find(petGoods.getId());
		//讲提交的用户信息指定字段复制到已存在的user对象中,该方法会覆盖新字段内容
		BeanUtils.copyProperties(petGoods, petGoods1, "id","createTime","updateTime");
		if(petGoodsService.save(petGoods1) == null){
			return Result.error(CodeMsg.ADMIN_PET_GOODS_EDIT_ERROR);
		}
		operaterLogService.add("编辑商品：" + petGoods.getName());
		return Result.success(true);
	}
	
	/**
	 * 删除商品信息
	 * @param id
	 * @return
	 */
	@RequestMapping(value="/delete",method=RequestMethod.POST)
	@ResponseBody
	public Result<Boolean> delete(@RequestParam(name="id",required=true)Long id){
		try {
			petGoodsService.delete(id);
		} catch (Exception e) {
			return Result.error(CodeMsg.ADMIN_PET_GOODS_DELETE_ERROR);
		}
		//数据库添加操作成功,记录日志
		operaterLogService.add("删除商品信息，商品ID【" + id + "】");
		return Result.success(true);
	}
}
