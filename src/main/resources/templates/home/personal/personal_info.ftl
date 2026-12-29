<!DOCTYPE html>
<html class="wide wow-animation" lang="en">
  <head>
    <title>宠物店-个人信息</title>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, height=device-height, initial-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
   <#include "../common/header-css.ftl"/>
    <style>.ie-panel{display: none;background: #212121;padding: 10px 0;box-shadow: 3px 3px 5px 0 rgba(0,0,0,.3);clear: both;text-align:center;position: relative;z-index: 1;} html.ie-10 .ie-panel, html.lt-ie-10 .ie-panel {display: block;}</style>
  </head>
  <body>
    <div class="ie-panel"><a href=""><img src="/home/images/ie8-panel/warning_bar_0000_us.jpg" height="42" width="820" alt="You are using an outdated browser. For a faster, safer browsing experience, upgrade for free today."></a></div>
    <div class="preloader">
      <div class="preloader-body">
        <div class="cssload-bell">
          <div class="cssload-circle">
            <div class="cssload-inner"></div>
          </div>
          <div class="cssload-circle">
            <div class="cssload-inner"></div>
          </div>
          <div class="cssload-circle">
            <div class="cssload-inner"></div>
          </div>
          <div class="cssload-circle">
            <div class="cssload-inner"></div>
          </div>
          <div class="cssload-circle">
            <div class="cssload-inner"></div>
          </div>
        </div>
      </div>
    </div>
    <div class="page">
      <#include "../common/header.ftl"/>
      <section class="breadcrumbs-custom">
        <div class="parallax-container" data-parallax-img="/home/images/breadcrumbs-bg.jpg">
          <div class="breadcrumbs-custom-body parallax-content context-dark">
            <div class="container">
              <h2 class="breadcrumbs-custom-title">个人信息</h2>
            </div>
          </div>
        </div>
        <div class="breadcrumbs-custom-footer">
          <div class="container">
            <ul class="breadcrumbs-custom-path">
              <li><a href="/home/index/index">首页</a></li>
              <li class="active">个人信息</li>
            </ul>
          </div>
        </div>
      </section>
      <!-- Get in touch-->
      <section class="section section-xl bg-default text-md-left">
        <div class="container">
          <div class="title-classic">
            <h3 class="title-classic-title">用户名:${account.username}</h3>
          </div>
          <form class="rd-form rd-mailform" data-form-output="form-output-global" data-form-type="contact" method="post"  id="personal-add-form">
              <input  type="hidden" name="headPic" id="headPic" value="${account.headPic!""}" />
              <input type="file" id="select-file" style="display:none;" onchange="upload('show-picture-img','headPic')">
              <div class="row row-20 row-md-30">
              <div class="col-lg-8">
                  <#if account.headPic??>
                   <img src="/photo/view?filename=${account.headPic}" id="show-picture-img" class="img-thumbnail" alt="" style="width: 400px;">
                  <#else>
                   <img src="/home/images/about-1-370x276.jpg" id="show-picture-img" class="img-thumbnail" alt="" style="width: 400px;">
                  </#if>
                  <div class="row row-20 row-md-30">
                    <div class="col-sm-6">
                    <div class="form-wrap">
                        <input class="form-input" id="add-mobile" value="${account.mobile}" type="text" name="mobile" data-constraints="@Required"/>
                      <label class="form-label" for="add-mobile">手机号</label>
                    </div>
                  </div>
                  <div class="col-sm-6">
                    <div class="form-wrap">
                      <input class="form-input" id="add-email" value="${account.email}" type="email" name="email" data-constraints="@Email @Required"/>
                      <label class="form-label" for="add-email">邮箱</label>
                    </div>
                  </div>

                    <div class="col-sm-6">
                        <div class="form-wrap">
                            <input class="form-input" id="add-balacen" value="用户余额:${account.balance}" readonly/>
                            <label class="form-label" for="add-balacen">用户余额</label>
                        </div>
                    </div>

                    <div class="col-sm-6">
                        <div class="custom-control custom-radio custom-control-inline">
                            <input class="form-check-input" type="radio" name="sex" id="exampleRadios1" value="0" <#if ylrc_home.sex==0>checked</#if> >
                            <label class="form-check-label" for="exampleRadios1">
                                未知
                            </label>
                        </div>
                        <div class="custom-control custom-radio custom-control-inline">
                            <input class="form-check-input" type="radio" name="sex" id="exampleRadios2" value="1" <#if ylrc_home.sex==1>checked</#if> >
                            <label class="form-check-label" for="exampleRadios2">
                                男
                            </label>
                        </div>
                        <div class="custom-control custom-radio custom-control-inline">
                            <input class="form-check-input" type="radio" name="sex" id="exampleRadios3" value="2" <#if ylrc_home.sex==2>checked</#if>>
                            <label class="form-check-label" for="exampleRadios3">
                                女
                            </label>
                        </div>
                    </div>

                </div>
              </div>

            </div>
            <button class="button button-lg button-primary" id="info-add-btn" type="button">保存</button>
          </form>
        </div>
      </section>

        <section class="section section-xl bg-default text-md-left">
            <div class="container">
                <div class="title-classic">
                    <h3 class="title-classic-title">用户充值</h3>
                    <p class="big">如果余额不足可以来这里充值哦！</p>
                </div>
                <form class="rd-form rd-mailform" data-form-output="form-output-global" data-form-type="contact" method="post" >
                    <div class="row row-20 row-md-30">
                        <div class="col-lg-8">
                            <div class="row row-20 row-md-30">
                                <div class="col-sm-6">
                                    <div class="form-wrap">
                                        <input class="form-input" id="add-amount" value="0" type="number" min="0" max="1000" name="balance" data-constraints="@Numeric"/>
                                        <label class="form-label" for="add-amount">充值金额</label>
                                    </div>
                                </div>
                            </div>
                        </div>

                    </div>
                    <button class="button button-lg button-primary" id="add-balance-btn" type="button">保存</button>
                </form>
            </div>
        </section>


        <section class="section section-xl bg-default text-md-left">
            <div class="container">
                <div class="title-classic">
                    <h3 class="title-classic-title">修改密码</h3>
                    <p class="big">每个月建议修改一次密码,确保安全！</p>
                </div>
                <form class="rd-form rd-mailform" data-form-output="form-output-global" data-form-type="contact" method="post" >
                    <div class="row row-20 row-md-30">
                        <div class="col-lg-8">
                            <div class="row row-20 row-md-30">
                                <div class="col-sm-6">
                                    <div class="row row-20 row-md-30">
                                        <div class="col-sm-6">
                                            <div class="form-wrap">
                                                <input class="form-input" id="old-password" value="" type="password" name="password" data-constraints="@Required"/>
                                                <label class="form-label" for="old-password">旧密码</label>
                                            </div>
                                        </div>
                                        <div class="col-sm-6">
                                            <div class="form-wrap">
                                                <input class="form-input" id="new-password" value="" type="password" name="newPassword" data-constraints="@Required"/>
                                                <label class="form-label" for="new-password">新密码</label>
                                            </div>
                                        </div>
                                        <div class="col-sm-6">
                                            <div class="form-wrap">
                                                <input class="form-input" id="repassword" value="" type="password"  data-constraints="@Required"/>
                                                <label class="form-label" for="repassword">确认密码</label>
                                            </div>
                                        </div>
                                </div>
                            </div>
                        </div>
                    </div>
                    <button class="button button-lg button-primary" id="edit-password-btn" type="button">确定</button>
                </form>
            </div>
        </section>
     <#include "../common/footer.ftl"/>
    </div>
    <div class="snackbars" id="form-output-global"></div>
   <#include "../common/footer-js.ftl"/>
  <script type="text/javascript">
      //修改个人信息
      $("#info-add-btn").click(function(){
          //获取手机号
        var mobile=$("#add-mobile").val();
        //获取邮箱
        var email=$("#add-email").val();
        //分别判空
        if(mobile==""){
            showWarningMsg("请填写手机号");
            return;
        }
          if(email==""){
              showWarningMsg("请填写邮箱");
              return;
          }
          //获取个人信息的所有数据 这里就是你修改的数据
          var data= $("#personal-add-form").serialize();
          ajaxRequest('/home/personal/edit_personal',"POST",data,function(result){
              showSuccessMsg("修改个人信息成功",function () {
                  window.location.reload();
              })
          })
      })

      //充值金额操作
      $("#add-balance-btn").click(function(){
          var amount=$("#add-amount").val();
          ajaxRequest("/home/personal/recharge_amount",'POST',{balance:amount},function(){
              showSuccessMsg("充值成功",function () {
                  window.location.reload();
              })
          })
      })

      //监听上传图片按钮
      $("#show-picture-img").click(function(){
          $("#select-file").click();
      });

      //修改密码操作
      $("#edit-password-btn").click(function(){
          var oldPassword=$("#old-password").val();
          var newPassword=$("#new-password").val();
          var repassword=$("#repassword").val();
          if(oldPassword==""){
              showWarningMsg("请填写旧密码");
              return ;
          }
          if(newPassword==""){
              showWarningMsg("请填写新密码");
              return ;
          }
          if(newPassword!=repassword){
              showWarningMsg("两次密码不一致");
              return ;
          }
          var option={};
          option.oldPassword=oldPassword;
          option.newPassword=newPassword;
          ajaxRequest('/home/personal/edit_password','POST',option,function(result){
              showWarningMsg("密码修改成功",function(){
                  window.location.reload();
              })
          })
      })
  </script>
  </body>
</html>