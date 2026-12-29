package com.yuanlrc.base.controller.common;

import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.common.About;
import com.yuanlrc.base.entity.common.Team;
import com.yuanlrc.base.service.common.AboutService;
import com.yuanlrc.base.service.common.TeamService;
import com.yuanlrc.base.util.ValidateEntityUtil;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 我们团队管理控制器
 *
 * @author Administrator
 */
@RequestMapping("/admin/team")
@Controller
public class TeamController {

    @Autowired
    private TeamService teamService;


    /**
     * 分页查询我们的团队列表
     *
     * @param model
     * @param team
     * @param pageBean
     * @return
     */
    @GetMapping("/list")
    public String list(Model model, Team team, PageBean<Team> pageBean) {
        model.addAttribute("title", "我们的团队列表");
        model.addAttribute("pageBean", teamService.findList(team, pageBean));
        model.addAttribute("name", team.getName() == null ? "" : team.getName());
        model.addAttribute("team", team);
        return "/admin/team/list";
    }

    /**
     * 添加团队页面
     *
     * @param model
     * @return
     */
    @GetMapping("/add")
    public String add(Model model) {
        return "/admin/team/add";
    }

    /**
     * 添加我的团队
     *
     * @param team
     * @return
     */
    @ResponseBody
    @PostMapping("/add")
    public Result<Boolean> add(Team team) {
        //用统一验证实体方法验证是否合法
        CodeMsg validate = ValidateEntityUtil.validate(team);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
            return Result.error(validate);
        }
        if (teamService.save(team) == null) {
            return Result.error(CodeMsg.ADMIN_TEAM_ADD_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 编辑团队页面
     *
     * @param id
     * @return
     */
    @GetMapping("/edit")
    public String edit(@RequestParam(name = "id") Long id, Model model) {
        Team team = teamService.find(id);
        model.addAttribute("team", team);
        return "/admin/team/edit";
    }

    /**
     * 编辑团队页面
     *
     * @param team
     * @return
     */
    @ResponseBody
    @PostMapping("/edit")
    public Result<Boolean> edit(Team team) {
        //用统一验证实体方法验证是否合法
        CodeMsg validate = ValidateEntityUtil.validate(team);
        if (validate.getCode() != CodeMsg.SUCCESS.getCode()) {
            return Result.error(validate);
        }
        Team team1 = teamService.find(team.getId());
        if (team1 == null) {
            return Result.error(CodeMsg.ADMIN_TEAM_NOT_EXIST_ERROR);
        }
        BeanUtils.copyProperties(team,team1,"createTime","updateTime","id");
        if(teamService.save(team1)==null){
            return Result.error(CodeMsg.ADMIN_TEAM_EDIT_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 团队删除操作
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/delete")
    public Result<Boolean> deleteTeam(@RequestParam(name = "id")Long id){
        try{
            teamService.delete(id);
        }catch (Exception e){
            return Result.error(CodeMsg.ADMIN_TEAM_DELETE_ERROR);
        }
        return Result.success(true);
    }
}
