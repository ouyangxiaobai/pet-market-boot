<!DOCTYPE html>
<html lang="zh">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" />
<title>${siteName!""}|宠物管理-编辑商品套餐</title>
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
              <div class="card-header"><h4>编辑商品套餐</h4></div>
              <div class="card-body">
                <form  id="package-edit-form" method="post" class="row">
                    <input type="hidden" name="id" id="edit-id" value="${goodsPackage.id}"/>
                  <div class="input-group m-b-10">
                    <span class="input-group-addon">套餐标题</span>
                    <input type="text" class="form-control required" id="edit-title" name="title" value="${goodsPackage.title}" placeholder="请输入套餐标题" tips="请输入套餐标题" />
                  </div>
                    <div class="input-group m-b-10">
                        <span class="input-group-addon">目前套餐商品</span>
                        <select class="form-control required"  id="current-goods"  multiple readonly>
                    	<#list currentGoods as gs>
                            <option value="${gs.id}">${gs.name}</option>
                        </#list>
                        </select>
                    </div>

                  <div class="input-group m-b-10">
                    <span class="input-group-addon">套餐商品</span>
                    <select name="goods" class="form-control required" id="edit-goods" multiple tips="请选择商品">
                    	<#list goodsList as goods>
                            <option value="${goods.id}">${goods.name}</option>
                    	</#list>
                    </select>
                  </div>
                    <div class="input-group m-b-10">
                        <span class="input-group-addon">套餐总价</span>
                        <input type="number" class="form-control required" id="edit-money" name="money" value="${goodsPackage.money}" placeholder="请输入套餐总价" tips="请输入套餐总价" />
                    </div>
                    <div class="input-group" style="margin-top:15px;margin-bottom:15px;padding-left:25px;">
                        状态：
                        <label class="lyear-radio radio-inline radio-primary" style="margin-left:30px;">
                            <input type="radio" name="status" value="0" <#if goodsPackage.status==0>checked</#if>>
                            <span>上架</span>
                            <label class="lyear-radio radio-inline radio-primary">
                                <input type="radio" name="status" value="1" <#if goodsPackage.status==1>checked</#if>>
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
<script type="text/javascript">
$(document).ready(function(){
	//提交按钮监听事件
	$("#edit-form-submit-btn").click(function(){
		if(!checkForm("package-edit-form")){
			return;
		}
		var goods=$("#edit-goods").val();
		if(goods==null){
		    showWarningMsg("请至少选择一件商品");
		    return ;
        }
		var data = $("#package-edit-form").serialize();
		$.ajax({
			url:'edit',
			type:'POST',
			data:data,
			dataType:'json',
			success:function(data){
				if(data.code == 0){
					showSuccessMsg('商品套餐编辑成功!',function(){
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

});

    var goodsIds="";
    $("#current-goods").find("option").each(function(i,e){
        goodsIds+=$(e).val()+",";
    })

    $("#edit-goods").find("option").each(function(i,e){
       var id= $(e).val();
       if(goodsIds.indexOf(id)!=-1){
           $(e).attr("selected","selected");
       }
    })



</script>
</body>
</html>