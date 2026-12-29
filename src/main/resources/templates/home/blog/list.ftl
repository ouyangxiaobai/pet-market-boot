<!DOCTYPE html>
<html class="wide wow-animation" lang="en">
  <head>
    <title>宠物店-新闻列表</title>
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
      <!-- Page Header-->
      <#include "../common/header.ftl"/>
      <section class="breadcrumbs-custom">
        <div class="parallax-container" data-parallax-img="/home/images/breadcrumbs-bg.jpg">
          <div class="breadcrumbs-custom-body parallax-content context-dark">
            <div class="container">
              <h2 class="breadcrumbs-custom-title">新闻列表</h2>
            </div>
          </div>
        </div>
        <div class="breadcrumbs-custom-footer">
          <div class="container">
            <ul class="breadcrumbs-custom-path">
              <li><a href="/home/index/index">首页</a></li>
              <li class="active">新闻列表</li>
            </ul>
          </div>
        </div>
      </section>
      <!-- Button Sizes-->
      <section class="section section-xl bg-default">
        <div class="container">
          <div class="row row-30">
              <#list pageBean.content as blog>
                  <div class="col-sm-6 col-lg-4">
                      <!-- Post Classic-->
                      <article class="post post-classic box-md">
                          <a class="post-classic-figure" href="/home/blog/detail?id=${blog.id}">
                              <img src="/photo/view?filename=${blog.picture}" alt="" style="width: 370px;height: 239px;" /></a>
                          <div class="post-classic-content">
                              <div class="post-classic-time">
                                  <time datetime="2020-08-09">${blog.createTime}</time>
                              </div>
                              <h5 class="post-classic-title"><a href="/home/blog/detail?id=${blog.id}">${blog.title}</a></h5>
                              <p class="post-classic-text">${blog.summary}</p>
                          </div>
                      </article>
                  </div>
              </#list>
          </div>
          <div class="pagination-wrap">
            <!-- Bootstrap Pagination-->
            <nav aria-label="Page navigation">

                <#if pageBean.total gt 0>
                <ul class="pagination ">
                  <#if pageBean.currentPage == 1>
                  <li class="page-item " ><a class="page-link">«</a></li>
                  <#else>
                  <li class="disabled"><a class="page-link" href="list?currentPage=1">«</a></li>
                  </#if>
                  <#list pageBean.currentShowPage as showPage>
                    <#if pageBean.currentPage == showPage>
                  <li class="page-item active"><a class="page-link" href="#">${showPage}</a></li>
                    <#else>
                  <li class="page-item"><a class="page-link" href="list?currentPage=${showPage}">${showPage}</a></li>
                    </#if>
                  </#list>
                  <#if pageBean.currentPage == pageBean.totalPage>
                  <li class="disabled"><a class="page-link" >»</a></li>
                  <#else>
                  <li><a  class="page-link" href="list?currentPage=${pageBean.totalPage}">»</a></li>
                  </#if>
                    <li><span>共${pageBean.totalPage}页,${pageBean.total}条数据</span></li>
                </ul>
                </#if>
            </nav>
          </div>
        </div>
      </section>

      <#include "../common/footer.ftl"/>
    </div>
    <div class="snackbars" id="form-output-global"></div>
   <#include "../common/footer-js.ftl"/>
  </body>
</html>