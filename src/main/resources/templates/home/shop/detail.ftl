<!DOCTYPE html>
<html class="wide wow-animation" lang="en">
  <head>
    <title>宠物店-商品详情</title>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, height=device-height, initial-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <#include "../common/header-css.ftl"/>
    <style>
        .ie-panel{display: none;background: #212121;padding: 10px 0;box-shadow: 3px 3px 5px 0 rgba(0,0,0,.3);clear: both;text-align:center;position: relative;z-index: 1;} html.ie-10 .ie-panel, html.lt-ie-10 .ie-panel {display: block;}
        .star img{
            margin-top: 0px;
        }
    </style>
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
              <h2 class="breadcrumbs-custom-title">商品详情</h2>
            </div>
          </div>
        </div>
        <div class="breadcrumbs-custom-footer">
          <div class="container">
            <ul class="breadcrumbs-custom-path">
              <li><a href="/home/index/index">首页</a></li>
              <li><a href="/home/shop/list">商品列表</a></li>
              <li class="active">商品详情</li>
            </ul>
          </div>
        </div>
      </section>
      <!-- Single Product-->
      <section class="section section-sm section-first bg-default">
        <div class="container">
          <div class="row row-30">
            <div class="col-lg-6">
              <div class="slick-vertical slick-product">
                <!-- Slick Carousel-->
                <div class="slick-slider carousel-parent" id="carousel-parent" data-items="1" data-swipe="true" data-child="#child-carousel" data-for="#child-carousel">
                  <#list petGoods.images?split(";") as image>
                      <div class="item">
                          <div class="slick-product-figure"><img src="/photo/view?filename=${image}" alt="" style="width: 530px;height: 480px;"/>
                          </div>
                      </div>
                  </#list>

                </div>
                <div class="slick-slider child-carousel slick-nav-1" id="child-carousel" data-arrows="true" data-items="3" data-sm-items="3" data-md-items="3" data-lg-items="3" data-xl-items="3" data-xxl-items="3" data-md-vertical="true" data-for="#carousel-parent">
                  <#list petGoods.images?split(";") as image>
                      <div class="item">
                          <div class="slick-product-figure"><img src="/photo/view?filename=${image}" alt="" style="width: 170px;height: 154px;"/>
                          </div>
                      </div>
                  </#list>
                </div>
              </div>
            </div>
            <div class="col-lg-6">
              <div class="single-product">
                <h3 class="text-transform-none font-weight-medium">${petGoods.name}</h3>
                <div class="group-md group-middle">
                  <div class="single-product-price">$${petGoods.price}</div>

                </div>
                <p>${petGoods.describes}</p>
                <hr class="hr-gray-100">
                <ul class="list list-description">
                  <li><span>分类:</span><span>${petGoods.petCategory.name}</span></li>
                  <li><span>重量:</span><span>${petGoods.weight}</span></li>
                  <li><span>长度:</span><span>${petGoods.goodsSize}</span></li>
                    <li><span>成交量:</span><span>${petGoods.deal!"0"}</span></li>
                </ul>
                <div class="group-xs group-middle">
                  <div class="product-stepper">
                    <input class="form-input" id="cart-number" type="number" data-zeros="true" value="1" min="1" max="${petGoods.stock}">
                  </div>
                  <div>
                      <#--添加到购物车 按钮-->
                      <a class="button button-lg button-secondary button-zakaria"  id="add-cart-btn"  data-id="${petGoods.id}" href="javascript:void(0);">添加到购物车</a>
                      <span>(库存:</span><span>${petGoods.stock})</span>
                  </div>
                </div>
                <hr class="hr-gray-100">
                <div class="group-xs group-middle"><span class="list-social-title"></span>
                  <div>
                    <ul class="list-inline list-social list-inline-sm">
                      <li>
                          <#if ylrc_home??>
                              <#if collect??>
                          <a href="javascript:void(0);" id="del-collect-btn" data-id="${petGoods.id}">取消收藏</a>
                            <#else>
                              <a href="javascript:void(0);" id="add-collect-btn" data-id="${petGoods.id}" >收藏商品</a>
                              </#if>
                          </#if>

                      </li>

                    </ul>
                  </div>
                </div>
              </div>
            </div>
          </div>
          <!-- Bootstrap tabs-->
          <div class="tabs-custom tabs-horizontal tabs-line" id="tabs-1">
            <!-- Nav tabs-->
            <div class="nav-tabs-wrap">
              <ul class="nav nav-tabs nav-tabs-1 single-product-tabs">
                <li class="nav-item" role="presentation"><a class="nav-link active" href="#tabs-1-2" data-toggle="tab">商品详情</a></li>
                <li class="nav-item" role="presentation"><a class="nav-link" href="#tabs-1-3" data-toggle="tab">交货和付款信息</a></li>
                <li class="nav-item" role="presentation"><a class="nav-link" href="#tabs-1-1" data-toggle="tab">评论</a></li>
              </ul>
            </div>
            <!-- Tab panes-->
            <div class="tab-content tab-content-1">
             <div class="tab-pane fade " id="tabs-1-1">
                <div class="box-comment">
                    <#if commentList?size gt 0>
                     <#if commentList??>
                         <#list commentList as comment>
<div class="unit flex-column flex-sm-row unit-spacing-md">
    <div class="unit-left">
    <a class="box-comment-figure" href="#">
        <#if comment.account.headPic??>
            <img src="/photo/view?filename=${comment.account.headPic}" alt="" style="width: 119px;height: 119px;"/>
            <#else>
            <img src="/home/images/user-1-119x119.jpg" alt="" style="width: 119px;height: 119px;"/>
        </#if>
    </a>
    </div>
    <div class="unit-body">
        <div class="group-sm group-justify">
            <div>
                <div class="group-xs group-middle">
                    <h5 class="box-comment-author"><a href="#">${comment.account.username}</a></h5>
                    <div class="star" data-score="${comment.score}"></div>
                </div>
            </div>
            <div class="box-comment-time">
                <time datetime="2020-11-30">${comment.createTime}</time>
            </div>
        </div>
        <p class="box-comment-text">
           ${comment.content}
        </p>
    </div>
</div>
                         </#list>
                     <#else>
                     暂无评论！
                     </#if>
                    </#if>
                </div>
              </div>
              <div class="tab-pane fade show active" id="tabs-1-2">
                <div class="single-product-info">
                  <div class="unit unit-spacing-md flex-column flex-sm-row align-items-sm-center">
                    <div class="unit-body">
                      <p>
                          ${petGoods.details}
                      </p>
                    </div>
                  </div>
                </div>
              </div>
              <div class="tab-pane fade" id="tabs-1-3">
                <div class="single-product-info">
                  <div class="unit unit-spacing-md flex-column flex-sm-row align-items-sm-center">
                    <div class="unit-left"><span class="icon icon-80 mdi mdi-truck-delivery"></span></div>
                    <div class="unit-body">
                      <p>
                          ${petGoods.additionalDetail}
                      </p>
                    </div>
                  </div>
                </div>
              </div>
            </div>
          </div>
        </div>
      </section>
      <!-- Related Products-->
      <section class="section section-sm section-last bg-gray-1">
        <div class="container">
          <h4 class="font-weight-sbold">特色产品</h4>
          <div class="row row-lg row-30 row-lg-50 justify-content-center">
              <#list top4 as goods>
<div class="col-sm-6 col-md-5 col-lg-3">
    <!-- Product-->
    <article class="product">
        <div class="product-body">
            <div class="product-figure"><img src="/photo/view?filename=${goods.coverPicture}"  style="width: 200px;height: 200px;" alt="" />
            </div>
            <h5 class="product-title"><a href="/home/shop/shop_detail?id=${goods.id}">${goods.name}</a></h5>
            <div class="product-price-wrap">
                <div class="product-price product-price-old">$${goods.price+50}</div>
                <div class="product-price">$${goods.price}</div>
            </div>
        </div><span class="product-badge product-badge-sale">Sale</span>
        <div class="product-button-wrap">
            <div class="product-button"><a class="button button-secondary button-zakaria fl-bigmug-line-search74" href="/home/shop/shop_detail?id=${goods.id}"></a></div>
            <div class="product-button"><a class="button button-secondary button-zakaria fl-bigmug-line-shopping202 cartgoods" data-id="${goods.id}" href="javascript:void(0);"></a></div>
        </div>
    </article>
</div>

              </#list>
          </div>
        </div>
      </section>

      <#include "../common/footer.ftl"/>
    </div>
    <div class="snackbars" id="form-output-global"></div>
   <#include "../common/footer-js.ftl"/>
    <script type="text/javascript" src="/home/js/jquery.raty.min.js"></script>

    <script type="text/javascript">
      //添加收藏
      $("#add-collect-btn").click(function(){
        var id=$(this).attr("data-id");
        $.post({
            url:'/home/goods_collect/add_collect',
            data:{id:id},
            dataType:'json',
            success:function(result){
                if(result.code==0){
                    window.location.reload();
                }else{
                    showErrorMessage(result.msg,function(){
                        window.location.reload();
                    });
                }
            }
        })

      });
    //取消收藏
      $("#del-collect-btn").click(function(){
          var id=$(this).attr("data-id");
          $.post({
              url:'/home/goods_collect/del_collect',
              data:{id:id},
              dataType:'json',
              success:function(result){
                  if(result.code==0){
                      window.location.reload();
                  }else{
                      showErrorMessage(result.msg,function(){
                          window.location.reload();
                      });
                  }
              }
          })
      })

      //添加到购物车
      $("#add-cart-btn").click(function(){
          var id=$(this).attr("data-id");
          var number=$("#cart-number").val();
          $.post({
              url:'/home/shop/add_cart',
              data:{id:id,cartNumber:number},
              dataType:'json',
              success:function(result){
                  if(result.code==0){
                      window.location.href="/home/shop/cart_page";
                  }else{
                      showErrorMessage(result.msg,function(){
                          window.location.reload();
                      });
                  }
              }
          })
      });

      //加入购物车
      $(".cartgoods").click(function(){
          var id=$(this).attr("data-id");
          $.post('/home/shop/add_cart',{id:id,cartNumber:1},function(result){
              if(result.code==0){
                  showSuccessMsg("加入购物车成功",function(){
                      window.location.reload();
                  });
              }else{
                  showErrorMessage(result.msg,function(){
                      window.location.reload();
                  });
              }
          })
      });
      $('.star').raty({
          readOnly: true,
          score: function() {
              return $(this).attr('data-score');
          }
      });
  </script>
  </body>
</html>