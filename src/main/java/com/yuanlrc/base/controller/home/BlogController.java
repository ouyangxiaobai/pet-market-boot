package com.yuanlrc.base.controller.home;


import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.entity.common.Blog;
import com.yuanlrc.base.service.admin.PetGoodsService;
import com.yuanlrc.base.service.common.AboutService;
import com.yuanlrc.base.service.common.AccountService;
import com.yuanlrc.base.service.common.BlogService;
import com.yuanlrc.base.service.common.TeamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

/**
 * 博客Controller
 */
@RequestMapping("/home/blog")
@Controller
public class BlogController {

    @Autowired
    private AboutService aboutService;

    @Autowired
    private TeamService teamService;

    @Autowired
    private PetGoodsService petGoodsService;

    @Autowired
    private AccountService accountService;

    @Autowired
    private BlogService blogService;
    /**
     * 关于我们信息
     * @param model
     * @return
     */
   @GetMapping("/about_info")
    public String aboutInfo(Model model){
        model.addAttribute("about",aboutService.findTop1ByOrderByCreateTimeDesc());
        model.addAttribute("teamList",teamService.findAll());
        model.addAttribute("goodsTotal",petGoodsService.total());
        model.addAttribute("accountTotal",accountService.total());
        model.addAttribute("teamTotal",teamService.total());
        return "/home/blog/about_info";
    }


    /**
     * 新闻列表页面
     * @param model
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, Blog blog,PageBean<Blog>pageBean){

        PageBean<Blog> list = blogService.findHomeList(blog, pageBean);
        model.addAttribute("pageBean",list);
        return "/home/blog/list";
    }

    /**
     * 新闻详情
     * @param id
     * @param model
     * @return
     */
    @GetMapping("/detail")
    public String detail(@RequestParam("id")Long id,Model model){
        Blog blog = blogService.find(id);
        model.addAttribute("blog",blog);
        model.addAttribute("newBlogList",blogService.findTop3ByOrderByCreateTimeDesc());
        return "/home/blog/detail";
    }

}
