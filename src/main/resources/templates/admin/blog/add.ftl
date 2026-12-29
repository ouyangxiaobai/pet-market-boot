<!DOCTYPE html>
<html lang="zh">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" />
<title>${siteName!""}|新闻管理-添加新闻</title>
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
              <div class="card-header"><h4>添加新闻</h4></div>
              <div class="card-body">
                <form  id="blog-add-form" method="post" class="row">
                  <div class="form-group col-md-12">
                    <label>封面上传</label>
                    <div class="form-controls">
                      <ul class="list-inline clearfix lyear-uploads-pic">
                        <li class="col-xs-4 col-sm-3 col-md-2">
                          <figure>
                            <img src="/admin/images/default-head.jpg" id="show-picture-img" alt="默认封面">
                          </figure>
                        </li>
                        <input type="hidden" name="picture" id="headPic">
                        <input type="file" id="select-file" style="display:none;" onchange="upload('show-picture-img','headPic')">
                        <li class="col-xs-4 col-sm-3 col-md-2">
                          <a class="pic-add" id="add-pic-btn" href="javascript:void(0)" title="点击上传"></a>
                        </li>
                      </ul>
                    </div>
                  </div>
                  <div class="input-group m-b-10">
                    <span class="input-group-addon">新闻标题</span>
                    <input type="text" class="form-control required" id="add-title" name="title" value="" placeholder="请输入标题" tips="请输入标题" />
                  </div>

                  <div class="input-group m-b-10">
                    <span class="input-group-addon">所属分类</span>
                    <select name="blogCategory.id" class="form-control" id="add-blogCategory">
                    	<#list blogCategoryList as blogCategory>
                    	<option value="${blogCategory.id}">${blogCategory.name}</option>
                    	</#list>
                    </select>
                  </div>
                  <div class="input-group m-b-10">
                    <span class="input-group-addon">总结</span>
                      <div class="col-xs-12">
                          <textarea class="form-control required" id="add-summary" name="summary" rows="6" placeholder="请填写总结" tips="请填写总结"></textarea>
                      </div>
                  </div>
                    <div class="form-group">
                        <label class="col-xs-12" for="additionalDetail">内容</label>
                        <div class="col-xs-12">
                            <textarea class="form-control required" id="add-content" name="content" rows="6" placeholder="请填写内容" style="height: 500px" tips="请填写内容"></textarea>
                        </div>
                    </div>
                  <div class="input-group" style="margin-top:15px;margin-bottom:15px;padding-left:25px;">
                    状态：
                    <label class="lyear-radio radio-inline radio-primary" style="margin-left:30px;">
                    <input type="radio" name="status" value="0" checked="">
                    <span>显示</span>
                    <label class="lyear-radio radio-inline radio-primary">
                    <input type="radio" name="status" value="1">
                    <span>不显示</span>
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
    kindeditorUse("add-content");
	//提交按钮监听事件
	$("#add-form-submit-btn").click(function(){
		if(!checkForm("blog-add-form")){
			return;
		}
		if($("#headPic").val()==""){
		    showWarningMsg("请上传图片");
		    return;
        }
		var data = $("#blog-add-form").serialize();
		$.ajax({
			url:'add',
			type:'POST',
			data:data,
			dataType:'json',
			success:function(data){
				if(data.code == 0){
					showSuccessMsg('新闻添加成功!',function(){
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
});

</script>
</body>
</html>