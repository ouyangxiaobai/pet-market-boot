<!DOCTYPE html>
<html class="wide wow-animation" lang="en">
  <head>
    <title>宠物店-新闻详情</title>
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
              <h2 class="breadcrumbs-custom-title">新闻详情</h2>
            </div>
          </div>
        </div>
        <div class="breadcrumbs-custom-footer">
          <div class="container">
            <ul class="breadcrumbs-custom-path">
              <li><a href="/home/index/index">首页</a></li>
              <li><a href="/home/blog/list">新闻列表</a></li>
              <li class="active">新闻详情</li>
            </ul>
          </div>
        </div>
      </section>
      <!-- Section Shop-->
      <section class="section section-xl bg-default text-md-left">
        <div class="container">
          <div class="row row-50 row-md-60">
            <div class="col-lg-8 col-xl-9">
              <div class="inset-xl-right-100">
                <div class="row row-50 row-md-60 row-lg-80">
                  <div class="col-12">
                    <article class="post post-modern box-xxl">
                      <div class="post-modern-panel">
                        <div><a class="post-modern-tag" href="#">${blog.blogCategory.name}</a></div>
                        <div>
                          <time class="post-modern-time" datetime="2020-09-08">${blog.createTime}</time>
                        </div>
                      </div>
                      <h3 class="post-modern-title">${blog.title}</h3>
                      <div class="post-modern-figure"><img src="/photo/view?filename=${blog.picture}" alt="" style="width: 800px;height: 394px;" />
                      </div>
                      <p class="post-modern-text">
                          ${blog.content}
                      </p>
                    </article>
                    <!-- Quote Classic-->
                    <article class="quote-classic quote-classic-2">
                      <div class="quote-classic-text">
                        <div class="q">
                        ${blog.summary}
                        </div>
                      </div>
                    </article>

                  </div>

                </div>
              </div>
            </div>
            <div class="col-lg-4 col-xl-3">
              <div class="aside row row-30 row-md-50 justify-content-md-between">
                <div class="aside-item col-12">
                  <div class="team-info box-sm"><a class="team-info-figure" href="#">
                      <img src="/photo/view?filename=${blog.user.headPic}" alt="" width="123" height="123"/></a>
                    <h6 class="team-info-title"><a href="#">${blog.user.username}</a></h6>
                    <p class="team-info-text">联系我:${blog.user.email}</p>
                  </div>
                </div>

                <div class="aside-item col-sm-6 col-lg-12">
                  <h6 class="aside-title">最新新闻</h6>
                  <div class="row row-20 row-lg-30 gutters-10">
                      <#if newBlogList?size gt 0>
                        <#list newBlogList as blogs>
<div class="col-6 col-lg-12">
    <!-- Post Minimal-->
    <article class="post post-minimal">
        <div class="unit unit-spacing-sm flex-column flex-lg-row align-items-lg-center">
            <div class="unit-left"><a class="post-minimal-figure" href="/home/blog/detail?id=${blogs.id}">
                <img src="/photo/view?filename=${blogs.picture}" alt="" style="width: 106px;height: 104px;" />
            </a></div>
            <div class="unit-body">
                <p class="post-minimal-title"><a href="/home/blog/detail?id=${blogs.id}">
                   ${blogs.title}</a></p>
                <div class="post-minimal-time">
                    <time datetime="2020-03-15">${blogs.createTime}</time>
                </div>
            </div>
        </div>
    </article>
</div>

                        </#list>
                      </#if>

                  </div>
                </div>

              </div>
            </div>
          </div>
        </div>
      </section>

      <#include "../common/footer.ftl"/>
    </div>
    <div class="snackbars" id="form-output-global"></div>
    <#include "../common/footer-js.ftl"/>
  </body>
</html>