<!DOCTYPE html>
<html lang="zh">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" />
<title>${siteName!""}|商品管理-添加商品</title>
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
              <div class="card-header"><h4>添加商品</h4></div>
              <div class="card-body">
                <form action="add" id="goods-add-form" method="post" class="row">
                  <div class="form-group col-md-12">
                    <label>封面图</label>
                    <div class="form-controls">
                      <ul class="list-inline clearfix lyear-uploads-pic">
                        <li class="col-xs-4 col-sm-3 col-md-2">
                          <figure>
                            <img src="/admin/images/default-head.jpg" id="show-picture-img" alt="默认头像">
                          </figure>
                        </li>
                        <input type="hidden" name="coverPicture" id="coverPicture">
                        <input type="file" id="select-file" style="display:none;" onchange="upload('show-picture-img','coverPicture')">
                        <li class="col-xs-4 col-sm-3 col-md-2">
                          <a class="pic-add" id="add-pic-btn" href="javascript:void(0)" title="点击上传"></a>
                        </li>
                      </ul>
                    </div>
                  </div>

                    <div class="form-group col-md-12">
                        <label>商品图片</label>
                        <div class="form-controls">
                            <ul class="list-inline clearfix lyear-uploads-pic" id="show-uploaded-pic">
                                <input type="hidden" name="images" id="picture">
                                <#--原本是隐藏的  只有点击 +号 才触发点击事件-->
                                <input type="file" id="select-picture-file" style="display:none;" onchange="uploadPicture()">
                                <li class="col-xs-4 col-sm-3 col-md-2">
                                    <a class="pic-add" id="add-img-btn" href="javascript:void(0)" title="点击上传"></a>
                                </li>
                            </ul>
                        </div>
                    </div>

                    <div class="input-group m-b-10">
                        <span class="input-group-addon">商品名称</span>
                        <input type="text" class="form-control required" id="name" name="name" value="" placeholder="请输入商品名称" tips="请填写商品名称" />
                    </div>
                    <div class="input-group m-b-10">
                        <span class="input-group-addon">所属分类</span>
                        <select name="petCategory.id" class="form-control" id="petCategory">
                    	<#list petCategoryList as petCategory>
                            <option value="${petCategory.id}">${petCategory.name}</option>
                        </#list>
                        </select>
                    </div>
                    <div class="input-group m-b-10">
                        <span class="input-group-addon">商品价格</span>
                        <input type="number" class="form-control required"  onkeyup="this.value=this.value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')" id="price" name="price" value="0" placeholder="请输入商品价格" tips="请填写商品价格" />
                    </div>
                    <div class="input-group m-b-10">
                        <span class="input-group-addon">商品长度</span>
                        <input type="number" class="form-control"  onkeyup="this.value=this.value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')" id="goodsSize" name="goodsSize" value="0" placeholder="请输入商品长度"  />
                        <span class="input-group-addon" id="basic-addon2">CM</span>
                    </div>
                    <div class="input-group m-b-10">
                        <span class="input-group-addon">商品重量</span>
                        <input type="number" class="form-control"  onkeyup="this.value=this.value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')" id="weight" name="weight" value="0" placeholder="请输入商品重量"  />
                        <span class="input-group-addon" id="basic-addon2">公斤</span>
                    </div>
                    <div class="input-group m-b-10">
                        <span class="input-group-addon">商品库存</span>
                        <input type="number" class="form-control required"  onkeyup="this.value=this.value.replace(/^(\-)*(\d+)\.(\d\d).*$/,'$1$2.$3')" id="stock" name="stock" value="0" placeholder="请输入商品库存"  />
                    </div>

                    <div class="form-group">
                        <label class="col-xs-12" for="describes">商品描述</label>
                        <div class="col-xs-12">
                            <textarea class="form-control required" id="describes" name="describes" rows="6" placeholder="请填写商品描述" tips="请填写商品描述"></textarea>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-12" for="additionalDetail">附加信息</label>
                        <div class="col-xs-12">
                            <textarea class="form-control required" id="additionalDetail" name="additionalDetail" rows="6" placeholder="请填写附加信息" tips="请填写附加信息"></textarea>
                        </div>
                    </div>
                    <div class="form-group">
                        <label class="col-xs-12" for="additionalDetail">详细信息</label>
                        <div class="col-xs-12">
                            <textarea class="form-control required" id="details" name="details" rows="6" placeholder="请填写详细信息" style="height: 500px" tips="请填写详细信息"></textarea>
                        </div>
                    </div>
                    <div class="input-group m-b-10">
                        状态：
                        <label class="lyear-radio radio-inline radio-primary">
                            <input type="radio" name="status" value="1" checked="">
                            <span>上架</span>
                            <label class="lyear-radio radio-inline radio-primary">
                                <input type="radio" name="status" value="0">
                                <span>下架</span>
                            </label>
                    </div>
                  <div class="form-group col-md-12">
                    <button type="button" class="btn btn-primary ajax-post" id="add-form-submit-btn">确 定</button>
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

    //富文本编辑器
    kindeditorUse("details");
	//提交按钮监听事件
	$("#add-form-submit-btn").click(function(){
		if(!checkForm("goods-add-form")){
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
		var detail=$("#details").val();
		if(detail.length<30 || detail.length>3000){
		    showWarningMsg("详情描述至少30个文字介绍，最多3000个文字介绍");
		    return ;
        }
		var data = $("#goods-add-form").serialize();
		$.ajax({
			url:'add',
			type:'POST',
			data:data,
			dataType:'json',
			success:function(data){
				if(data.code == 0){
					showSuccessMsg('商品添加成功!',function(){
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
	$("#add-pic-btn").click(function(){
		$("#select-file").click();
	});

	$("#add-img-btn").click(function(){
	    $("#select-picture-file").click();
    })
});
//图片选完之后 触发事件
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