<table class="table table-bordered">
    <thead>
    <tr>
        <th>商品图片</th>
        <th>商品名称</th>
        <th>价格</th>
    </tr>
    </thead>
    <tbody>
    <#if goodsList??>
  <#list goodsList as goods>
    <tr>
        <td>
            <img src="/photo/view?filename=${goods.coverPicture}" style="width: 150px;height: 150px"/>
        </td>
        <td>
            ${goods.name}
        </td>
        <td>
            ${goods.price}
        </td>
    </tr>
  </#list>
    </#if>

    </tbody>
</table>