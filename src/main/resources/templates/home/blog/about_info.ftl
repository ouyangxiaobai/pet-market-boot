<!DOCTYPE html>
<html class="wide wow-animation" lang="en">
  <head>
    <title>宠物店-关于我们</title>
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
              <h2 class="breadcrumbs-custom-title">关于我们</h2>
              <h5 class="breadcrumbs-custom-text">Lorem ipsum dolor sit amet, consectetur adipiscing elit, sed do   <br class="d-none d-md-block">eiusmod tempor incididunt ut labore et dolore magna aliqua.</h5>
            </div>
          </div>
        </div>
        <div class="breadcrumbs-custom-footer">
          <div class="container">
            <ul class="breadcrumbs-custom-path">
              <li><a href="/home/index/index">首页</a></li>
              <li class="active">关于我们</li>
            </ul>
          </div>
        </div>
      </section>
      <!-- Section About-->
      <section class="section section-xl bg-default text-md-left">
        <div class="container">
          <div class="row row-40 row-md-60 justify-content-center align-items-xl-center">
            <div class="col-md-11 col-lg-6 col-xl-5">
              <!-- Quote Classic Big-->
              <article class="quote-classic-big text-uppercase inset-xl-right-30">
                <div class="heading-3 quote-classic-big-text">
                  <div class="q">${about.title!""}</div>
                </div>
              </article>
              <!-- Bootstrap tabs-->
              <div class="tabs-custom tabs-horizontal tabs-line" id="tabs-1">
                <!-- Nav tabs-->
                <div class="nav-tabs-wrap">
                  <ul class="nav nav-tabs">
                    <li class="nav-item" role="presentation"><a class="nav-link active" href="#tabs-1-1" data-toggle="tab">关于我们</a></li>
                    <li class="nav-item" role="presentation"><a class="nav-link" href="#tabs-1-2" data-toggle="tab">我们的使命</a></li>
                    <li class="nav-item" role="presentation"><a class="nav-link" href="#tabs-1-3" data-toggle="tab">我们的目标</a></li>
                  </ul>
                </div>
                <!-- Tab panes-->
                <div class="tab-content">
                  <div class="tab-pane fade show active" id="tabs-1-1">
                    <p>${about.aboutContent!""}</p>
                  </div>
                  <div class="tab-pane fade" id="tabs-1-2">
                    <p>${about.mission!""}</p>
                  </div>
                  <div class="tab-pane fade" id="tabs-1-3">
                    <p>${about.goals!""}</p>
                  </div>
                </div>
              </div>

            </div>
            <div class="col-md-11 col-lg-6 col-xl-7">
              <div class="slick-slider-1 inset-xl-left-35">
                <!-- Slick Carousel-->
                <div class="slick-slider carousel-parent" id="carousel-parent" data-items="1" data-autoplay="true" data-slide-effect="true" data-child="#child-carousel" data-for="#child-carousel">
                  <#list about.picture?split(";") as picture>
  <div class="item"><img src="/photo/view?filename=${picture}" alt="" style="width: 634px;height: 373px;"/>
  </div>
                  </#list>
                </div>
                <div class="slick-slider child-carousel slick-nav-1" id="child-carousel" data-items="2" data-sm-items="4" data-md-items="4" data-lg-items="4" data-xl-items="4" data-xxl-items="4" data-arrows="true" data-for="#carousel-parent">
                     <#list about.picture?split(";") as picture>
  <div class="item"><img src="/photo/view?filename=${picture}" alt="" style="width: 143px;height: 114px;"/>
  </div>
                     </#list>
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>
      <!-- Section History-->
      <section class="section section-fluid section-xl section-bottom-0 bg-image-2 section-relative">
        <div class="container-fluid">
          <h2>我们店历史</h2>
          <div class="slick-history">
            <!-- Slick Carousel-->
            <div class="slick-slider carousel-parent" id="carousel-parent-2" data-items="1" data-sm-items="2" data-md-items="2" data-lg-items="3" data-xl-items="3" data-xxl-items="4" data-autoplay="false" data-loop="false">
              <div class="item">
                <div class="box-info-classic">
                  <h4 class="box-info-classic-title">第一家宠物店开业</h4>
                  <p class="box-info-classic-text">新店开业生意一直惨淡</p>
                </div>
              </div>
              <div class="item">
                <div class="box-info-classic">
                  <h4 class="box-info-classic-title">宠物店装修</h4>
                  <p class="box-info-classic-text">慢慢有稳定的老客户资源</p>
                </div>
              </div>
              <div class="item">
                <div class="box-info-classic">
                  <h4 class="box-info-classic-title">第二家宠物店开业</h4>
                  <p class="box-info-classic-text">生意非常火爆,新老客户达到了十万人</p>
                </div>
              </div>
              <div class="item">
                <div class="box-info-classic">
                  <h4 class="box-info-classic-title">宠物店生意惨淡</h4>
                  <p class="box-info-classic-text">疫情原因店内人比较少,资源卖不出去</p>
                </div>
              </div>
              <div class="item">
                <div class="box-info-classic">
                  <h4 class="box-info-classic-title">宠物店店面升级</h4>
                  <p class="box-info-classic-text"> 提供更好的服务和空间供大家观看和购买</p>
                </div>
              </div>
            </div>
            <div class="slick-slider child-carousel" data-items="1" data-sm-items="2" data-md-items="2" data-lg-items="3" data-xl-items="3" data-xxl-items="4" data-arrows="true" data-for="#carousel-parent-2" data-loop="false" data-focus-select="false">
              <div class="item">
                <div class="heading-5 box-info-classic-year">2017</div>
              </div>
              <div class="item">
                <div class="heading-5 box-info-classic-year">2018</div>
              </div>
              <div class="item">
                <div class="heading-5 box-info-classic-year">2019</div>
              </div>
              <div class="item">
                <div class="heading-5 box-info-classic-year">2020</div>
              </div>
              <div class="item">
                <div class="heading-5 box-info-classic-year">2021</div>
              </div>
            </div>
          </div>
        </div>
      </section>
      <!-- Our team-->
      <section class="section section-xl bg-default">
        <div class="container">
          <h2>我们的团队</h2>
          <!-- Owl Carousel-->
          <div class="owl-carousel" data-items="1" data-sm-items="2" data-md-items="3" data-margin="30" data-dots="true" data-autoplay="false">
              <#list teamList as team>
                  <article class="team-classic"><a class="team-classic-figure" href="#"><img src="/photo/view?filename=${team.headPortrait}" alt="" style="width: 370px;height: 334px;" /></a>
                      <h4 class="team-classic-name"><a href="#">${team.name}</a></h4>
                      <p class="team-classic-text">${team.content}</p>
                  </article>
              </#list>
          </div>
        </div>
      </section>
      <!-- Counter Modern-->
      <section class="section section-xxl bg-primary">
        <div class="container">
          <div class="row row-30 justify-content-center">
            <div class="col-6 col-sm-3">
              <div class="counter-modern">
                <h2 class="counter-modern-number"><span class="counter">${goodsTotal}</span>
                </h2>
                <div class="counter-modern-decor"></div>
                <h5 class="counter-modern-title">商品总数 <br class="d-none d-sm-block"> </h5>
              </div>
            </div>
            <div class="col-6 col-sm-3">
              <div class="counter-modern">
                <h2 class="counter-modern-number"><span class="counter">${accountTotal}</span>
                </h2>
                <div class="counter-modern-decor"></div>
                <h5 class="counter-modern-title">用户总数 <br class="d-none d-sm-block"></h5>
              </div>
            </div>
            <div class="col-6 col-sm-3">
              <div class="counter-modern">
                <h2 class="counter-modern-number"><span class="counter">${teamTotal}</span>
                </h2>
                <div class="counter-modern-decor"></div>
                <h5 class="counter-modern-title">团队人数 <br class="d-none d-sm-block"></h5>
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