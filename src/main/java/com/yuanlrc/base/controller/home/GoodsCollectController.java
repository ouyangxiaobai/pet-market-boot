package com.yuanlrc.base.controller.home;


import com.yuanlrc.base.bean.CodeMsg;
import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.bean.Result;
import com.yuanlrc.base.entity.common.Account;
import com.yuanlrc.base.entity.common.PetCategory;
import com.yuanlrc.base.entity.common.PetGoods;
import com.yuanlrc.base.entity.home.GoodsCollect;
import com.yuanlrc.base.service.admin.PetCategoryService;
import com.yuanlrc.base.service.admin.PetGoodsService;
import com.yuanlrc.base.service.home.GoodsCollectService;
import com.yuanlrc.base.util.SessionUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * 商品收藏Controller
 */
@RequestMapping("/home/goods_collect")
@Controller
public class GoodsCollectController {

   @Autowired
   private GoodsCollectService goodsCollectService;

   @Autowired
   private PetGoodsService petGoodsService;

    /**
     * 个人收藏列表
     * @param model
     * @param goodsCollect
     * @param pageBean
     * @return
     */
    @GetMapping("/list")
    public String shopList(Model model, GoodsCollect goodsCollect, PageBean<GoodsCollect> pageBean){
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        goodsCollect.setAccount(homeLoginedUser);
        PageBean<GoodsCollect> list = goodsCollectService.findList(goodsCollect, pageBean);
        model.addAttribute("title", "我的收藏列表");
        model.addAttribute("pageBean", list);
        return "/home/goods_collect/list";
    }


    /**
     * 添加收藏
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/add_collect")
    public Result<Boolean> addCollect(@RequestParam(name = "id")Long id){
        PetGoods petGoods = petGoodsService.find(id);
        if(petGoods==null){
            return Result.error(CodeMsg.ADMIN_PET_GOODS_ID_ERROR);
        }
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        GoodsCollect byAccountIdAndPetGoodsId = goodsCollectService.findByAccountIdAndPetGoodsId(homeLoginedUser.getId(), id);
        if(byAccountIdAndPetGoodsId!=null){
            return Result.error(CodeMsg.HOME_GOODS_COLLECT_EXIST_ERROR);
        }
        GoodsCollect goodsCollect = new GoodsCollect();
        goodsCollect.setAccount(homeLoginedUser);
        goodsCollect.setPetGoods(petGoods);
        GoodsCollect save = goodsCollectService.save(goodsCollect);
        if(save==null){
            return Result.error(CodeMsg.HOME_GOODS_COLLECT_ADD_ERROR);
        }
        return Result.success(true);
    }

    /**
     * 取消收藏
     * @param id
     * @return
     */
    @ResponseBody
    @PostMapping("/del_collect")
    public Result<Boolean> delCollect(@RequestParam(name = "id")Long id){
        PetGoods petGoods = petGoodsService.find(id);
        if(petGoods==null){
            return Result.error(CodeMsg.ADMIN_PET_GOODS_ID_ERROR);
        }
        Account homeLoginedUser = SessionUtil.getHomeLoginedUser();
        GoodsCollect byAccountIdAndPetGoodsId = goodsCollectService.findByAccountIdAndPetGoodsId(homeLoginedUser.getId(), id);
        goodsCollectService.delete(byAccountIdAndPetGoodsId.getId());
        return Result.success(true);
    }


}
