package com.yuanlrc.base.controller.common;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.common.CommonProblem;
import com.yuanlrc.base.service.common.ProblemService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 常见问题管理控制器
 * @author Administrator
 *
 */
@RequestMapping("/admin/problem")
@Controller
public class ProblemController {

	@Autowired
	private ProblemService problemService;

	/**
	 * 分页查询常见问题列表
	 * @param model
	 * @param problem
	 * @param pageBean
	 * @return
	 */
	@GetMapping("/list")
	public String list(Model model, CommonProblem problem, PageBean<CommonProblem> pageBean) {
		model.addAttribute("title", "常见问题列表");
		model.addAttribute("pageBean", problemService.findList(problem,pageBean));
		model.addAttribute("currentTitle",problem.getTitle()==null?"":problem.getTitle());
		return "/admin/problem/list";
	}

	/**
	 * 添加常见问题页面
	 * @param model
	 * @return
	 */
	@GetMapping("/add")
	public String add(Model model) {
		return "/admin/problem/add";
	}

	/**
	 * 添加我的常见问题操作
	 * @param commonProblem
	 * @return
	 */
	@ResponseBody
	@PostMapping("/add")
	public Result<Boolean> add(CommonProblem commonProblem) {
		//用统一验证实体方法验证是否合法
		CodeMsg validate = ValidateEntityUtil.validate(commonProblem);
		if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
			return Result.error(validate);
		}
		if(problemService.isExistTitle(commonProblem.getTitle(),0l)){
			return Result.error(CodeMsg.ADMIN_PROBLEM_TITLE_EXIST_ERROR);
		}
		if (problemService.save(commonProblem) == null) {
			return Result.error(CodeMsg.ADMIN_PROBLEM_ADD_ERROR);
		}
		return Result.success(true);
	}

	/**
	 * 编辑常见问题页面
	 * @param id
	 * @return
	 */
	@GetMapping("/edit")
	public String edit(@RequestParam(name = "id") Long id, Model model) {
		CommonProblem commonProblem = problemService.find(id);
		model.addAttribute("problem", commonProblem);
		return "/admin/problem/edit";
	}

	/**
	 * 编辑常见问题页面
	 * @param commonProblem
	 * @return
	 */
	@ResponseBody
	@PostMapping("/edit")
	public Result<Boolean> edit(CommonProblem commonProblem) {
		//用统一验证实体方法验证是否合法
		CodeMsg validate = ValidateEntityUtil.validate(commonProblem);
		if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
			return Result.error(validate);
		}
		if(problemService.isExistTitle(commonProblem.getTitle(),commonProblem.getId())){
			return Result.error(CodeMsg.ADMIN_PROBLEM_TITLE_EXIST_ERROR);
		}
		CommonProblem commonProblem1 = problemService.find(commonProblem.getId());
		if (commonProblem1 == null) {
			return Result.error(CodeMsg.ADMIN_PROBLEM_NOT_EXIST_ERROR);
		}
		BeanUtils.copyProperties(commonProblem,commonProblem1,"createTime","updateTime","id");
		if(problemService.save(commonProblem1)==null){
			return Result.error(CodeMsg.ADMIN_PROBLEM_EDIT_ERROR);
		}
		return Result.success(true);
	}

	/**
	 * 常见问题删除操作
	 * @param id
	 * @return
	 */
	@ResponseBody
	@PostMapping("/delete")
	public Result<Boolean> delete(@RequestParam(name = "id")Long id){
		try{
			problemService.delete(id);
		}catch (Exception e){
			return Result.error(CodeMsg.ADMIN_PROBLEM_DELETE_ERROR);
		}
		return Result.success(true);
	}
}
