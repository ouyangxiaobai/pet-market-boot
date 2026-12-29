<!DOCTYPE html>
<html class="wide wow-animation" lang="en">
  <head>
    <title>宠物店-登录/注册页面</title>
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
              <h2 class="breadcrumbs-custom-title">登录和注册</h2>
            </div>
          </div>
        </div>
        <div class="breadcrumbs-custom-footer">
          <div class="container">
            <ul class="breadcrumbs-custom-path">
              <li><a href="/home/index/index">首页</a></li>
              <li class="active">登录和注册</li>
            </ul>
          </div>
        </div>
      </section>
      <!-- Forms-->
      <section class="section section-xxl bg-default text-md-left">
        <div class="container">
          <div class="row row-40 justify-content-center justify-content-md-between">
            <div class="col-sm-10 col-md-5 col-xl-6">
              <div class="inset-xl-right-70">
                <h3>登录</h3>
                <!-- RD Mailform-->
                <form class="rd-form rd-mailform" data-form-output="form-output-global" data-form-type="contact" method="post"  id="login-form">
                  <div class="form-wrap">
                    <input class="form-input" id="login-username" type="text" name="username" data-constraints="@Required"/>
                    <label class="form-label" for="login-username">用户名</label>
                  </div>
                    <div class="form-wrap">
                        <input class="form-input" id="login-password" type="password"  name="password" data-constraints="@Required">
                        <label class="form-label" for="login-password">密码</label>
                    </div>
                    <div class="form-wrap">
                        <div class="col-xs-7">
                            <input class="form-input" maxlength="4" placeholder="验证码" tips="请填验证码" name="cpacha" id="login-cpacha" type="text" data-constraints="@Required">
                        </div>
                        <div class="col-xs-5">
                            <img src="/cpacha/generate_cpacha?vl=4&fs=25&w=128&h=40&method=home_login" class="pull-right" id="captcha" style="cursor: pointer;" onclick="this.src=this.src+'&d='+Math.random();" title="点击刷新" alt="captcha">
                        </div>
                    </div>
                  <button class="button button-lg button-primary button-zakaria" id="login-submit-btn" type="button">登录</button>
                </form>
                 <a href="#" id="forget-password">忘记密码?</a>
              </div>
            </div>
     <div class="col-sm-10 col-md-6">
              <div class="inset-xl-right-50">
                <h3>注册</h3>
                <form class="rd-form rd-mailform" id="register-form">
                  <div class="form-wrap">
                    <input class="form-input" id="registe-rname" type="text" name="username"  data-constraints="@Required">
                    <label class="form-label" for="registe-rname">用户名</label>
                  </div>
                  <div class="form-wrap">
                    <input class="form-input" id="register-password" type="password"  name="password" data-constraints="@Required">
                    <label class="form-label" for="register-password">密码</label>
                  </div>
                    <div class="form-wrap">
                        <input class="form-input" id="repassword" type="password"   data-constraints="@Required">
                        <label class="form-label" for="repassword">确认密码</label>
                    </div>
                    <div class="form-wrap">
                        <input class="form-input" id="register-mobile" type="text" name="mobile"  data-constraints="@Required">
                        <label class="form-label" for="register-mobile">手机号</label>
                    </div>
                    <div class="form-wrap">
                        <input class="form-input" id="register-email" type="text" name="email"  data-constraints="@Email">
                        <label class="form-label" for="register-email">邮箱</label>
                    </div>
                    <div class="form-wrap">
                        <div class="col-xs-7">
                            <input class="form-input" maxlength="4" placeholder="验证码" tips="请填验证码" name="cpacha" id="cpacha" type="text" data-constraints="@Required">
                        </div>
                        <div class="col-xs-5">
                            <img src="/cpacha/generate_cpacha?vl=4&fs=25&w=128&h=40&method=home_register" class="pull-right" id="captcha" style="cursor: pointer;" onclick="this.src=this.src+'&d='+Math.random();" title="点击刷新" alt="captcha">
                        </div>
                    </div>
                  <div class="group-sm group-middle group-button-1">
                    <button class="button button-lg button-primary button-zakaria" id="register-submit-btn" type="button">注册</button>
                  </div>
                </form>
              </div>
            </div>
          </div>
        </div>
      </section>
  <#include "../common/footer.ftl"/>
    </div>
    <div class="snackbars" id="form-output-global"></div>
    <!-- Modal -->
    <div class="modal fade" id="forget-password-modal" tabindex="-1" aria-labelledby="exampleModalLabel" aria-hidden="true">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="exampleModalLabel">忘记密码</h5>
                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                        <span aria-hidden="true">&times;</span>
                    </button>
                </div>
                <div class="modal-body">
                    <form class="rd-form rd-mailform" data-form-output="form-output-global" data-form-type="contact"  id="forget-password-form">
                        <div class="form-wrap">
                            <input class="form-input" id="forget-mobile" type="text" name="mobile" placeholder="请填写手机号" data-constraints="@Required">
                            <label class="form-label" for="forget-mobile">手机号</label>
                        </div>
                        <div class="form-wrap">
                            <input class="form-input" id="forget-email" type="text" name="email" placeholder="请填写邮箱" data-constraints="@Email">
                            <label class="form-label" for="forget-email">邮箱</label>
                        </div>
                        <div class="form-wrap">
                            <input class="form-input" id="forget-pwd" type="password"  name="password" data-constraints="@Required">
                            <label class="form-label" for="forget-pwd">新密码</label>
                        </div>
                        <div class="form-wrap">
                            <input class="form-input" id="forget-repassword" type="password"  data-constraints="@Required">
                            <label class="form-label" for="forget-repassword">确认密码</label>
                        </div>
                    </form>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-dismiss="modal">关闭</button>
                    <button type="button" class="btn btn-primary" id="forget-form-submit-btn">保存</button>
                </div>
            </div>
        </div>
    </div>
    <#include "../common/footer-js.ftl"/>
  <script type="text/javascript">
      //注册按钮
      $("#register-submit-btn").click(function(){
          if(!checkRule()){
            showWarningMsg("请输入检查你输入的数据");
            return ;
          }
          var password=$("#register-password").val();
          var repassword=$("#repassword").val();
          if(password!=repassword){
              showWarningMsg("两次密码不一致");
              return;
          }
       var data=$("#register-form").serialize();
          ajaxRequest('/home/index/register','POST',data,function(result){
              showSuccessMsg("注册成功",function () {
                  window.location.reload();
              });

          })
      });

      //登录提交按钮
      $("#login-submit-btn").click(function(){
          var username=$("#login-username").val();
          var password=$("#login-password").val();
          var cpacha=$("#login-cpacha").val();
          if(username==""){
              showWarningMsg("请填写用户名");
              return;
          }
          if(password==""){
              showWarningMsg("请填写密码");
              return;
          }
          if(cpacha==""){
              showWarningMsg("请填写验证码");
              return;
          }
          var data=$("#login-form").serialize();
          ajaxRequest('/home/index/login','POST',data,function(){
              showSuccessMsg("登录成功",function () {
                  window.location.href="/home/index/index";
              });
          });
      })

      //忘记密码
      $("#forget-password").click(function(){
        $("#forget-password-modal").modal('show');
      })

      //忘记密码表单提交
      $("#forget-form-submit-btn").click(function(){
          var mobile=$("#forget-mobile").val();
          var email=$("#forget-email").val();
          var password=$("#forget-pwd").val();
          if(mobile==""){
              showWarningMsg("请填写手机号");
              return;
          }
          if(email==""){
              showWarningMsg("请填写邮箱");
              return;
          }
          if(password==""){
              showWarningMsg("请填写密码");
              return;
          }
          var repassword=$("#forget-repassword").val();
          if(repassword!=password){
              showWarningMsg("两次密码不一致");
              return;
          }
          var data=$("#forget-password-form").serialize();
          ajaxRequest('/home/index/forget_password','POST',data,function(result){
              showSuccessMsg("找回成功",function () {
                  window.location.reload();
              })
          })

      })
  </script>
  </body>
</html>