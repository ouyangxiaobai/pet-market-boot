<header class="section page-header">
    <!-- RD Navbar-->
    <div class="rd-navbar-wrap">
        <nav class="rd-navbar rd-navbar-modern" data-layout="rd-navbar-fixed" data-sm-layout="rd-navbar-fixed" data-md-layout="rd-navbar-fixed" data-md-device-layout="rd-navbar-fixed" data-lg-layout="rd-navbar-static" data-lg-device-layout="rd-navbar-fixed" data-xl-layout="rd-navbar-static" data-xl-device-layout="rd-navbar-static" data-xxl-layout="rd-navbar-static" data-xxl-device-layout="rd-navbar-static" data-lg-stick-up-offset="100px" data-xl-stick-up-offset="120px" data-xxl-stick-up-offset="140px" data-lg-stick-up="true" data-xl-stick-up="true" data-xxl-stick-up="true">
            <div class="rd-navbar-collapse-toggle rd-navbar-fixed-element-1" data-rd-navbar-toggle=".rd-navbar-collapse"><span></span></div>
            <div class="rd-navbar-aside-outer">
                <div class="rd-navbar-aside">
                    <div class="rd-navbar-collapse">
                        <div class="contacts-ruth">
                            <div class="unit unit-spacing-xs align-items-center">
                                <div class="unit-left"><span class="linear-icon icon linearicons-map-marker"></span></div>
                                <div class="unit-body"><a href="#">demo@example.org<br/>上海市浦东新区856弄-2021</a></div>
                            </div>
                        </div>

                    </div>
                    <!-- RD Navbar Panel-->
                    <div class="rd-navbar-panel">
                        <!-- RD Navbar Toggle-->
                        <button class="rd-navbar-toggle" data-rd-navbar-toggle=".rd-navbar-nav-wrap"><span></span></button>
                        <!-- RD Navbar Brand-->
                        <div class="rd-navbar-brand"><a class="brand" href="/home/index/index"><img class="brand-logo-dark" src="/home/images/logo.png" alt="" width="168" height="60"/></a>
                        </div>
                    </div>
                    <div class="rd-navbar-button">
                        <#if ylrc_home??>
                           <span>欢迎：${ylrc_home.username}</span>
                            <a  style="margin-left: 10px;" href="/home/index/logout" >退出</a>
                        <#else>
                           <a class="button button-primary-outline button-sm button-icon button-icon-left" href="/home/index/login">登录或注册</a>
                        </#if>
                    </div>

                </div>
            </div>
            <div class="rd-navbar-main-outer">
                <div class="rd-navbar-main">
                    <div class="rd-navbar-nav-wrap">
                        <!-- RD Navbar Nav-->
                        <ul class="rd-navbar-nav">
                            <li class="rd-nav-item active"><a class="rd-nav-link" href="/home/index/index">首页</a>
                            </li>
                            <li class="rd-nav-item"><a class="rd-nav-link" href="/home/shop/list">商品</a>
                                <!-- RD Navbar Dropdown-->
                                    <#if ylrc_home??>
                                     <ul class="rd-menu rd-navbar-dropdown">
                                        <li class="rd-dropdown-item"><a class="rd-dropdown-link" href="/home/shop/cart_page">我的购物车</a></li>
                                     </ul>
                                    </#if>
                            </li>
                            <li class="rd-nav-item"><a class="rd-nav-link" href="/home/offer/list">我们提供的</a>
                            </li>
                            <li class="rd-nav-item"><a class="rd-nav-link" href="/home/goods_photo/gallery_list">照片库</a>
                            </li>
                            <li class="rd-nav-item"><a class="rd-nav-link" href="/home/blog/list">新闻列表</a>
                                <ul class="rd-menu rd-navbar-dropdown">
                                    <li class="rd-dropdown-item"><a class="rd-dropdown-link" href="/home/blog/list">新闻列表</a></li>
                                    <li class="rd-dropdown-item"><a class="rd-dropdown-link" href="/home/blog/about_info">关于我们</a></li>
                                </ul>
                            </li>
                            <#if ylrc_home??>
                                 <li class="rd-nav-item"><a class="rd-nav-link" href="/home/personal/personal_info?id=${ylrc_home.id}">个人中心</a>
                                     <ul class="rd-menu rd-navbar-dropdown">
                                         <li class="rd-dropdown-item"><a class="rd-dropdown-link" href="/home/personal/personal_info?id=${ylrc_home.id}">个人信息</a></li>
                                         <li class="rd-dropdown-item"><a class="rd-dropdown-link" href="/home/personal/my_order">我的订单</a></li>
                                         <li class="rd-dropdown-item"><a class="rd-dropdown-link" href="/home/personal/my_address">我的收货地址</a></li>
                                         <li class="rd-dropdown-item"><a class="rd-dropdown-link" href="/home/personal/my_collect">我的收藏</a></li>
                                     </ul>
                                 </li>
                            <#else>
                              <li class="rd-nav-item"><a class="rd-nav-link" href="/home/index/login">登录或注册</a>
                              </li>
                            </#if>

                        </ul>
                    </div>
                    <div class="rd-navbar-main-element">
                        <!-- RD Navbar Search-->
                        <div class="rd-navbar-search rd-navbar-search-2">
                            <button class="rd-navbar-search-toggle rd-navbar-fixed-element-3" data-rd-navbar-toggle=".rd-navbar-search"><span></span></button>
                            <form class="rd-search" action="/home/shop/list" data-search-live="rd-search-results-live" method="GET">
                                <div class="form-wrap">
                                    <label class="form-label" for="rd-navbar-search-form-input">请搜索商品</label>
                                    <input class="rd-navbar-search-form-input form-input" id="rd-navbar-search-form-input" type="text" name="name" autocomplete="off"/>
                                    <div class="rd-search-results-live" id="rd-search-results-live"></div>
                                    <button class="rd-search-form-submit fl-bigmug-line-search74" type="submit"></button>
                                </div>
                            </form>
                        </div>
                        <!-- RD Navbar Basket-->
                        <div class="rd-navbar-basket-wrap">
                            <#if ylrc_home??>
                             <button class="rd-navbar-basket fl-bigmug-line-shopping202" data-rd-navbar-toggle=".cart-inline"><span><#if cartList??>
                                 ${cartList?size}
                             </#if></span></button>
                                <div class="cart-inline">
                                    <div class="cart-inline-header">
                                        <h5 class="cart-inline-title">我的购物车:<span><#if cartList??>
                                            ${cartList?size}
                                        </#if> </span> 商品</h5>
                                        <h6 class="cart-inline-title">我的金额:<span> $${cartTotal!"0"}</span></h6>
                                    </div>
                                    <div class="cart-inline-body">
                                        <#if cartList??>
                                            <#list cartList as cart>
                                            <div class="cart-inline-item">
                                                <div class="unit unit-spacing-sm align-items-center">
                                                    <div class="unit-left">
                                                        <a class="cart-inline-figure" href="/home/shop/shop_detail?id=${cart.petGoods.id}">
                                                            <img src="/photo/view?filename=${cart.petGoods.coverPicture}" alt="" style="width: 100px;height: 90px;" /></a>
                                                    </div>
                                                    <div class="unit-body">
                                                        <h6 class="cart-inline-name"><a href="/home/shop/shop_detail?id=${cart.petGoods.id}">${cart.petGoods.name}</a></h6>
                                                        <div>
                                                            <div class="group-xs group-middle">
                                                                <div class="table-cart-stepper">
                                                                    <input class="form-input" type="number" data-zeros="true" value="1" min="1" max="${cart.petGoods.stock}"/>
                                                                </div>
                                                                <h6 class="cart-inline-title">$${cart.petGoods.price}</h6>
                                                            </div>
                                                        </div>
                                                    </div>
                                                </div>
                                            </div>
                                            </#list>
                                          </#if>


                                    </div>
                                    <div class="cart-inline-footer">
                                        <div class="group-sm">
                                            <a class="button button-primary-outline button-zakaria" href="/home/shop/cart_page">前往购物车</a>
                                        </div>
                                    </div>
                                </div>
                            <#else>
                            </#if>

                        </div><a class="rd-navbar-basket rd-navbar-basket-mobile fl-bigmug-line-shopping202 rd-navbar-fixed-element-2" href="cart-page.html"><span>2</span></a>
                    </div>
                </div>
            </div>
        </nav>
    </div>
</header>