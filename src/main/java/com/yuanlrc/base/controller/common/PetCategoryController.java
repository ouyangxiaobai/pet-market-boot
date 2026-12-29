package com.yuanlrc.base.controller.common;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.Menu;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.entity.common.PetCategory;
import com.yuanlrc.base.service.admin.MenuService;
import com.yuanlrc.base.service.admin.OperaterLogService;
import com.yuanlrc.base.service.admin.PetCategoryService;
import com.yuanlrc.base.util.MenuUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.List;

/**
 * 宠物分类管理控制器
 * @author Administrator
 *
 */
@RequestMapping("/admin/pet_category")
@Controller
public class PetCategoryController {

	@Autowired
	private PetCategoryService petCategoryService;
	
	@Autowired
	private OperaterLogService operaterLogService;
	
	/**
	 * 宠物分类列表展示页面
	 * @param model
	 * @return
	 */
	@RequestMapping(value="/list")
	public String list(Model model, PetCategory petCategory, PageBean<PetCategory> pageBean){
		model.addAttribute("title", "宠物分类列表");
		model.addAttribute("name", petCategory.getName());
		model.addAttribute("pageBean", petCategoryService.findList(petCategory, pageBean));
		return "admin/pet_category/list";
	}
	
	/**
	 * 宠物分类添加页面
	 * @param model
	 * @return
	 */
	@RequestMapping(value="/add",method=RequestMethod.GET)
	public String add(Model model){
		return "admin/pet_category/add";
	}
	
	/**
	 * 宠物分类添加提交表单处理
	 * @param petCategory
	 * @return
	 */
	@RequestMapping(value="/add",method=RequestMethod.POST)
	@ResponseBody
	public Result<Boolean> add(PetCategory petCategory){
		if(petCategory == null){
			Result.error(CodeMsg.ADMIN_PET_CATEGORY_ERROR);
		}
		//用统一验证实体方法验证是否合法
		CodeMsg validate = ValidateEntityUtil.validate(petCategory);
		if(validate.getCode() != CodeMsg.SUCCESS.getCode()){
			return Result.error(validate);
		}
		if(petCategoryService.isExistName(petCategory.getName(), 0l)){
			return Result.error(CodeMsg.ADMIN_PET_CATEGORY_NAME_EXIST_ERROR);
		}
		//表示验证都通过，开始添加数据库
		if(petCategoryService.save(petCategory) == null){
			Result.error(CodeMsg.ADMIN_PET_CATEGORY_ADD_ERROR);
		}
		//数据库添加操作成功,记录日志
		operaterLogService.add("添加分类信息【" + petCategory.getName() + "】");
		return Result.success(true);
	}
	
	/**
	 * 宠物分类编辑页面
	 * @param model
	 * @param id
	 * @return
	 */
	@RequestMapping(value="/edit",method=RequestMethod.GET)
	public String edit(Model model,@RequestParam(name="id",required=true)Long id){
		model.addAttribute("title","编辑宠物分类");
		model.addAttribute("petCategory",petCategoryService.find(id));
		return "admin/pet_category/edit";
	}
	
	/**
	 * 宠物分类编辑页面表单提交处理
	 * @param petCategory
	 * @return
	 */
	@RequestMapping(value="/edit",method=RequestMethod.POST)
	@ResponseBody
	public Result<Boolean> edit(PetCategory petCategory){
		if(petCategory == null){//
			Result.error(CodeMsg.ADMIN_PET_CATEGORY_ERROR);
		}
		if(petCategory.getId() == null){
			Result.error(CodeMsg.ADMIN_PET_CATEGORY_ID_ERROR);
		}
		//用统一验证实体方法验证是否合法
		CodeMsg validate = ValidateEntityUtil.validate(petCategory);
		if(validate.getCode() != CodeMsg.SUCCESS.getCode()){
			return Result.error(validate);
		}
		if(petCategoryService.isExistName(petCategory.getName(), petCategory.getId())){
			return Result.error(CodeMsg.ADMIN_PET_CATEGORY_NAME_EXIST_ERROR);
		}

		//到这说明一切符合条件，进行数据库保存
		PetCategory petCategory1 = petCategoryService.find(petCategory.getId());
		//讲提交的用户信息指定字段复制到已存在的user对象中,该方法会覆盖新字段内容
		BeanUtils.copyProperties(petCategory, petCategory1, "id","createTime","updateTime");
		if(petCategoryService.save(petCategory1) == null){
			return Result.error(CodeMsg.ADMIN_PET_CATEGORY_EDIT_ERROR);
		}
		operaterLogService.add("编辑宠物分类：" + petCategory.getName());
		return Result.success(true);
	}
	
	/**
	 * 删除宠物分类信息
	 * @param id
	 * @return
	 */
	@RequestMapping(value="/delete",method=RequestMethod.POST)
	@ResponseBody
	public Result<Boolean> delete(@RequestParam(name="id",required=true)Long id){
		try {
			petCategoryService.delete(id);
		} catch (Exception e) {
			return Result.error(CodeMsg.ADMIN_PET_CATEGORY_DELETE_ERROR);
		}
		//数据库添加操作成功,记录日志
		operaterLogService.add("删除宠物分类信息，宠物分类ID【" + id + "】");
		return Result.success(true);
	}
}
