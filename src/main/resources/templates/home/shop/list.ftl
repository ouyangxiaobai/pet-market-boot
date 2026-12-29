<!DOCTYPE html>
<html class="wide wow-animation" lang="en">
  <head>
    <title>宠物店-${title}</title>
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
              <h2 class="breadcrumbs-custom-title">商品列表</h2>
            </div>
          </div>
        </div>
        <div class="breadcrumbs-custom-footer">
          <div class="container">
            <ul class="breadcrumbs-custom-path">
              <li><a href="/home/index/index">首页</a></li>
              <li class="active">商品列表</li>
            </ul>
          </div>
        </div>
      </section>
      <!-- Section Shop-->
      <section class="section section-xxl bg-default text-md-left">
        <div class="container">
          <div class="row row-50">
            <div class="col-lg-4 col-xl-3">
              <div class="aside row row-30 row-md-50 justify-content-md-between">
                <div class="aside-item col-12">
                  <h6 class="aside-title">按照价格筛选</h6>
                  <!-- RD Range-->
                  <div class="rd-range" data-min="0" data-max="999" data-min-diff="100" data-start="[66, 635]" data-step="1" data-tooltip="false" data-input=".rd-range-input-value-1" data-input-2=".rd-range-input-value-2"></div>
                  <div class="group-xs group-justify">
                    <div>
                      <button class="button button-sm button-primary button-zakaria" id="price-search-btn" type="button">筛选</button>
                    </div>
                    <div>
                      <div class="rd-range-wrap">
                        <div class="rd-range-title">价格:</div>
                        <div class="rd-range-form-wrap"><span>$</span>
                          <input class="rd-range-input rd-range-input-value-1" id="minPrice" value="${petGoods.minPrice}" type="text" name="value-1">
                        </div>
                        <div class="rd-range-divider"></div>
                        <div class="rd-range-form-wrap"><span>$</span>
                          <input class="rd-range-input rd-range-input-value-2" id="maxPrice" value="${petGoods.maxPrice}" type="text" name="value-2">
                        </div>
                      </div>
                    </div>
                  </div>
                </div>
                <div class="aside-item col-sm-6 col-md-5 col-lg-12">
                  <h6 class="aside-title">分类</h6>
                  <ul class="list-shop-filter">
                    <li>
                      <label class="checkbox-inline">
                        <input id="category-all" data-id="-1" data-ids="${petGoods.categoryIds!""}" value="-1" type="checkbox">所有
                      </label><span class="list-shop-filter-number" >(${shopCount!"0"})</span>
                    </li>
                    <#list petCategoryList as category>
<li>
    <label class="checkbox-inline">
        <input name="input-group-radio" value="${category.id}" data-id="${category.id}" type="checkbox">${category.name}
    </label><span class="list-shop-filter-number">(${category.bindCount})</span>
</li>

                    </#list>
                  </ul>
                  <!-- RD Search Form-->
                  <form class="rd-search form-search"  action="/home/shop/list" method="GET">
                    <div class="form-wrap">
                      <label class="form-label" for="search-form">搜索商品</label>
                      <input class="form-input" id="search-form" value="${petGoods.name!""}"  type="text" name="name" autocomplete="off">
                      <button class="button-search fl-bigmug-line-search74" type="submit"></button>
                    </div>
                  </form>
                </div>
                <div class="aside-item col-sm-6 col-lg-12">
                  <h6 class="aside-title">最新商品</h6>
                  <div class="row row-10 row-lg-20 gutters-10">
                      <#list findTop6List as top>
                          <div class="col-4 col-sm-6 col-md-12">
                              <article class="product-minimal">
                                  <div class="unit unit-spacing-sm flex-column flex-md-row align-items-center">
                                      <div class="unit-left">
                                          <a class="product-minimal-figure" href="/home/shop/shop_detail?id=${top.id}">
                                              <img src="/photo/view?filename=${top.coverPicture}" alt="" style="width: 106px;height: 104px;" />
                                          </a></div>
                                      <div class="unit-body">
                                          <p class="product-minimal-title">
                                              <a href="/home/shop/shop_detail?id=${top.id}">${top.name}</a></p>
                                          <p class="product-minimal-price">$${top.price}</p>
                                      </div>
                                  </div>
                              </article>
                          </div>

                      </#list>

                  </div>
                </div>
              </div>
            </div>
            <div class="col-lg-8 col-xl-9">
              <div class="product-top-panel group-md">
                <p class="product-top-panel-title"> 显示${pageBean.total!"0"}个结果中的1-10个 </p>
                <div>
                  <div class="group-sm group-middle">
                    <div class="product-top-panel-sorting">
                      <select name="view" data-minimum-results-for-search="Infinity" onchange="orderBySelect(this)">
                          <option value="-1">排序</option>
                          <option value="1">价格</option>
                        <option value="2">浏览量</option>
                      </select>
                    </div>
                  </div>
                </div>
              </div>
              <div class="row row-30 row-md-50 row-lg-60">
                  <#if pageBean.content??>

                  <#list pageBean.content as goods>
                       <div class="col-12">
                           <!-- Product-->
                           <article class="product-modern text-center text-sm-left">
                               <div class="unit unit-spacing-0 flex-column flex-sm-row">
                                   <div class="unit-left"><a class="product-modern-figure link-img" href="/home/shop/shop_detail?id=${goods.id}">
                                       <img src="/photo/view?filename=${goods.coverPicture}" alt="" style="width:328px; height:330px;" /></a>
                                   </div>
                                   <div class="unit-body">
                                       <div class="product-modern-body">
                                           <h4 class="product-modern-title"><a href="/home/shop/shop_detail?id=${goods.id}">${goods.name}</a></h4>
                                           <div class="product-price-wrap">
                                               <div class="product-price product-price-old">$${goods.price+50}</div>
                                               <div class="product-price">$${goods.price}</div>
                                           </div>
                                           <p class="product-modern-text">浏览量:${goods.view}</p>
                                           <p class="product-modern-text">${goods.describes}</p>
                                           <a class="button button-primary button-zakaria cartgoods" data-id="${goods.id}"  href="javascript:void(0);">添加到购物车</a>
                                       </div>
                                   </div>
                               </div><span class="product-badge product-badge-sale">购买</span>
                           </article>
                       </div>

                  </#list>

                  </#if>


              </div>
              <div class="pagination-wrap">
                <!-- Bootstrap Pagination-->
                <nav aria-label="Page navigation">

                 <#if pageBean.total gt 0>
                <ul class="pagination ">
                  <#if pageBean.currentPage == 1>
                  <li class="page-item page-item-control disabled"><a class="page-link" href="#" aria-label="Previous"><span class="icon" aria-hidden="true"></span></a></li>
                  <#else>
                  <li class="page-item"><a class="page-link" href="list?name=${petGoods.name!""}&currentPage=1">«</a></li>
                  </#if>
                  <#list pageBean.currentShowPage as showPage>
                      <#if pageBean.currentPage == showPage>
                  <li  class="page-item active"><span class="page-link">${showPage}</span></li>
                      <#else>
                  <li class="page-item"><a class="page-link" href="list?name=${petGoods.name!""}&currentPage=${showPage}">${showPage}</a></li>
                      </#if>
                  </#list>
                  <#if pageBean.currentPage == pageBean.totalPage>
                  <li class="page-item page-item-control"><a class="page-link" href="#" aria-label="Next"><span class="icon" aria-hidden="true"></span></a></li>
                  <#else>
                  <li class="page-item"><a class="page-link" href="list?name=${petGoods.name!""}&currentPage=${pageBean.totalPage}">»</a></li>
                  </#if>
                    <li><span>共${pageBean.totalPage}页,${pageBean.total}条数据</span></li>
                </ul>
                     </#if>
                </nav>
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

      //价格条件过滤
      $("#price-search-btn").click(function(){
          var minPrice=$($(".rd-range__pointer-tooltip")[0]).text();
          var maxPrice=$($(".rd-range__pointer-tooltip")[1]).text();
        window.location.href="/home/shop/list?minPrice="+minPrice+"&maxPrice="+maxPrice;
      });
      //分类过滤
      $("input[name='input-group-radio']").click(function(){
          if($("input[name='input-group-radio']:checked").length>0){
              var category="";
              $("input[name='input-group-radio']:checked").each(function(i,e){
                  category+=$(e).attr("data-id")+",";
              });
          }else{
              category="";
          }
          window.location.href="/home/shop/list?categoryIds="+category;
      })

      //回显
      var ids=$("#category-all").attr("data-ids");
      $("input[name='input-group-radio']").each(function(i,e){
          var id=$(e).val();
            if(ids.indexOf(id)>=0){
                $(e).attr("checked","");
            }
      });

      //查询所有
      $("#category-all").click(function(){
          window.location.href="/home/shop/list";
      });
      if(ids==""){
          $("#category-all").attr("checked","");
      }

      function orderBySelect(t){
          var view=$(t).val();
         window.location.href="/home/shop/list?view="+view;
      }

      //加入购物车
      $(".cartgoods").click(function(){
            var id=$(this).attr("data-id");
            $.post('/home/shop/add_cart',{id:id,cartNumber:1},function(result){
                var data=result;
                if(result.code==undefined){
                    data=eval('(' + result + ')');
                }
                if(data.code==0){
                    showSuccessMsg("加入购物车成功",function(){
                        window.location.reload();
                    });
                }else{
                    showErrorMessage(data.msg,function(){
                        window.location.reload();
                    });
                }
            }).fail(function(response) {
                alert("错误");
            });
      });
  </script>
  </body>
</html>