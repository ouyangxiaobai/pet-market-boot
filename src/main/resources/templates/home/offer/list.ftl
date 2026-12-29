<!DOCTYPE html>
<html class="wide wow-animation" lang="en">
  <head>
    <title>宠物店-我们的服务套餐</title>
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
              <h2 class="breadcrumbs-custom-title">我们提供的服务</h2>
            </div>
          </div>
        </div>
        <div class="breadcrumbs-custom-footer">
          <div class="container">
            <ul class="breadcrumbs-custom-path">
              <li><a href="/home/index/index">首页</a></li>
              <li class="active">我们提供的服务</li>
            </ul>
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
      <!-- Subscribe to Our Newsletter-->
      <section class="section parallax-container" data-parallax-img="/home/images/bg-cta-1.jpg">
        <div class="parallax-content section-xxl context-light text-md-left">
          <div class="container">
            <div class="row row-30 justify-content-center align-items-center align-items-md-end">
              <div class="col-lg-3">

              </div>

            </div>
          </div>
        </div>
      </section>
      <!-- Pricing List-->
      <section class="section section-sm section-first bg-default">
        <div class="container">
          <div class="row row-xl row-30 justify-content-center">
          <#if goodsPackageList??>
              <#list goodsPackageList as package>
                   <div class="col-sm-6 col-lg-4">
                       <article class="pricing-classic">
                           <div class="pricing-classic-header">
                               <div class="pricing-colored-figure <#if (package_index+1)%2==0>bg-primary<#else>bg-secondary</#if>"></div>
                               <div class="pricing-classic-caption">
                                   <div>
                                       <h3 class="pricing-classic-title">${package.title}</h3>
                                       <div class="pricing-classic-price-wrap">
                                           <div class="heading-4 font-weight-normal text-white">from</div>
                                           <div class="pricing-classic-price heading-4">$${package.money}</div>
                                       </div>
                                   </div>
                               </div>
                           </div>
                           <div class="pricing-classic-body">
                               <ul class="pricing-classic-list">
                                   <#list package.goods as god>
                                       <li><span>${god.name}</span></li>
                                     </#list>
                               </ul>
                               <a class="button button-lg button-zakaria package-topay <#if (package_index+1)%2==0>button-primary<#else>button-default-outline-2</#if> " href="#" data-pid="${package.id}">直接购买</a>
                           </div>
                       </article>
                   </div>
              </#list>
          </#if>
          </div>
        </div>
      </section>
      <!-- Accordions-->
      <section class="section section-sm section-last bg-default">
        <div class="container">
          <!-- Bootstrap collapse-->
          <div class="card-group-custom card-group-corporate" id="accordion1" role="tablist" aria-multiselectable="false">
            <div class="row">
              <div class="col-lg-6">
                <!-- Bootstrap card-->
           <#list problemList as problem>

 <article class="card card-custom card-corporate">
     <div class="card-header" role="tab">

         <div class="card-title">
             <a id="accordion1-card-head-${problem.id}" data-toggle="collapse" data-parent="#accordion1" href="#accordion1-card-body-${problem.id}" aria-controls="accordion1-card-body-${problem.id}" aria-expanded="false" role="button" class="collapsed">
              ${problem.title}
                 <div class="card-arrow">
                     <div class="icon"></div>
                 </div></a></div>
     </div>
     <div class="collapse" id="accordion1-card-body-${problem.id}"  aria-labelledby="accordion1-card-head-${problem.id}" data-parent="#accordion1" role="tabpanel">
         <div class="card-body">

             <p>${problem.answer}</p>

         </div>
     </div>
 </article>
           </#list>

              </div>
            </div>
          </div>
        </div>
      </section>
     <#include "../common/footer.ftl"/>
    </div>
    <div class="snackbars" id="form-output-global"></div>
  <#include "../common/footer-js.ftl"/>
  <script type="text/javascript">
      $(".package-topay").click(function(){
         var pid=$(this).attr("data-pid");
          ajaxRequest('/home/offer/package_topay','POST',{pid:pid},function(result){
              var oid=result.data;
              window.location.href="/home/shop/checkout?oid="+oid;
          })
      })
  </script>
  </body>
</html>