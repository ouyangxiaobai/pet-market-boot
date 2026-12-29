<script src="/home/js/core.min.js"></script>
    <script src="/home/js/script.js"></script>
 <script src="/admin/js/jconfirm/jquery-confirm.min.js"></script>
    <script src="/home/js/common.js"></script>
<script type="text/javascript">
    var currentUrl=location.pathname;
    $(".rd-nav-item").each(function(i,e){
      var href=$(e).find("a").attr("href");
        var currentUrls=href.split("/");
        if(currentUrl.indexOf(currentUrls[2]) >= 0){
          $(e).siblings().removeClass("active");
        $(e).addClass("active");
      }
    })

</script>