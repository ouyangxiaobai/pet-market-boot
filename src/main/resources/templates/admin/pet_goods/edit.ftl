<!DOCTYPE html>
<html lang="zh">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" />
<title>${siteName!""}|商品管理-编辑商品</title>
<#include "../common/header.ftl"/>

</head>
  
<body>
<div class="lyear-layout-web">
  <div class="lyear-layout-container">
    <!--左侧导航-->
    <aside class="lyear-layout-sidebar">
      
      <!-- logo -->
      <div id="logo" class="sidebar-header">
        <a href="/system/index"><img src="/admin/images/logo-sidebar.png" title="${siteName!""}" alt="${siteName!""}" /></a>
      </div>
      <div class="lyear-layout-sidebar-scroll"> 
        <#include "../common/left-menu.ftl"/>
      </div>
      
    </aside>
    <!--End 左侧导航-->
    
    <#include "../common/header-menu.ftl"/>
    
     <!--页面主要内容-->
    <main class="lyear-layout-content">
      
      <div class="container-fluid">
        
        <div class="row">
          <div class="col-lg-12">
            <div class="card">
              <div class="card-header"><h4>编辑商品</h4></div>
              <div class="card-body">
                <form  id="goods-edit-form" method="post" class="row">
                    <input type="hidden" id="edit-id" name="id" value="${petGoods.id}"/>
                    <input type="hidden" id="edit-cid" name="cid" value="${petGoods.petCategory.id}"/>
                  <div class="form-group col-md-12">
                    <label>封面图</label>
                    <div class="form-controls">
                      <ul class="list-inline clearfix lyear-uploads-pic">
                        <li class="col-xs-4 col-sm-3 col-md-2">
                          <figure>
                            <img src="/photo/view?filename=${petGoods.coverPicture!""}" id="show-picture-img" alt="默认头像">
                          </figure>
                        </li>
                        <input type="hidden" name="coverPicture" id="coverPicture" value="${petGoods.coverPicture!""}">
                        <input type="file" id="select-file" style="display:none;" onchange="upload('show-picture-img','coverPicture')">
                        <li class="col-xs-4 col-sm-3 col-md-2">
                          <a class="pic-add" id="edit-pic-btn" href="javascript:void(0)" title="点击上传"></a>
                        </li>
                      </ul>
                    </div>
                  </div>

                    <div class="form-group col-md-12">
                        <label>商品图片</label>
                        <div class="form-controls">
                            <ul class="list-inline clearfix lyear-uploads-pic" id="show-uploaded-pic">
                        <#if petGoods.images??>
                            <#list petGoods.images?split(";") as image>
                        <li class="col-xs-4 col-sm-3 col-md-2 show-img">
                         <figure>
                             <img src="/photo/view?filename=${image}" style="width: 232px;height: 232px">
                             <figcaption>
                                 <a class="btn btn-round btn-square btn-danger del-img-btn" href="javascript:void(0);" data-val="${image}"><i class="mdi mdi-delete"></i></a >
                             </figcaption>
                         </figure>
                        </li>
                            </#list>
                        </#if>
                                <input type="hidden" name="images" id="picture" value="${petGoods.images!""}">
                                <input type="file" id="select-picture-file" style="display:none;" onchange="uploadPicture()">
                                <li class="col-xs-4 col-sm-3 col-md-2">
                                    <a class="pic-add" id="edit-img-btn" href="javascript:void(0)" title="点击上传"></a>
                                </li>
                            </ul>
                        </div>
                    </div>

                    <div class="input-group m-b-10">
                        <span class="input-group-addon">商品名称</span>
                        <input type="text" class="form-control required" id="edit-name" name="name" value="${petGoods.name!""}" placeholder="请输入商品名称" tips="请填写商品名称" />
                    </div>
                    <div class="input-group m-b-10">
                        <span class="input-group-addon">所属分类</span>
                        <select name="petCategory.id" class="form-control" id="edit-petCategory">
                    	<#list petCategoryList as petCategory>
                            <option value="${petCategory.id}" <#if petCategory.id==petGoods.petCategory.id>selected</#if>>${petCategory.name}</option>
                        </#list>
                        </select>
                    </div>
                    <div class="input-group m-b-10">
                        <span class="input-group-addon">商品价格</span>
                        <input type="number" class="form-control required"   onkeyup="this.value=this.value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')" id="edit-price" name="price" value="${petGoods.price}" placeholder="请输入商品价格" tips="请填写商品价格" />
                    </div>
                    <div class="input-group m-b-10">
                        <span class="input-group-addon">商品长度</span>
                        <input type="number" class="form-control"  onkeyup="this.value=this.value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')" id="edit-goodsSize" name="goodsSize" value="${petGoods.goodsSize}" placeholder="请输入商品长度"  />
                        <span class="input-group-addon" id="basic-addon2">CM</span>
                    </div>
                    <div class="input-group m-b-10">
                        <span class="input-group-addon">商品重量</span>
                        <input type="number" class="form-control"  onkeyup="this.value=this.value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')" id="edit-weight" name="weight" value="${petGoods.weight}" placeholder="请输入商品重量"  />
                        <span class="input-group-addon" id="basic-addon2">公斤</span>
                    </div>
                    <div class="input-group m-b-10">
                        <span class="input-group-addon">商品库存</span>
                        <input type="number" class="form-control required"  onkeyup="this.value=this.value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')" id="edit-stock" name="stock" value="${petGoods.stock}" placeholder="请输入商品库存"  />
                    </div>

                    <div class="form-group">
                        <label class="col-xs-12" for="describes">商品描述</label>
                        <div class="col-xs-12">
                            <textarea class="form-control required" id="edit-describes" name="describes" rows="6" placeholder="请填写商品描述" tips="请填写商品描述信息">${petGoods.describes!""}</textarea>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-12" for="additionalDetail">附加信息</label>
                        <div class="col-xs-12">
                            <textarea class="form-control required" id="edit-additionalDetail" name="additionalDetail" rows="6" placeholder="请填写附加信息" tips="请填写附加信息">${petGoods.additionalDetail}</textarea>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-12" for="additionalDetail">详细信息</label>
                        <div class="col-xs-12">
                            <textarea class="form-control required" id="edit-details" name="details" rows="6" placeholder="请填写详细信息" style="height: 500px" tips="请填写详细信息">${petGoods.details}</textarea>
                        </div>
                    </div>
                    <div class="input-group m-b-10">
                        状态：
                        <label class="lyear-radio radio-inline radio-primary">
                            <input type="radio" name="status" value="1" <#if petGoods.status==1>checked</#if>>
                            <span>上架</span>
                            <label class="lyear-radio radio-inline radio-primary">
                                <input type="radio" name="status" value="0" <#if petGoods.status==0>checked</#if>>
                                <span>下架</span>
                            </label>
                    </div>
                  <div class="form-group col-md-12">
                    <button type="button" class="btn btn-primary ajax-post" id="edit-form-submit-btn">确 定</button>
                    <button type="button" class="btn btn-default" onclick="javascript:history.back(-1);return false;">返 回</button>
                  </div>
                </form>
       
              </div>
            </div>
          </div>
          
        </div>
        
      </div>
      
    </main>
    <!--End 页面主要内容-->
  </div>
</div>
<#include "../common/footer.ftl"/>
<script type="text/javascript" src="/admin/js/perfect-scrollbar.min.js"></script>
<script type="text/javascript" src="/admin/js/main.min.js"></script>
<script type="text/javascript" src="/admin/kindeditor/kindeditor-all-min.js"></script>
<script type="text/javascript" src="/admin/kindeditor/lang/zh-CN.js"></script>

<script type="text/javascript">
$(document).ready(function(){
    kindeditorUse("edit-details");
	//提交按钮监听事件
	$("#edit-form-submit-btn").click(function(){
		if(!checkForm("goods-edit-form")){
			return;
		}
        var coverPicture=$("#coverPicture").val();
        if(coverPicture==""){
            showWarningMsg("请上传封面图");
            return;
        }
        var picture=$("#picture").val();
        if(picture==""){
            showWarningMsg("请上传商品图片");
            return;
        }
        var detail=$("#edit-details").val();
        if(detail.length<30 || detail.length>3000){
            showWarningMsg("详情描述至少30个文字介绍，最多3000个文字介绍");
            return ;
        }
		var data = $("#goods-edit-form").serialize();
		$.ajax({
			url:'edit',
			type:'POST',
			data:data,
			dataType:'json',
			success:function(data){
				if(data.code == 0){
					showSuccessMsg('商品编辑成功!',function(){
						window.location.href = 'list';
					})
				}else{
					showErrorMsg(data.msg);
				}
			},
			error:function(data){
				alert('网络错误!');
			}
		});
	});
	//监听上传图片按钮
	$("#edit-pic-btn").click(function(){
		$("#select-file").click();
	});

	$("#edit-img-btn").click(function(){
	    $("#select-picture-file").click();
    })

    //监听删除图片
    $(".del-img-btn").click(function(){
        var pic = $(this).attr('data-val');
        var picture = $("#picture").val();
        picture = picture.replace(pic+';','');
        picture = picture.replace(';' + pic,'');
        picture = picture.replace(pic,'');
        $("#picture").val(picture);
        $(this).closest("li").remove();
    });
});
function uploadPicture(){
    if($("#select-picture-file").val() == '')return;
    var picture = document.getElementById('select-picture-file').files[0];
    uploadPhoto(picture,function(data){
        var html = '<li class="col-xs-4 col-sm-3 col-md-2 show-img"><figure>';
        html += '<img src="/photo/view?filename='+data.data+'" alt="图片" style="width: 232px;height:232px"></figure></li>';
        if($("#show-uploaded-pic>li.show-img").length > 0){
            $("#show-uploaded-pic>li.show-img:last").after(html);
        }else{
            $("#show-uploaded-pic").prepend(html);
        }
        var pictures = $("#picture").val() == '' ? '' : $("#picture").val() + ';';
        $("#picture").val( pictures + data.data);
    },);
}


</script>
</body>
</html>