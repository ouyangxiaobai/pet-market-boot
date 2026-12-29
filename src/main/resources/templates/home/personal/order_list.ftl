<!DOCTYPE html>
<html class="wide wow-animation" lang="en">
  <head>
    <title>宠物店-我的订单</title>
    <meta charset="utf-8">
    <meta name="viewport" content="width=device-width, height=device-height, initial-scale=1.0">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
   <#include "../common/header-css.ftl"/>
    <style>
        .ie-panel{display: none;background: #212121;padding: 10px 0;box-shadow: 3px 3px 5px 0 rgba(0,0,0,.3);clear: both;text-align:center;position: relative;z-index: 1;} html.ie-10 .ie-panel, html.lt-ie-10 .ie-panel {display: block;}
        #star img{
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
     <#include "../common/header.ftl"/>
      <section class="breadcrumbs-custom">
        <div class="parallax-container" data-parallax-img="/home/images/breadcrumbs-bg.jpg">
          <div class="breadcrumbs-custom-body parallax-content context-dark">
            <div class="container">
              <h2 class="breadcrumbs-custom-title">我的订单</h2>
            </div>
          </div>
        </div>
        <div class="breadcrumbs-custom-footer">
          <div class="container">
            <ul class="breadcrumbs-custom-path">
              <li><a href="/home/index/index">首页</a></li>
              <li><a href="/home/personal/personal_info?id=${ylrc_home.id}">个人中心</a></li>
              <li class="active">我的订单</li>
            </ul>
          </div>
        </div>
      </section>
        <section class="section section-md bg-default">
            <div class="container">
                <div class="table-custom-responsive">
                    <table class="table-custom table-custom-striped table-custom-primary">
                        <thead>
                        <tr>
                            <th>商品图片</th>
                            <th>商品名称</th>
                            <th>商品数量</th>
                            <th>商品总金额</th>
                            <th>操作</th>
                        </tr>
                        </thead>
                        <tbody>
                        <#if pageBean.content??>
                        <#list pageBean.content as order>
                        <th>
                            订单编号:${order.sn}
                            订单数量:${order.goodsNum}
                            订单总价:${order.money}
                            收货地址:
                            <#if order.address??>
                                ${order.address.addres}
                            </#if>

                        </th>
                        <th>
                            订单状态:
                            <#if order.status==0>
                            未付款
                            <#elseif order.status==1>
                            交易完成
                            </#if>
                        </th>
                        <th>
                            操作：

                            <a style="color: red;" href="javascript:void(0);" class="delete-order" data-id="${order.id}">删除</a>
                        </th>
                            <#list order.orderItem as orderItem>
                            <tr>

                                        <td>
                                         <img src="/photo/view?filename=${orderItem.petGoods.coverPicture}" style="width: 150px;height: 150px;" />
                                         </td>
                                <td>${orderItem.petGoods.name}</td>
                                   <td>${orderItem.num}</td>
                                   <td>${orderItem.money}</td>
                                <td>
                                     <#if order.status==0>
                                         <a  style="color: green;" href="javascript:void(0);" class="pay-order" data-id="${order.id}">付款</a>
                                     <#elseif order.status==1>
                                         <#if orderItem.status==0>
                                             <a  style="color: darkred;" href="#" class="button button-primary add-comment" data-id="${orderItem.petGoods.id}" data-itemId="${orderItem.id}">评论</a>
                                        <#else>
                                         <span>已评论</span>
                                         </#if>
                                     </#if>
                                </td>
                            </tr>
                            </#list>

                        </#list>
                        </#if>
                        </tbody>
                    </table>
                </div>
                       <#if pageBean.total gt 0>
                <ul >
                  <#if pageBean.currentPage == 1>
                  <li class="page-item disabled"><span>«</span></li>
                  <#else>
                  <li class="page-item "><a href="my_order?currentPage=1">«</a></li>
                  </#if>
                  <#list pageBean.currentShowPage as showPage>
                      <#if pageBean.currentPage == showPage>
                  <li class="page-item active"><span>${showPage}</span></li>
                      <#else>
                  <li class="page-item"><a href="my_order?currentPage=${showPage}">${showPage}</a></li>
                      </#if>
                  </#list>
                  <#if pageBean.currentPage == pageBean.totalPage>
                  <li class="page-item disabled"><span>»</span></li>
                  <#else>
                  <li class="page-item"><a href="my_order?currentPage=${pageBean.totalPage}">»</a></li>
                  </#if>
                    <li class="page-item"><span>共${pageBean.totalPage}页,${pageBean.total}条数据</span></li>
                </ul>
                       </#if>
            </div>
        </section>
        <#include "../common/footer.ftl"/>
    </div>
    <div class="snackbars" id="form-output-global"></div>
    <!-- Modal -->
    <!-- Modal -->
    <div class="modal fade" id="add-comment-modal" data-backdrop="static" data-keyboard="false" tabindex="-1" aria-labelledby="staticBackdropLabel" aria-hidden="true">
        <div class="modal-dialog modal-dialog-centered">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title" id="staticBackdropLabel">添加评论</h5>
                    <button type="button" class="close" data-dismiss="modal" aria-label="Close">
                        <span aria-hidden="true">&times;</span>
                    </button>
                </div>
                <div class="modal-body">
                    <div>
                        <div id="star"></div>
                    </div>
                    <textarea class="form-input form-control-has-validation form-control-last-child" id="add-content" name="content" data-constraints="@Required" placeholder="请填写评论内容" style="margin-top: 0px; margin-bottom: 0px; height: 137px;"></textarea>
                </div>
                <div class="modal-footer">
                    <button type="button" class="btn btn-secondary" data-dismiss="modal">关闭</button>
                    <button type="button" class="btn btn-primary"  id="add-comment-btn">确定</button>
                </div>
            </div>
        </div>
    </div>
  <#include "../common/footer-js.ftl"/>
    <script type="text/javascript" src="/home/js/jquery.raty.min.js"></script>

    <script type="text/javascript">
    $(".delete-order").click(function(){
        //删除订单
        var oid=$(this).attr("data-id");
        ajaxRequest('/home/personal/delete_order','POST',{oid:oid},function(result){
            showSuccessMsg("删除成功",function () {
                window.location.reload();
            })
        })
    });
      //去付款
      $(".pay-order").click(function(){
          var oid=$(this).attr("data-id");
          window.location.href="/home/shop/checkout?oid="+oid;
      })

        //评论
      $(".add-comment").click(function(){
          var goodsId=$(this).attr("data-id");
          var itemId=$(this).attr("data-itemId");
          $("#add-comment-btn").attr("data-itemId",itemId);
          $("#add-comment-btn").attr("data-gid",goodsId);
          $("#add-comment-modal").modal('show');
          return false;
      });

    //评论保存
    $("#add-comment-btn").click(function(){
       var goodsId=$(this).attr("data-gid");
       var score=$("input[name='score']").val();
       var content=$("#add-content").val();
       var itemId=$(this).attr("data-itemId");
       if(score==""){
           alert("请给予评分");
           return;
       }
       var option={};
       option.score=score;
       option.content=content;
       option.goodsId=goodsId;
       option.itemId=itemId;
       ajaxRequest('/home/personal/add_goods_comment','POST',option,function(result){
                showSuccessMsg("评论成功",function(){
                    window.location.reload();
                })
       });
    });
    $('#star').raty();
    </script>
  </body>
</html>