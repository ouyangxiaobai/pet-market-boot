package com.yuanlrc.base.controller.common;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.admin.User;
import com.yuanlrc.base.entity.common.Blog;
import com.yuanlrc.base.entity.common.BlogCategory;
import com.yuanlrc.base.service.common.BlogCategoryService;
import com.yuanlrc.base.service.common.BlogService;
import com.yuanlrc.base.util.SessionUtil;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 新闻管理控制器
 * @author Administrator
 *
 */
@RequestMapping("/admin/blog")
@Controller
public class AdminBlogController {

	@Autowired
	private BlogService blogService;

	@Autowired
	private BlogCategoryService blogCategoryService;

	/**
	 * 分页查询新闻列表
	 * @param model
	 * @param blog
	 * @param pageBean
	 * @return
	 */
	@GetMapping("/list")
	public String list(Model model, Blog blog, PageBean<Blog> pageBean) {
		model.addAttribute("title", "新闻列表");
		model.addAttribute("pageBean", blogService.findList(blog, pageBean));
		model.addAttribute("currentTitle", blog.getTitle() == null ? "" : blog.getTitle());
		model.addAttribute("Blog", blog);

		return "/admin/blog/list";
	}

	/**
	 * 添加新闻页面
	 * @param model
	 * @return
	 */
	@GetMapping("/add")
	public String add(Model model) {
		List<BlogCategory> byStatus = blogCategoryService.findByStatus(BlogCategory.BLOG_CATEGORY_STATUS_ON);
		model.addAttribute("blogCategoryList",byStatus);
		return "/admin/blog/add";
	}

	/**
	 * 添加我的新闻操作
	 * @param blog
	 * @return
	 */
	@ResponseBody
	@PostMapping("/add")
	public Result<Boolean> add(Blog blog) {
		//用统一验证实体方法验证是否合法
		CodeMsg validate = ValidateEntityUtil.validate(blog);
		if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
			return Result.error(validate);
		}
		if(blogService.isExistTitle(blog.getTitle(),0l)){
			return Result.error(CodeMsg.ADMIN_BLOG_TITLE_EXIST_ERROR);
		}
		User loginedUser = SessionUtil.getLoginedUser();
		blog.setUser(loginedUser);
		if (blogService.save(blog) == null) {
			return Result.error(CodeMsg.ADMIN_BLOG_ADD_ERROR);
		}
		return Result.success(true);
	}

	/**
	 * 编辑新闻页面
	 * @param id
	 * @return
	 */
	@GetMapping("/edit")
	public String edit(@RequestParam(name = "id") Long id, Model model) {
		Blog blog = blogService.find(id);
		model.addAttribute("blog", blog);
		List<BlogCategory> byStatus = blogCategoryService.findByStatus(BlogCategory.BLOG_CATEGORY_STATUS_ON);
		model.addAttribute("blogCategoryList",byStatus);
		return "/admin/blog/edit";
	}

	/**
	 * 编辑新闻页面
	 * @param blog
	 * @return
	 */
	@ResponseBody
	@PostMapping("/edit")
	public Result<Boolean> edit(Blog blog) {
		//用统一验证实体方法验证是否合法
		CodeMsg validate = ValidateEntityUtil.validate(blog);
		if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
			return Result.error(validate);
		}
		if(blogService.isExistTitle(blog.getTitle(),blog.getId())){
			return Result.error(CodeMsg.ADMIN_BLOG_TITLE_EXIST_ERROR);
		}
		Blog blog1 = blogService.find(blog.getId());
		if (blog1 == null) {
			return Result.error(CodeMsg.ADMIN_BLOG_NOT_EXIST_ERROR);
		}
		BeanUtils.copyProperties(blog,blog1,"createTime","updateTime","id","user");
		if(blogService.save(blog1)==null){
			return Result.error(CodeMsg.ADMIN_BLOG_EDIT_ERROR);
		}
		return Result.success(true);
	}

	/**
	 * 新闻删除操作
	 * @param id
	 * @return
	 */
	@ResponseBody
	@PostMapping("/delete")
	public Result<Boolean> delete(@RequestParam(name = "id")Long id){
		try{
			blogService.delete(id);
		}catch (Exception e){
			return Result.error(CodeMsg.ADMIN_BLOG_DELETE_ERROR);
		}
		return Result.success(true);
	}
}
