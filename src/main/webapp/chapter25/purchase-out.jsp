<%@page contentType="text/html; charset=UTF-8" %>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@include file="../header.html" %>
<%@include file="menu.jsp" %>

<div style="margin: 20px;">
    <h2>商品購入一覧</h2>

    <%-- 構造をシンプルに直し、タグの閉じ忘れを解消しました --%>
    <table style="border-collapse: separate; border-spacing: 20px 10px;">
        <c:forEach var="item" items="${cart}">
            <tr>
                <td style="vertical-align: middle;">商品${item.product.id}</td>
                
                <td style="avertical-align: middle;">
                    <%-- 1. 正しいパス指定 --%>
                    <img src="${pageContext.request.contextPath}/image/${item.product.id}.jpg" 
                         height="110" 
                         style="display: block; border: 1px solid #ccc;">
                </td>
                
                <td style="vertical-align: middle;">${item.product.name}</td>
                <td style="vertical-align: middle;">${item.product.price}円</td>
                <td style="vertical-align: middle;">${item.count}個</td>
            </tr>
        </c:forEach>
    </table>

    <hr style="border: 0; border-top: 1px solid #eee; margin: 30px 0;">

    <div style="line-height: 2.5; font-size: 1.2em;">
        <%-- 打ち込んだ名前と住所を反映 --%>
        <p><strong>${param.name}</strong> さん、購入手続きが完了しました。</p>
        <p><strong>${param.address}</strong> にお届けします。</p>
    </div>
</div>

<%@include file="../footer.html" %>