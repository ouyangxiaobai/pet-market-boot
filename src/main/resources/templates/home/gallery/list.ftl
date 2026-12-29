<!DOCTYPE html>
<html class="wide wow-animation" lang="en">
  <head>
    <title>宠物店-照片库</title>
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
                      <h2 class="breadcrumbs-custom-title">我的照片库</h2>
                  </div>
              </div>
          </div>
          <div class="breadcrumbs-custom-footer">
              <div class="container">
                  <ul class="breadcrumbs-custom-path">
                      <li><a href="/home/index/index">首页</a></li>
                      <li class="active">我的照片库</li>
                  </ul>
              </div>
          </div>
      </section>
      <section class="section section-xl bg-default">
          <div class="container isotope-wrap">
              <div class="isotope-filters">
                  <button class="isotope-filters-toggle button button-sm button-icon button-icon-right button-default-outline" data-custom-toggle=".isotope-filters-list" data-custom-toggle-disable-on-blur="true"><span class="icon mdi mdi-chevron-down"></span>Filter</button>
                  <div class="isotope-filters-list-wrap">
                      <ul class="isotope-filters-list">
                          <li><a class="active" href="#" data-isotope-filter="*">全部</a></li>
                          <#list categoryList as category>
                      <li><a href="#" data-isotope-filter="Type ${category.id}">${category.name}</a></li>
                          </#list>
                      </ul>
                  </div>
              </div>
              <div class="row row-30 isotope" data-lightgallery="group">

                  <#list pageBean.content as goods>
                         <div class="col-sm-6 col-lg-4 isotope-item" data-filter="Type ${goods.petCategory.id}">
                             <!-- Thumbnail Classic-->
                             <article class="thumbnail-classic">
                                 <div class="thumbnail-classic-figure">
                                     <img src="/photo/view?filename=${goods.coverPicture}" alt="" style="width: 370px;height: 315px;" />
                                 </div>
                                 <div class="thumbnail-classic-caption">
                                     <div>
                                         <h5 class="thumbnail-classic-title"><a href="/home/shop/shop_detail?id=${goods.id}">${goods.name}</a></h5>
                                         <div class="thumbnail-classic-price">$${goods.price}</div>
                                         <div class="thumbnail-classic-button-wrap">
                                             <div class="thumbnail-classic-button">
                                                 <a class="button button-secondary button-zakaria fl-bigmug-line-search74" href="/photo/view?filename=${goods.coverPicture}" data-lightgallery="item">
                                                     <img src="/photo/view?filename=${goods.coverPicture}" alt="" width="370" height="315"/></a></div>
                                         </div>
                                     </div>
                                 </div>
                             </article>
                         </div>

                  </#list>


                  <div class="col-1"></div>
              </div>
          </div>
      </section>
      <nav aria-label="Page navigation example">
              <#if pageBean.total gt 0>
                  <ul class="pagination">
                      <#if pageBean.currentPage == 1>
                          <li class="page-item"><a class="page-link" href="#">Previous</a></li>
                      <#else>
                 <li class="page-item"><a class="page-link" href="gallery_list?currentPage=1">Next</a></li>
                      </#if>
<#list pageBean.currentShowPage as showPage>
  <#if pageBean.currentPage == showPage>
                  <li class="page-item active"><a class="page-link" href="#">${showPage}</a></li>
  <#else>
                  <li class="page-item"><a class="page-link" href="gallery_list?currentPage=${showPage}">${showPage}</a></li>
  </#if>
</#list>
                       <#if pageBean.currentPage == pageBean.totalPage>
                  <li class="page-item disabled"><a class="page-link" href="#">Next</a></li>
                       <#else>
                  <li class="page-item"><a class="page-link" href="gallery_list?currentPage=${pageBean.totalPage}">Next</a></li>
                       </#if>
                      <li class="page-item"><a class="page-link">共${pageBean.totalPage}页,${pageBean.total}条数据</a></li>
                  </ul>
              </#if>
      </nav>
  </div>
      <#include "../common/footer.ftl"/>
    <#include "../common/footer-js.ftl"/>
  </body>
</html>