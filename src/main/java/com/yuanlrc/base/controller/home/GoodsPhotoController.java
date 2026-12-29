package com.yuanlrc.base.controller.home;


import com.yuanlrc.base.bean.PageBean;
import com.yuanlrc.base.entity.common.PetCategory;
import com.yuanlrc.base.entity.common.PetGoods;
import com.yuanlrc.base.service.admin.PetCategoryService;
import com.yuanlrc.base.service.admin.PetGoodsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * 商品照片库Controller
 */
@RequestMapping("/home/goods_photo")
@Controller
public class GoodsPhotoController {

   @Autowired
   private PetGoodsService petGoodsService;

   @Autowired
   private PetCategoryService petCategoryService;

   @GetMapping("/gallery_list")
    public String galleryList(PetGoods petGoods,PageBean<PetGoods>pageBean,Model model){
        model.addAttribute("pageBean",petGoodsService.findList(petGoods,pageBean));
        model.addAttribute("categoryList",petCategoryService.findByStatus(PetCategory.CATEGORY_STATUS_ENABLE));
        return "/home/gallery/list";
    }

}
