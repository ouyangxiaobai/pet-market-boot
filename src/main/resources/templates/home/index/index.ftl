<!DOCTYPE html>
<html class="wide wow-animation" lang="en">
  <head>
    <title>宠物店-首页</title>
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
      <!-- Main screen-->
      <section class="section section-xxl bg-primary context-dark bg-position-1 bg-ovrlay" style="background-image: url('/home/images/home-bg-1.jpg')">
        <div class="container">
          <div class="row justify-content-start">
            <div class="col-xl-7 col-md-8 text-left">
              <h1 class="lt-spacing-normal" data-caption-animate="fadeInLeft" data-caption-delay="100">懒羊羊宠物店</h1>
              <h3 class="lt-spacing-75 offset-top-10 text-transform-uppercase heading-devider"> 让你的宠物开心 </h3>
              <h4 class="lt-spacing-100 offset-top-25 font-weight-regular" data-caption-animate="fadeInLeft" data-caption-delay="400"> 我们的宠物店重视产品和服务的质量、舒适性和个性化 </h4>
              <div class="button-wrap" data-caption-animate="fadeInLeft" data-caption-delay="550"><a class="button button-lg button-primary" href="/home/shop/list">去购物</a></div>
            </div>
          </div>
        </div>
      </section>
      <!-- About Us-->
      <section class="section section-xl section-last bg-default">
        <div class="container">
          <h2 class="wow fadeScale">最新产品</h2>
          <!-- Owl Carousel-->
          <div class="owl-carousel owl-style-8" data-loop="false" data-items="1" data-sm-items="2" data-lg-items="3" data-margin="30" data-dots="true" data-mouse-drag="false">
           <#if newGoodsList??>
               <#list newGoodsList as goods>
                <article class="box-info-modern wow slideInUp" data-wow-delay=".1s">
                    <a class="box-info-modern-figure link-img" href="/home/shop/shop_detail?id=${goods.id}">
                        <img src="/photo/view?filename=${goods.coverPicture}" alt="" style="width: 370px;height: 276px;" />
                    </a>
                    <h4 class="box-info-modern-title"><a href="/home/shop/shop_detail?id=${goods.id}">${goods.name}</a></h4>
                    <a class="box-info-modern-link" href="/home/shop/shop_detail?id=${goods.id}">more</a>
                </article>
               </#list>
           </#if>
          </div>
        </div>
      </section>
        <!-- Section Services-->
        <section class="section section-xl bg-default">
            <div class="container">
                <div class="row row-30 box-ordered">
                    <div class="col-sm-6 col-lg-3">
                        <article class="box-icon-modern">
                            <div class="box-icon-modern-header">
                                <div class="box-icon-classic-icon"><img src="/home/images/icon-01-50x50.png" alt="" width="50" height="50"/>
                                </div>
                            </div>
                            <h4 class="box-icon-modern-title"><a href="#">梳毛理发</a></h4>
                            <p class="box-icon-modern-text">每个月到店可以免费给宠物理发，宠物要每个月都要理发梳毛一次,这样才能保证宠物身上不会起跳骚</p>
                        </article>
                    </div>
                    <div class="col-sm-6 col-lg-3">
                        <article class="box-icon-modern">
                            <div class="box-icon-modern-header">
                                <div class="box-icon-classic-icon"><img src="/home/images/icon-02-50x42.png" alt="" width="50" height="42"/>
                                </div>
                            </div>
                            <h4 class="box-icon-modern-title"><a href="#">宠物酒店</a></h4>
                            <p class="box-icon-modern-text">我们提供的有免费的宠物酒店可以为到店的宠物入住</p>
                        </article>
                    </div>
                    <div class="col-sm-6 col-lg-3">
                        <article class="box-icon-modern">
                            <div class="box-icon-modern-header">
                                <div class="box-icon-classic-icon"><img src="/home/images/icon-03-48x50.png" alt="" width="48" height="50"/>
                                </div>
                            </div>
                            <h4 class="box-icon-modern-title"><a href="#">宠物寄养</a></h4>
                            <p class="box-icon-modern-text">每年可以免费提供一次店内寄养，期限最高30天 </p>
                        </article>
                    </div>
                    <div class="col-sm-6 col-lg-3">
                        <article class="box-icon-modern">
                            <div class="box-icon-modern-header">
                                <div class="box-icon-classic-icon"><img src="/home/images/icon-04-42x50.png" alt="" width="42" height="50"/>
                                </div>
                            </div>
                            <h4 class="box-icon-modern-title"><a href="#">训练宠物</a></h4>
                            <p class="box-icon-modern-text">我们有专业的宠物训练员为每只到店的宠物进行免费的训练</p>
                        </article>
                    </div>
                </div>
            </div>
        </section>
      <!-- CTA-->
      <section class="section section-xxl bg-primary context-dark bg-position-2 text-left" style="background-image: url('/home/images/bg-cta.jpg')">
        <div class="container">
          <div class="row">
            <div class="col-md-7">
              <h2 class="wow fadeInRight">Hurry up!</h2>
              <h4 class="wow fadeInRight" data-wow-delay=".1s"></h4>
              <p class="wow fadeInRight" data-wow-delay=".2s">
                </p>
                <a class="button button-lg button-primary button-zakaria wow fadeInUp" href="/home/blog/list">查看新闻</a>
            </div>
          </div>
        </div>
      </section>
      <section class="section section-xxl bg-gray-1">
        <div class="container">
          <h2 class="wow fadeScale">推荐产品</h2>
          <!-- Owl Carousel-->
          <div class="owl-carousel owl-style-9" data-items="1" data-sm-items="2" data-md-items="3" data-lg-items="4" data-margin="30" data-dots="true">
            <!-- Product-->
              <#if dealGoodsList??>
                  <#list dealGoodsList as good>
 <article class="product">
     <div class="product-body">
         <div class="product-figure"><img src="/photo/view?filename=${good.coverPicture}" style="width: 200px;height: 200px;" alt="" />
         </div>
         <h5 class="product-title"><a href="/home/shop/shop_detail?id=${good.id}">${good.name}</a></h5>
         <div class="product-price-wrap">
             <div class="product-price product-price-old">$${good.price+20}</div>
             <div class="product-price">$${good.price}</div>
         </div>
     </div><span class="product-badge product-badge-sale">Sale</span>
 </article>
                  </#list>
              </#if>
          </div>
        </div>
      </section>



      <!-- Section Clients-->
      <section class="section section-xl bg-primary">
        <div class="container">
          <div class="owl-carousel owl-style-2" data-items="2" data-sm-items="3" data-md-items="4" data-lg-items="5" data-margin="30" data-dots="true"><a class="clients-classic" href="#"><img src="/home/images/clients-1-120x114.png" alt="" width="120" height="114"/></a><a class="clients-classic" href="#"><img src="/home/images/clients-2-105x118.png" alt="" width="105" height="118"/></a><a class="clients-classic" href="#"><img src="/home/images/clients-3-111x98.png" alt="" width="111" height="98"/></a><a class="clients-classic" href="#"><img src="/home/images/clients-4-122x92.png" alt="" width="122" height="92"/></a><a class="clients-classic" href="#"><img src="/home/images/clients-5-112x112.png" alt="" width="112" height="112"/></a></div>
        </div>
      </section>
     <#include "../common/footer.ftl"/>
    </div>
    <div class="snackbars" id="form-output-global"></div>
    <#include "../common/footer-js.ftl"/>
  </body>
</html>
