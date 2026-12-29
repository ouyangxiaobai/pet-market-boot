<!DOCTYPE html>
<html lang="zh">
<head>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no"/>
    <title>${siteName!""}|用户管理-${title!""}</title>
<#include "../common/header.ftl"/>
    <style>
        td {
            vertical-align: middle;
        }
    </style>
</head>

<body>
<div class="lyear-layout-web">
    <div class="lyear-layout-container">
        <!--左侧导航-->
        <aside class="lyear-layout-sidebar">

            <!-- logo -->
            <div id="logo" class="sidebar-header">
                <a href="/system/index"><img src="/admin/images/logo-sidebar.png" title="${siteName!""}"
                                             alt="${siteName!""}"/></a>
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
                            <div class="card-toolbar clearfix">
                                <form class="pull-right search-bar" method="get" action="list" role="form">
                                    <div class="input-group">
                                        <div class="input-group-btn">
                                            <button class="btn btn-default dropdown-toggle" id="search-btn"
                                                    data-toggle="dropdown" type="button" aria-haspopup="true"
                                                    aria-expanded="false">
                                                用户名 <span class="caret"></span>
                                            </button>
                                            <ul class="dropdown-menu">
                                                <li><a tabindex="-1" href="javascript:void(0)"
                                                       data-field="title">用户名</a></li>
                                            </ul>
                                        </div>
                                        <input type="text" class="form-control" value="${username!""}" name="username"
                                               placeholder="请输入用户名">
                                        <span class="input-group-btn">
                      <button class="btn btn-primary" type="submit">搜索</button>
                    </span>
                                    </div>
                                </form>
                <#include "../common/third-menu.ftl"/>
                            </div>
                            <div class="card-body">
                                <div class="table-responsive">
                                    <table class="table table-bordered">
                                        <thead>
                                        <tr>
                                            <th>
                                                <label class="lyear-checkbox checkbox-primary">
                                                    <input type="checkbox" id="check-all"><span></span>
                                                </label>
                                            </th>
                                            <th>头像</th>
                                            <th>用户名</th>
                                            <th>手机号</th>
                                            <th>邮箱</th>
                                            <th>性别</th>
                                            <th>状态</th>
                                            <th>添加时间</th>
                                        </tr>
                                        </thead>
                                        <tbody>
                      <#if pageBean.content?size gt 0>
                      <#list pageBean.content as account>
                      <tr>
                          <td style="vertical-align:middle;">
                              <label class="lyear-checkbox checkbox-primary">
                                  <input type="checkbox" name="ids[]" value="${account.id}"><span></span>
                              </label>
                          </td>
                          <td style="vertical-align:middle;">
                        	<#if account.headPic??>
                        		<#if account.headPic?length gt 0>
                        		<img src="/photo/view?filename=${account.headPic}" width="60px" height="60px">
                                <#else>
                        		<img src="/admin/images/default-head.jpg" width="60px" height="60px">
                                </#if>
                            </#if>
                          </td>
                          <td style="vertical-align:middle;">${account.username}</td>
                          <td style="vertical-align:middle;">${account.mobile!""}</td>
                          <td style="vertical-align:middle;">${account.email!""}</td>
                          <td style="vertical-align:middle;">
                           <#if account.sex == 1>
                               <font class="text-success">男</font>
                           <#elseif account.sex == 2>
                        	<font class="text-info">女</font>
                           <#else>
                        	<font class="text-warning">未知</font>
                           </#if>
                          </td>
                          <td style="vertical-align:middle;">
                              <#if account.status==1>
                                  <font class="text-success">正常</font>
                              <#else>
                             <font class="text-warning">冻结</font>
                              </#if>
                          </td>
                          <td style="vertical-align:middle;"><font class="text-success">${account.createTime}</font></td>
                      </tr>
                      </#list>
                      <#else>
                    <tr align="center">
                        <td colspan="9">这里空空如也！</td>
                    </tr>
                      </#if>
                                        </tbody>
                                    </table>
                                </div>
                <#if pageBean.total gt 0>
                <ul class="pagination ">
                  <#if pageBean.currentPage == 1>
                  <li class="disabled"><span>«</span></li>
                  <#else>
                  <li><a href="list?username=${username!""}&currentPage=1">«</a></li>
                  </#if>
                  <#list pageBean.currentShowPage as showPage>
                      <#if pageBean.currentPage == showPage>
                  <li class="active"><span>${showPage}</span></li>
                      <#else>
                  <li><a href="list?username=${username!""}&currentPage=${showPage}">${showPage}</a></li>
                      </#if>
                  </#list>
                  <#if pageBean.currentPage == pageBean.totalPage>
                  <li class="disabled"><span>»</span></li>
                  <#else>
                  <li><a href="list?username=${username!""}&currentPage=${pageBean.totalPage}">»</a></li>
                  </#if>
                    <li><span>共${pageBean.totalPage}页,${pageBean.total}条数据</span></li>
                </ul>
                </#if>
                            </div>
                        </div>
                    </div>

                </div>

            </div>

        </main>
        <!--End 页面主要内容-->
    </div>
</div>

<div class="modal fade" id="myModal" tabindex="-1" role="dialog" aria-labelledby="myModalLabel">
    <div class="modal-dialog" role="document">
        <div class="modal-content">
            <div class="modal-header">
                <button type="button" class="close" data-dismiss="modal" aria-label="Close"><span aria-hidden="true">&times;</span></button>
                <h4 class="modal-title" id="myModalLabel">用户状态</h4>
            </div>
            <div class="modal-body">
                <div class="input-group" style="margin-top:15px;margin-bottom:15px;padding-left:25px;">
                    状态：
                    <label class="lyear-radio radio-inline radio-primary" style="margin-left:30px;">
                        <input type="radio" name="status" value="1" checked="">
                        <span>正常</span>
                        <label class="lyear-radio radio-inline radio-primary">
                            <input type="radio" name="status" value="0">
                            <span>冻结</span>
                        </label>
                </div>
            </div>
            <div class="modal-footer">
                <button type="button" class="btn btn-default" data-dismiss="modal">关闭</button>
                <button type="button" class="btn btn-primary" id="edit-form-btn">点击保存</button>
            </div>
        </div>
    </div>
</div>
<#include "../common/footer.ftl"/>
<script type="text/javascript" src="/admin/js/perfect-scrollbar.min.js"></script>
<script type="text/javascript" src="/admin/js/main.min.js"></script>
<script type="text/javascript">
    function edit(url) {
        if ($("input[type='checkbox']:checked").length != 1) {
            showWarningMsg('请选择一条数据进行编辑！');
            return;
        }
        var id = $("input[type='checkbox']:checked").val();
        $("#edit-form-btn").attr("data-id",id);
        $("#edit-form-btn").attr("data-url",url);
        $("#myModal").modal('show');
    }
    $("#edit-form-btn").click(function(){
        var id=$(this).attr("data-id");
        var url=$(this).attr("data-url");
        var status=$("input[name='status']:checked").val();
        var option={};
        option.id=id;
        option.status=status;
        ajaxRequest(url,'POST',option,function(){
            showSuccessMsg("编辑成功",function () {
                window.location.reload();
            })
        })
    })
</script>
</body>
</html>