package com.yuanlrc.base.controller.common;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.common.About;
import com.yuanlrc.base.entity.common.BlogCategory;
import com.yuanlrc.base.entity.common.Team;
import com.yuanlrc.base.service.common.AboutService;
import com.yuanlrc.base.service.common.BlogCategoryService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 新闻分类管理控制器
 * @author Administrator
 *
 */
@RequestMapping("/admin/blog_category")
@Controller
public class BlogCategoryController {

	@Autowired
	private BlogCategoryService blogCategoryService;

	/**
	 * 分页查询新闻分类列表
	 * @param model
	 * @param blogCategory
	 * @param pageBean
	 * @return
	 */
	@GetMapping("/list")
	public String list(Model model, BlogCategory blogCategory, PageBean<BlogCategory> pageBean) {
		model.addAttribute("title", "新闻分类列表");
		model.addAttribute("pageBean", blogCategoryService.findList(blogCategory, pageBean));
		model.addAttribute("name", blogCategory.getName() == null ? "" : blogCategory.getName());
		model.addAttribute("blogCategory", blogCategory);
		return "/admin/blog_category/list";
	}

	/**
	 * 添加新闻分类页面
	 * @param model
	 * @return
	 */
	@GetMapping("/add")
	public String add(Model model) {
		return "/admin/blog_category/add";
	}

	/**
	 * 添加我的新闻分类
	 * @param blogCategory
	 * @return
	 */
	@ResponseBody
	@PostMapping("/add")
	public Result<Boolean> add(BlogCategory blogCategory) {
		//用统一验证实体方法验证是否合法
		CodeMsg validate = ValidateEntityUtil.validate(blogCategory);
		if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
			return Result.error(validate);
		}
		if(blogCategoryService.isExistName(blogCategory.getName(), 0l)){
			return Result.error(CodeMsg.ADMIN_BLOG_CATEGORY_NAME_EXIST_ERROR);
		}
		if (blogCategoryService.save(blogCategory) == null) {
			return Result.error(CodeMsg.ADMIN_BLOG_CATEGORY_ADD_ERROR);
		}
		return Result.success(true);
	}

	/**
	 * 编辑新闻分类页面
	 * @param id
	 * @return
	 */
	@GetMapping("/edit")
	public String edit(@RequestParam(name = "id") Long id, Model model) {
		BlogCategory blogCategory = blogCategoryService.find(id);
		model.addAttribute("blogCategory", blogCategory);
		return "/admin/blog_category/edit";
	}

	/**
	 * 编辑新闻分类页面
	 * @param blogCategory
	 * @return
	 */
	@ResponseBody
	@PostMapping("/edit")
	public Result<Boolean> edit(BlogCategory blogCategory) {
		//用统一验证实体方法验证是否合法
		CodeMsg validate = ValidateEntityUtil.validate(blogCategory);
		if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
			return Result.error(validate);
		}
		if(blogCategoryService.isExistName(blogCategory.getName(), blogCategory.getId())){
			return Result.error(CodeMsg.ADMIN_BLOG_CATEGORY_NAME_EXIST_ERROR);
		}
		BlogCategory blogCategory1 = blogCategoryService.find(blogCategory.getId());
		if (blogCategory1 == null) {
			return Result.error(CodeMsg.ADMIN_BLOG_CATEGORY_NOT_EXIST_ERROR);
		}
		BeanUtils.copyProperties(blogCategory,blogCategory1,"createTime","updateTime","id");
		if(blogCategoryService.save(blogCategory1)==null){
			return Result.error(CodeMsg.ADMIN_BLOG_CATEGORY_EDIT_ERROR);
		}
		return Result.success(true);
	}

	/**
	 * 新闻分类删除操作
	 * @param id
	 * @return
	 */
	@ResponseBody
	@PostMapping("/delete")
	public Result<Boolean> deleteBlogCategory(@RequestParam(name = "id")Long id){
		try{
			blogCategoryService.delete(id);
		}catch (Exception e){
			return Result.error(CodeMsg.ADMIN_BLOG_CATEGORY_DELETE_ERROR);
		}
		return Result.success(true);
	}
}
