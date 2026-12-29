<!DOCTYPE html>
<html class="wide wow-animation" lang="en">
  <head>
    <title>宠物点-我的收藏</title>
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
              <h2 class="breadcrumbs-custom-title">我收藏的商品</h2>
            </div>
          </div>
        </div>
        <div class="breadcrumbs-custom-footer">
          <div class="container">
            <ul class="breadcrumbs-custom-path">
              <li><a href="/home/index/index">首页</a></li>
              <li><a href="/home/personal/personal_info?id=${ylrc_home.id}">个人中心</a></li>
              <li class="active">我收藏的商品</li>
            </ul>
          </div>
        </div>
      </section>

        <section class="section section-md bg-default">
            <div class="container">
                <div class="table-custom-responsive">
                    <table class="table-custom table-custom-striped table-custom-primary">
                        <thead>
                        <tr>
                            <th>商品图片</th>
                            <th>商品名称</th>
                            <th>商品价格</th>
                            <th>商品库存</th>
                            <th>操作</th>
                        </tr>
                        </thead>
                        <tbody>
                        <#list collectList as collect>
                        <tr>
                            <td><img src="/photo/view?filename=${collect.petGoods.coverPicture}" style="width: 150px;height: 150px;"/></td>
                            <td>${collect.petGoods.name}</td>
                            <td>${collect.petGoods.price}</td>
                            <td>${collect.petGoods.stock}</td>
                            <td><a href="/home/personal/delete_collect?id=${collect.id}">删除</a></td>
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

  </script>
  </body>
</html>