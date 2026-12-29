package com.yuanlrc.base.bean;
/**
 * 错误码统一处理类，所有的错误码统一定义在这里
 * @author Administrator
 *
 */
public class CodeMsg {

	private int code;//错误码
	
	private String msg;//错误信息
	
	/**
	 * 构造函数私有化即单例模式
	 * @param code
	 * @param msg
	 */
	private CodeMsg(int code,String msg){
		this.code = code;
		this.msg = msg;
	}
	
	public int getCode() {
		return code;
	}



	public void setCode(int code) {
		this.code = code;
	}



	public String getMsg() {
		return msg;
	}



	public void setMsg(String msg) {
		this.msg = msg;
	}
	
	//通用错误码定义
	//处理成功消息码
	public static CodeMsg SUCCESS = new CodeMsg(0, "success");
	//非法数据错误码
	public static CodeMsg DATA_ERROR = new CodeMsg(-1, "非法数据！");
	public static CodeMsg CPACHA_EMPTY = new CodeMsg(-2, "验证码不能为空！");
	public static CodeMsg VALIDATE_ENTITY_ERROR = new CodeMsg(-3, "");
	public static CodeMsg SESSION_EXPIRED = new CodeMsg(-4, "会话已失效，请刷新页面重试！");
	public static CodeMsg CPACHA_ERROR = new CodeMsg(-5, "验证码错误！");
	public static CodeMsg USER_SESSION_EXPIRED = new CodeMsg(-6, "还未登录或会话失效，请重新登录！");
	public static CodeMsg UPLOAD_PHOTO_SUFFIX_ERROR = new CodeMsg(-7, "图片格式不正确！");
	public static CodeMsg UPLOAD_PHOTO_ERROR = new CodeMsg(-8, "图片上传错误！");
	public static CodeMsg ORDER_SN_ERROR = new CodeMsg(-12, "订单编号错误！");
	public static CodeMsg PHONE_ERROR = new CodeMsg(-13, "手机号错误！");
	public static CodeMsg ORDER_AUTH_ERROR = new CodeMsg(-14, "\u8ba2\u5355\u9a8c\u8bc1\u5931\u8d25\uff0c\u8ba2\u5355\u7f16\u53f7\u6216\u624b\u673a\u53f7\u8f93\u5165\u6709\u8bef\u6216\u8005\u53ef\u80fd\u4f60\u8d2d\u4e70\u7684\u662f\u76d7\u7248\uff0c\u8bf7\u8054\u7cfb\u3010\u733f\u6765\u5165\u6b64\u3011\u5ba2\u670d\uff01");
	//后台管理类错误码
	//用户管理类错误
	public static CodeMsg ADMIN_USERNAME_EMPTY = new CodeMsg(-2000, "用户名不能为空！");
	public static CodeMsg ADMIN_PASSWORD_EMPTY = new CodeMsg(-2001, "密码不能为空！");
	public static CodeMsg ADMIN_NO_RIGHT = new CodeMsg(-2002, "您所属的角色没有该权限！");
	
	//登录类错误码
	public static CodeMsg ADMIN_USERNAME_NO_EXIST = new CodeMsg(-3000, "该用户名不存在！");
	public static CodeMsg ADMIN_PASSWORD_ERROR = new CodeMsg(-3001, "密码错误！");
	public static CodeMsg ADMIN_USER_UNABLE = new CodeMsg(-3002, "该用户已被冻结，请联系管理员！");
	public static CodeMsg ADMIN_USER_ROLE_UNABLE = new CodeMsg(-3003, "该用户所属角色状态不可用，请联系管理员！");
	public static CodeMsg ADMIN_USER_ROLE_AUTHORITES_EMPTY = new CodeMsg(-3004, "该用户所属角色无可用权限，请联系管理员！");
	
	//后台菜单管理类错误码
	public static CodeMsg ADMIN_MENU_ADD_ERROR = new CodeMsg(-4000, "菜单添加失败，请联系管理员！");
	public static CodeMsg ADMIN_MENU_EDIT_ERROR = new CodeMsg(-4001, "菜单编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_MENU_ID_EMPTY = new CodeMsg(-4002, "菜单ID不能为空！");
	public static CodeMsg ADMIN_MENU_ID_ERROR = new CodeMsg(-4003, "菜单ID错误！");
	public static CodeMsg ADMIN_MENU_DELETE_ERROR = new CodeMsg(-4004, "改菜单下有子菜单，不允许删除！");
	//后台角色管理类错误码
	public static CodeMsg ADMIN_ROLE_ADD_ERROR = new CodeMsg(-5000, "角色添加失败，请联系管理员！");
	public static CodeMsg ADMIN_ROLE_NO_EXIST = new CodeMsg(-5001, "该角色不存在！");
	public static CodeMsg ADMIN_ROLE_EDIT_ERROR = new CodeMsg(-5002, "角色编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_ROLE_DELETE_ERROR = new CodeMsg(-5003, "该角色下存在用户信息，不可删除！");
	//后台用户管理类错误码
	public static CodeMsg ADMIN_USER_ROLE_EMPTY = new CodeMsg(-6000, "请选择用户所属角色！");
	public static CodeMsg ADMIN_USERNAME_EXIST = new CodeMsg(-6001, "该用户名已存在，请换一个试试！");
	public static CodeMsg ADMIN_USE_ADD_ERROR = new CodeMsg(-6002, "用户添加失败，请联系管理员！");
	public static CodeMsg ADMIN_USE_NO_EXIST = new CodeMsg(-6003, "用户不存在！");
	public static CodeMsg ADMIN_USE_EDIT_ERROR = new CodeMsg(-6004, "用户编辑失败，请联系管理员！");
	public static CodeMsg ADMIN_USE_DELETE_ERROR = new CodeMsg(-6005, "该用户存在关联数据，不允许删除！");
	
	//后台用户修改密码类错误码
	public static CodeMsg ADMIN_USER_UPDATE_PWD_ERROR = new CodeMsg(-7000, "旧密码错误！");
	public static CodeMsg ADMIN_USER_UPDATE_PWD_EMPTY = new CodeMsg(-7001, "新密码不能为空！");


	//后台备份数据库错误码
	public static CodeMsg ADMIN_DATABASE_BACKUP_NO_EXIST = new CodeMsg(-8000, "备份记录不存在！");

	//宠物分类错误码
	public static CodeMsg ADMIN_PET_CATEGORY_ERROR=new CodeMsg(-9000,"请填写宠物分类信息");
	public static CodeMsg ADMIN_PET_CATEGORY_ADD_ERROR=new CodeMsg(-9001,"添加宠物分类失败,请联系管理员");
	public static CodeMsg ADMIN_PET_CATEGORY_EDIT_ERROR=new CodeMsg(-9002,"编辑宠物分类失败,请联系管理员");
	public static CodeMsg ADMIN_PET_CATEGORY_DELETE_ERROR=new CodeMsg(-9003,"删除宠物分类失败,请联系管理员");
	public static CodeMsg ADMIN_PET_CATEGORY_NAME_EXIST_ERROR=new CodeMsg(-9004,"宠物分类名称已存在");
	public static CodeMsg ADMIN_PET_CATEGORY_ID_ERROR=new CodeMsg(-9005,"宠物分类未找到");

	//商品错误码
	public static CodeMsg ADMIN_PET_GOODS_ERROR=new CodeMsg(-10000,"商品信息不能为空");
	public static CodeMsg ADMIN_PET_GOODS_ADD_ERROR=new CodeMsg(-10001,"添加商品信息失败,请联系管理员");
	public static CodeMsg ADMIN_PET_GOODS_EDIT_ERROR=new CodeMsg(-10002,"编辑商品信息失败,请联系管理员");
	public static CodeMsg ADMIN_PET_GOODS_DELETE_ERROR=new CodeMsg(-10003,"删除商品信息失败,请联系管理员");
	public static CodeMsg ADMIN_PET_GOODS_NAME_EXIST_ERROR=new CodeMsg(-10004,"商品名称已存在");
	public static CodeMsg ADMIN_PET_GOODS_ID_ERROR=new CodeMsg(-10005,"商品未找到");

	//前台用户登录注册错误码
	public static CodeMsg HOME_ACCOUNT_MOBILE_EXIST_ERROR=new CodeMsg(-11000,"该手机号已存在");
	public static CodeMsg HOME_ACCOUNT_EMAIL_EXIST_ERROR=new CodeMsg(-11001,"该邮箱已存在");
	public static CodeMsg HOME_ACCOUNT_REGISTER_ADD_ERROR=new CodeMsg(-11002,"注册失败,请联系管理员");
	public static CodeMsg HOME_ACCOUNT_USERNAME_EXIST_ERROR=new CodeMsg(-11003,"用户名已存在");
	public static CodeMsg HOME_ACCOUNT_USERNAME_NOT_EXIST_ERROR=new CodeMsg(-11004,"请填写用户名");
	public static CodeMsg HOME_ACCOUNT_PASSWORD_NOT_EXIST_ERROR=new CodeMsg(-11005,"请填写密码");
	public static CodeMsg HOME_ACCOUNT_BALANCE_ERROR=new CodeMsg(-11006,"余额不足,请去个人中心充值金额");
	public static CodeMsg ADMIN_ACCOUNT_STATUS_ERROR=new CodeMsg(-11007,"前台用户状态更新失败");
	public static CodeMsg HOME_ACCOUNT_NOT_EXIST_ERROR=new CodeMsg(-11008,"未找到前台用户");
	public static CodeMsg HOME_ACCOUNT_EMAIL_NOT_EXIST_ERROR=new CodeMsg(-11009,"邮箱不存在");
	public static CodeMsg HOME_ACCOUNT_MOBILE_NOT_EXIST_ERROR=new CodeMsg(-11010,"手机号不存在");
	public static CodeMsg HOME_ACCOUNT_EDIT_PASSWORD_ERROR=new CodeMsg(-11011,"密码找回失败");


	//收藏商品错误码
	public static CodeMsg HOME_GOODS_COLLECT_ADD_ERROR=new CodeMsg(-12000,"商品收藏失败");
	public static CodeMsg HOME_GOODS_COLLECT_EXIST_ERROR=new CodeMsg(-12001,"你已收藏该商品");

	//购物车错误码
	public static CodeMsg HOME_GOODS_OUT_OF_STOCK_ERROR=new CodeMsg(-13000,"该商品库存不足");
	public static CodeMsg HOME_GOODS_CART_EXIST_ERROR=new CodeMsg(-13001,"该商品已在购物车中");
	public static CodeMsg HOME_CART_ADD_ERROR=new CodeMsg(-13002,"添加至购物车失败");

	//订单错误码
	public static CodeMsg HOME_ORDER_ADD_ERROR=new CodeMsg(-14000,"订单添加失败,请联系管理员");
	public static CodeMsg HOME_ORDER_NOT_EXIST_ERROR=new CodeMsg(-14001,"该订单不存在,请联系管理员");
	public static CodeMsg HOME_ORDER_TO_PAY_ERROR=new CodeMsg(-14002,"订单支付失败,请联系管理员");
	public static CodeMsg HOME_ORDER_DELETE_ERROR=new CodeMsg(-14003,"订单删除失败,请联系管理员");

	//收货地址错误码
	public static CodeMsg HOME_ADDRESS_ADD_ERROR=new CodeMsg(-15000,"收货地址添加失败");
	public static CodeMsg HOME_ADDRESS_NOT_EXIST_ERROR=new CodeMsg(-15001,"该收货地址不存在,请联系管理员");

	//个人信息错误码
	public static CodeMsg HOME_ACCOUNT_PERSONAL_EMAIL_ERROR=new CodeMsg(-16000,"请填写邮箱");
	public static CodeMsg HOME_ACCOUNT_PERSONAL_PHONE_ERROR=new CodeMsg(-16001,"请填写手机号");
	public static CodeMsg HOME_ACCOUNT_PERSONAL_SAVE_ERROR=new CodeMsg(-16002,"个人信息保存失败");
	public static CodeMsg HOME_ACCOUNT_AMOUNT_ERROR=new CodeMsg(-16003,"充值金额不能小于0");
	public static CodeMsg HOME_ACCOUNT_RECHARGE_AMOUNT_ERROR=new CodeMsg(-16004,"充值金额失败,请联系管理员");
	public static CodeMsg HOME_ACCOUNT_OLD_PASSWORD_ERROR=new CodeMsg(-16005,"请填写旧密码");
	public static CodeMsg HOME_ACCOUNT_NEW_PASSWORD_ERROR=new CodeMsg(-16006,"请填写新密码");
	public static CodeMsg HOME_ACCOUNT_PASSWORD_EDIT_ERROR=new CodeMsg(-16007,"密码修改错误");

	//关于我们错误码
	public static CodeMsg ADMIN_ABOUT_INFO_ADD_ERROR=new CodeMsg(-17000,"关于我们操作失败");

	//我们的团队错误码
	public static CodeMsg ADMIN_TEAM_ADD_ERROR=new CodeMsg(-18000,"添加团队信息失败,请联系管理员");
	public static CodeMsg ADMIN_TEAM_NOT_EXIST_ERROR=new CodeMsg(-18001,"未找到团队人员信息");
	public static CodeMsg ADMIN_TEAM_EDIT_ERROR=new CodeMsg(-18002,"编辑团队信息失败,请联系管理员");
	public static CodeMsg ADMIN_TEAM_DELETE_ERROR=new CodeMsg(-18003,"删除团队信息失败,请联系管理员");

	//新闻分类错误码
	public static  CodeMsg ADMIN_BLOG_CATEGORY_ADD_ERROR=new CodeMsg(-19000,"新闻分类添加失败,请联系管理员");
	public static  CodeMsg ADMIN_BLOG_CATEGORY_EDIT_ERROR=new CodeMsg(-19001,"新闻分类编辑失败,请联系管理员");
	public static  CodeMsg ADMIN_BLOG_CATEGORY_DELETE_ERROR=new CodeMsg(-19002,"新闻分类删除失败,请联系管理员");
	public static  CodeMsg ADMIN_BLOG_CATEGORY_NOT_EXIST_ERROR=new CodeMsg(-19003,"新闻分类不存在,请联系管理员");
	public static  CodeMsg ADMIN_BLOG_CATEGORY_NAME_EXIST_ERROR=new CodeMsg(-19004,"新闻分类名称已存在");

	//新闻错误码
	public static CodeMsg ADMIN_BLOG_ADD_ERROR=new CodeMsg(-20000,"新闻添加失败,请联系管理员");
	public static CodeMsg ADMIN_BLOG_EDIT_ERROR=new CodeMsg(-20001,"新闻编辑失败,请联系管理员");
	public static CodeMsg ADMIN_BLOG_DELETE_ERROR=new CodeMsg(-20002,"新闻删除失败,请联系管理员");
	public static CodeMsg ADMIN_BLOG_NOT_EXIST_ERROR=new CodeMsg(-20003,"新闻不存在,请联系管理员");
	public static CodeMsg ADMIN_BLOG_TITLE_EXIST_ERROR=new CodeMsg(-20004,"新闻标题已存在");

	//常见问题错误码
	public static CodeMsg ADMIN_PROBLEM_ADD_ERROR=new CodeMsg(-21000,"常见问题添加失败,请联系管理员");
	public static CodeMsg ADMIN_PROBLEM_EDIT_ERROR=new CodeMsg(-21001,"常见问题编辑失败,请联系管理员");
	public static CodeMsg ADMIN_PROBLEM_DELETE_ERROR=new CodeMsg(-21002,"常见问题删除失败,请联系管理员");
	public static CodeMsg ADMIN_PROBLEM_NOT_EXIST_ERROR=new CodeMsg(-21003,"常见问题未找到,请联系管理员");
	public static CodeMsg ADMIN_PROBLEM_TITLE_EXIST_ERROR=new CodeMsg(-21004,"常见问题标题已存在");

	//评论错误码
	public static CodeMsg HOME_PETGOODS_COMMENT_ADD_ERROR=new CodeMsg(-22000,"商品评论添加失败,请联系管理员");


	//商品套餐错误码
	public static CodeMsg ADMIN_GOODS_PACKAGE_MONEY_ERROR=new CodeMsg(-23000,"商品套餐价格不能为空");
	public static CodeMsg ADMIN_GOODS_PACKAGE_GOODS_LIST_ERROR=new CodeMsg(-23001,"至少选择一件商品");
	public static CodeMsg ADMIN_GOODS_PACKAGE_ADD_ERROR=new CodeMsg(-23002,"商品套餐添加失败,请联系管理员");
	public static CodeMsg ADMIN_GOODS_PACKAGE_TITLE_EXIST_ERROR=new CodeMsg(-23003,"商品套餐标题已存在");
	public static CodeMsg ADMIN_GOODS_PACKAGE_NOT_EXIST_ERROR=new CodeMsg(-23004,"商品套餐不存在");
	public static CodeMsg ADMIN_GOODS_PACKAGE_DELETE_ERROR=new CodeMsg(-23005,"商品套餐删除失败,该商品下有关联数据,不可删除");
	public static CodeMsg ADMIN_GOODS_PACKAGE_GOODS_STOCK_ERROR=new CodeMsg(-23006,"该套餐存在商品库存不足,请补充库存后在加入套餐");
}

