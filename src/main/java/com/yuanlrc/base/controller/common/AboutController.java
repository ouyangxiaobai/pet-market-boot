package com.yuanlrc.base.controller.common;

import com.sun.org.apache.xpath.internal.operations.Bool;
import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.common.About;
import com.yuanlrc.base.entity.common.PetCategory;
import com.yuanlrc.base.service.admin.OperaterLogService;
import com.yuanlrc.base.service.admin.PetCategoryService;
import com.yuanlrc.base.service.common.AboutService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 关于我们管理控制器
 * @author Administrator
 *
 */
@RequestMapping("/admin/about")
@Controller
public class AboutController {

	@Autowired
	private AboutService aboutService;

	@GetMapping("/info")
	public String info(Model model,@RequestParam(name = "id",defaultValue = "0")Long id){
		About about = aboutService.findTop1ByOrderByCreateTimeDesc();
		model.addAttribute("about",about);
		return "/admin/about/info";
	}


	/**
	 * 关于我们添加/编辑操作
	 * @param about
	 * @return
	 */
	@ResponseBody
	@PostMapping("/info")
	public Result<Boolean> addInfo(About about){
		//用统一验证实体方法验证是否合法
		CodeMsg validate = ValidateEntityUtil.validate(about);
		if(validate.getCode() != CodeMsg.SUCCESS.getCode()){
			return Result.error(validate);
		}
		About aboutBy = aboutService.findTop1ByOrderByCreateTimeDesc();
		BeanUtils.copyProperties(about,aboutBy,"createTime","updateTime","id");
		if(aboutService.save(aboutBy)==null){
			return Result.error(CodeMsg.ADMIN_ABOUT_INFO_ADD_ERROR);
		}
		return Result.success(true);
	}
}
