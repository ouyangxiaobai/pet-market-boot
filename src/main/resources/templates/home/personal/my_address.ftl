<!DOCTYPE html>
<html class="wide wow-animation" lang="en">
  <head>
    <title>宠物店-我的收货地址</title>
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
              <h2 class="breadcrumbs-custom-title">我的收货地址</h2>
            </div>
          </div>
        </div>
        <div class="breadcrumbs-custom-footer">
          <div class="container">
            <ul class="breadcrumbs-custom-path">
              <li><a href="/home/index/index">首页</a></li>
              <li><a href="#">个人中心</a></li>
              <li class="active">我的收货地址</li>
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
                <h3>添加收货地址</h3>
                <!-- RD Mailform-->
                <form class="rd-form rd-mailform" id="add-address-form">
                  <div class="form-wrap">
                    <input class="form-input" id="add-name" type="text" name="name" data-constraints="@Required"/>
                    <label class="form-label" for="add-name">收件人姓名</label>
                  </div>
                  <div class="form-wrap">
                    <input class="form-input" id="add-phone" type="text" name="phone" data-constraints="@Required"/>
                    <label class="form-label" for="add-phone">收件人手机号</label>
                  </div>
                 <div class="form-wrap">
                    <label class="form-label" for="add-address"></label>
                      <textarea class="form-input" id="add-addres" placeholder="请填写收货地址" name="addres" data-constraints="@Required"></textarea>
                  </div>
                  <button class="button button-lg button-primary button-zakaria" type="button" id="add-address-btn">添加</button>
                </form>
              </div> 
            </div>

          </div>
        </div>
      </section>
        <section class="section section-md bg-default">
            <div class="container">
                <div class="table-custom-responsive">
                    <table class="table-custom table-custom-striped table-custom-primary">
                        <thead>
                        <tr>
                            <th>收货人名称</th>
                            <th>收货人电话</th>
                            <th>收货地址</th>
                            <th>操作</th>
                        </tr>
                        </thead>
                        <tbody>
                        <#list addressList as address>
                        <tr>
                            <td>${address.name}</td>
                            <td>${address.phone}</td>
                            <td>${address.addres}</td>
                            <td><a href="/home/personal/delete_address?id=${address.id}">删除</a></td>
                        </tr>
                        </#list>

                        </tbody>
                    </table>
                </div>
            </div>
        </section>
        <#include "../common/footer.ftl"/>
    </div>
    <div class="snackbars" id="form-output-global"></div>
  <#include "../common/footer-js.ftl"/>
  <script type="text/javascript">
      $("#add-address-btn").click(function(){
          var name=$("#add-name").val();
          var address=$("#add-address").val();
          var phone=$("#add-phone").val();
          if(name==""){
              alert("请填写收件人名称");
              return;
          }
          if(phone==""){
              alert("请填写手机号");
              return;
          }
          if(address==""){
              alert("请填写收件地址");
              return;
          }
          var data=$("#add-address-form").serialize();
          ajaxRequest('/home/personal/add_address','POST',data,function(){
              window.location.reload();
          })
      })
  </script>
  </body>
</html>