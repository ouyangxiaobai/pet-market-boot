<table class="table table-bordered">
    <thead>
    <tr>
        <th>商品图片</th>
        <th>商品名称</th>
        <th>数量</th>
        <th>价格</th>
    </tr>
    </thead>
    <tbody>
    <#if orderItemList??>
  <#list orderItemList as orderItem>
    <tr>
        <td>
            <img src="/photo/view?filename=${orderItem.petGoods.coverPicture}" style="width: 150px;height: 150px"/>
        </td>
        <td>
            ${orderItem.petGoods.name}
        </td>
        <td>
            ${orderItem.num}
        </td>
        <td>
            ${orderItem.money}
        </td>
    </tr>
  </#list>
    </#if>

    </tbody>
</table>