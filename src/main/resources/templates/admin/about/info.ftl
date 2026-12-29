<!DOCTYPE html>
<html lang="zh">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no" />
<title>${siteName!""}-关于我们</title>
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
              <div class="card-body">
                  <form  id="about-add-form" method="post" class="row">
                      <#if about??>
                <input type="hidden" name="id" value="${about.id}" id="id"/>
                      </#if>
                      <div class="form-group col-md-12">
                          <label>图片</label>
                          <div class="form-controls">
                              <ul class="list-inline clearfix lyear-uploads-pic" id="show-uploaded-pic">
                                <#if about.picture??>
                                    <#list about.picture?split(";") as image>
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
                                  <input type="hidden" name="picture" id="picture" value="<#if about??>${about.picture}</#if>">
                                  <input type="file" id="select-picture-file" style="display:none;" onchange="uploadPicture()">
                                  <li class="col-xs-4 col-sm-3 col-md-2">
                                      <a class="pic-add" id="add-img-btn" href="javascript:void(0)" title="点击上传"></a>
                                  </li>
                              </ul>
                          </div>
                      </div>
                      <div class="input-group m-b-10">
                          <span class="input-group-addon">标题</span>
                          <input type="text" class="form-control required" id="title" name="title" value="<#if about??>${about.title!""}</#if>" placeholder="请填写标题" tips="请填写标题" />
                      </div>
                      <div class="form-group ">
                          <label class="col-xs-12" for="aboutContent">关于我们内容</label>
                          <div class="col-xs-12">
                              <textarea class="form-control required" id="aboutContent" name="aboutContent" rows="6" placeholder="请填写关于我们内容" tips="请填写关于我们内容"><#if about??>${about.aboutContent!""}</#if></textarea>
                          </div>
                      </div>
                      <div class="form-group ">
                          <label class="col-xs-12" for="mission">我们的使命</label>
                          <div class="col-xs-12">
                              <textarea class="form-control required" id="mission" name="mission" rows="6" placeholder="请填写我们的使命" tips="请填写我们的使命"><#if about??>${about.mission!""}</#if></textarea>
                          </div>
                      </div>
                      <div class="form-group ">
                          <label class="col-xs-12" for="goals">我们的目标</label>
                          <div class="col-xs-12">
                              <textarea class="form-control required" id="goals" name="goals" rows="6" placeholder="请填写我们的使命" tips="请填写我们的使命"><#if about??>${about.goals}</#if></textarea>
                          </div>
                      </div>
                      <div class="form-group col-md-12" style="margin-top: 10px;">
                          <button type="button" id="about-submit-btn" class="btn btn-primary">保存</button>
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

    $("#add-img-btn").click(function(){
        $("#select-picture-file").click();
    })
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
$("#about-submit-btn").click(function(){
    var picture=$("#add-picture").val();
    if(picture==""){
        showWarningMsg("请上传图片");
        return;
    }
    if(!checkForm('about-add-form')){
        return;
    }
    var data=$("#about-add-form").serialize();
    ajaxRequest('/admin/about/info','POST',data,function(){
        window.location.reload();
    })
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
</script>
</body>
</html>