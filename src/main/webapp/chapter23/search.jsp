<%@page contentType="text/html; charset=UTF-8"%>
<%@include file="../heder.html"%>

<p>検索キーワードを入力してください</p>
<from action="Search.action" method="post">
<input type="text" name="keyword">
<inout type="submit" value="検索">
</from>

<%@include file="../footer.html"%>
