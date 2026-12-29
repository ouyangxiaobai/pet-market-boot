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
      <#include  "../common/header.ftl"/>
      <section class="breadcrumbs-custom">
        <div class="parallax-container" data-parallax-img="/home/images/breadcrumbs-bg.jpg">
          <div class="breadcrumbs-custom-body parallax-content context-dark">
            <div class="container">
              <h2 class="breadcrumbs-custom-title">订单付款</h2>
            </div>
          </div>
        </div>
        <div class="breadcrumbs-custom-footer">
          <div class="container">
            <ul class="breadcrumbs-custom-path">
              <li><a href="/home/index/index">首页</a></li>
              <li><a href="/home/shop/list">商品列表</a></li>
              <li class="active">付款信息</li>
            </ul>
          </div>
        </div>
      </section>

      <!-- Shopping Cart-->
      <section class="section section-sm bg-default text-md-left">
        <div class="container">
          <h3 class="font-weight-medium">你的商品</h3>
          <div class="table-custom-responsive">
            <table class="table-custom table-cart">
              <thead>
                <tr>
                  <th>商品名称</th>
                  <th>价格</th>
                  <th>个数</th>
                  <th>总价</th>
                </tr>
              </thead>
              <tbody>
              <#if orderItemList??>
              <#list orderItemList as orderItem>
 <tr>
     <td><a class="table-cart-figure link-img" href="/home/shop/shop_detail?id=${orderItem.petGoods.id}">
         <img src="/photo/view?filename=${orderItem.petGoods.coverPicture}" alt=""style="width: 146px;height: 147px;"/></a>
         <a class="table-cart-link" href="/home/shop/shop_detail?id=${orderItem.petGoods.id}">${orderItem.petGoods.name}</a></td>
     <td>${orderItem.petGoods.price}</td>
     <td>
         <div class="table-cart-stepper">
             <input class="form-input" type="number" data-zeros="true" value="${orderItem.num}" min="${orderItem.num}" max="${orderItem.num}">
         </div>
     </td>
     <td>$${orderItem.money}</td>
 </tr>
              </#list>
              </#if>
              </tbody>
            </table>
          </div>
        </div>
      </section>
        <!-- Section checkout form-->
        <section class="section section-sm section-first bg-default text-md-left">
            <div class="container">
                   <#if addressList?size gt 0>
                     <#if addressList??>
                <div class="row row-50 justify-content-center">

  <div class="col-md-6">
      <h3>收货地址</h3>
      <!-- Bootstrap collapse-->
      <div class="card-group-custom card-group-corporate" id="accordion1" role="tablist" aria-multiselectable="false">
          <!-- Bootstrap card-->
        <#list addressList as address>

 <article class="card card-custom card-corporate">
     <div class="card-header" role="tab">

         <div class="card-title">
             <a id="accordion1-card-head-${address.id}" data-toggle="collapse" data-parent="#accordion1" href="#accordion1-card-body-${address.id}" aria-controls="accordion1-card-body-${address.id}" aria-expanded="false" role="button" class="collapsed">
          ${address.addres}
             <div class="card-arrow">
                 <div class="icon"></div>
             </div></a></div>
     </div>
     <div class="collapse" id="accordion1-card-body-${address.id}"  aria-labelledby="accordion1-card-head-${address.id}" data-parent="#accordion1" role="tabpanel">
         <div class="card-body">

             <p>${address.name}---${address.phone}</p>

         </div>
     </div>
         <input name="radio-address" value="${address.id}" type="radio"   class="radio-custom">
 </article>
        </#list>
      </div>
  </div>

                    <div class="col-md-10 col-lg-6"></div>
                </div>
                     </#if>
                   <#else>
  <button class="button button-lg button-primary button-zakaria" id="add-address" type="button">
      添加收货地址
  </button>
                   </#if>
            </div>
        </section>
      <!-- Section Payment-->
      <section class="section section-sm section-last bg-default text-md-left">
        <div class="container">
          <div class="row row-50 justify-content-center">
            <div class="col-md-10 col-lg-6">
              <h3 class="font-weight-medium">支付方法</h3>
              <div class="box-radio">
                <div class="radio-panel">
                  <label class="radio-inline active">
                    <input name="input-group-radio" value="checkbox-1" type="radio" checked>余额
                  </label>
                  <div class="radio-panel-content">
                    <p>如余额不足请去个人中心充值</p>
                  </div>
                </div>
              </div>
            </div>
            <div class="col-md-10 col-lg-6">
              <h3 class="font-weight-medium">订单总数</h3>
              <div class="table-custom-responsive">
                <table class="table-custom table-custom-primary table-checkout">
                  <tbody>
                    <tr>
                      <td><span class="font-weight-medium">订单总金额</span></td>
                      <td><span class="font-weight-medium">$${order.money}</span></td>
                    </tr>
                    <tr>
                      <td><span class="font-weight-medium">快递</span></td>
                      <td><span class="font-weight-medium">免费</span></td>
                    </tr>

                  </tbody>
                </table>
                  <a class="button button-lg button-primary " id="to-pay-order"
                     href="#" data-orderId="${order.id}">付款</a>
              </div>
            </div>
          </div>
        </div>
      </section>

      <!-- Page Footer-->
      <#include "../common/footer.ftl"/>
    </div>
    <div class="snackbars" id="form-output-global"></div>
   <#include "../common/footer-js.ftl"/>
  <script type="text/javascript">
        //添加收货地址
      $("#add-address").click(function(){
          window.location.href="/home/personal/my_address";
      });

      //去付款
      $("#to-pay-order").click(function(){
       var addressLength=$("input[name='radio-address']:checked").length;
       if(addressLength!=1){
           alert("请选择收货地址");
           return;
       }
        var addressId=$("input[name='radio-address']:checked").val();
       var orderId=$(this).attr("data-orderId");
       ajaxRequest('/home/shop/to_pay_order','POST',{"addressId":addressId,"orderId":orderId},function(result){
           showSuccessMsg("购买成功!",function () {
               window.location.href="/home/shop/list";
           })
       })
      });

  </script>
  </body>
</html>