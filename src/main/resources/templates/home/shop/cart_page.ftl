<!DOCTYPE html>
<html class="wide wow-animation" lang="en">
<head>
    <title>宠物店-${title}</title>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, height=device-height, initial-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <#include "../common/header-css.ftl"/>
    <style>.ie-panel {
        display: none;
        background: #212121;
        padding: 10px 0;
        box-shadow: 3px 3px 5px 0 rgba(0, 0, 0, .3);
        clear: both;
        text-align: center;
        position: relative;
        z-index: 1;
    }

    html.ie-10 .ie-panel, html.lt-ie-10 .ie-panel {
        display: block;
    }</style>
</head>
<body>
<div class="ie-panel"><a href=""><img src="/home/images/ie8-panel/warning_bar_0000_us.jpg" height="42" width="820"
                                      alt="You are using an outdated browser. For a faster, safer browsing experience, upgrade for free today."></a>
</div>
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
    <section class="breadcrumbs-custom"><#--这里就是背景图的路径-->
        <div class="parallax-container" data-parallax-img="/home/images/breadcrumbs-bg.jpg">
            <div class="breadcrumbs-custom-body parallax-content context-dark">
                <div class="container">
                    <h2 class="breadcrumbs-custom-title">我的购物车</h2>
                </div>
            </div>
        </div>
        <div class="breadcrumbs-custom-footer">
            <div class="container">
                <ul class="breadcrumbs-custom-path">
                    <li><a href="/home/index/index">首页</a></li>
                    <li><a href="/home/shop/list">商品</a></li>
                    <li class="active">我的购物车</li>
                </ul>
            </div>
        </div>
    </section>
    <!-- Shopping Cart-->
    <section class="section section-xl bg-default">
        <div class="container">
            <!-- shopping-cart-->
            <div class="table-custom-responsive">
                <table class="table-custom table-cart">
                    <thead>
                    <tr>
                        <th>商品名称</th>
                        <th>价格</th>
                        <th>个数</th>
                        <th>总价</th>
                        <th>操作</th>
                    </tr>
                    </thead>
                    <tbody>
              <#if cartList??>
                  <#list cartList as cart>
 <tr class="cart-tr" data-price="${cart.price}" data-id="${cart.petGoods.id}">
     <td><a class="table-cart-figure link-img" href="/home/shop/shop_detail?id=${cart.petGoods.id}">
         <img src="/photo/view?filename=${cart.petGoods.coverPicture}" alt="" style="width: 146px;height: 147px;"/></a>
         <a class="table-cart-link" href="/home/shop/shop_detail?id=${cart.petGoods.id}">${cart.petGoods.name}</a></td>
     <td>$${cart.petGoods.price}</td>
     <td>
         <div class="table-cart-stepper">
             <div class="stepper">
                 <input class="form-input numberInput" data-price="${cart.petGoods.price}" type="number"
                        data-zeros="true" value="${cart.num}" min="1" max="${cart.petGoods.stock}">
                 <span class="stepper-arrow up add-step"></span><#--这个是+号-->
                 <span class="stepper-arrow down reduce-step"></span><#--这个是-号-->
             </div>
         </div>
     </td>
     <td class="price count">$${cart.price}</td>
     <td><a href="/home/shop/delete_cart?id=${cart.id}">删除</a></td>
 </tr>
                  </#list>
              </#if>
                    </tbody>
                </table>
            </div>
            <div class="group-xl group-justify justify-content-center justify-content-md-between">
                <div>
                    <form class="rd-form rd-mailform rd-form-inline rd-form-coupon">
                        <div class="form-button">
                        </div>
                    </form>
                </div>
                <div>
                    <div class="group-xl group-middle">
                        <div>
                            <div class="group-md group-middle">
                                <div class="heading-5 font-weight-medium text-gray-500">总金额</div>
                                <div class="heading-3 font-weight-normal" id="cartCountPrice"
                                     data-countprice="${cartTotal!"0"}">$${cartTotal!"0"}</div>
                            </div>
                        </div>
                  <#if ylrc_home??>
 <a class="button button-lg button-primary" href="#" id="to-pay-btn">去付款</a>
                  </#if>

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

    //加
    $(".add-step").click(function () {
        var input = $(this).closest("div").find(".numberInput");
        var maxValue = parseInt(input.attr("max"));
        var value = parseInt(input.val()) + 1;
        if (value > maxValue) {
            input.val(input.val());
        } else {
            input.val(value);
            var count = $(this).closest("tr").find(".price.count");
            var price = parseFloat(input.attr("data-price"));
            $(count).text("$" + value * price);
            $(this).closest("tr").attr("data-price", value * price);
            var countPrice = parseFloat($("#cartCountPrice").attr("data-countprice"));
            var prices = countPrice + price;
            $("#cartCountPrice").attr("data-countprice", prices);
            $("#cartCountPrice").text("$" + prices);

        }

    })
    //减
    $(".reduce-step").click(function () {
        var input = $(this).closest("div").find(".numberInput");
        var minValue = parseInt(input.attr("min"));
        var value = parseInt(input.val()) - 1;
        if (value < minValue) {
            input.val(input.val());
        } else {
            input.val(value);
            var count = $(this).closest("tr").find(".price.count");
            var price = parseFloat(input.attr("data-price"));
            $(count).text("$" + value * price);
            $(this).closest("tr").attr("data-price", value * price);
            var countPrice = parseFloat($("#cartCountPrice").attr("data-countprice"));
            var prices = countPrice - price;
            $("#cartCountPrice").text("$" + prices);
            $("#cartCountPrice").attr("data-countprice", prices);
        }
    })

    //去付款
    $("#to-pay-btn").click(function () {
        var orderItemArr = new Array();
        var totalPrice = 0;
        var numbers = 0;
        $(".cart-tr").each(function (i, e) {
            var option = {};
            var money = $(e).attr("data-price");
            var number = $(e).find(".stepper-input").val();
            option.money = money;
            option.num = number;
            option.goodsId = $(e).attr("data-id");
            orderItemArr.push(option);
            totalPrice = totalPrice + parseFloat(money);
            numbers = parseInt(number + numbers);
        });
        var option = {};
        option.goodsNum = numbers;
        option.money = totalPrice;
        option.orderItemed = JSON.stringify(orderItemArr);//变成json字符串 传送到后台 这里后台需要用String类型接收
        ajaxRequest('/home/shop/to_buy', 'POST', option, function (result) {
            var oid = result.data;
            window.location.href = "/home/shop/checkout?oid=" + oid;
        })
    })

</script>
</body>
</html>