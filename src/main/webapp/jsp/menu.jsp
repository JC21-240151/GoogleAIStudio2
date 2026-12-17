
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="ja">

<head>
    <meta charset="UTF-8">
    <title>メニュー</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <h1>メニュー</h1>

    <h2>定食</h2>

    <ul>
        <li>牛タン定食</li>
        <li>厚切り牛タン定食</li>
        <li>牛タンシチュー定食</li>
        <li>ねぎ塩牛タン定食</li>
        <li>味噌だれ牛タン定食</li>
        <li>牛タン焼き・麦飯とろろ定食</li>
        <li>牛タンカレー定食</li>
    </ul>

    <h2>単品料理</h2>

    <ul>
        <li>牛タンつくね</li>
        <li>牛タンソーセージ</li>
        <li>牛タン焼き</li>
        <li>牛タン唐揚げ</li>
        <li>牛タンのねぎ塩焼き</li>
        <li>牛タン煮込み</li>
        <li>浅漬け</li>
        <li>牛テールスープ</li>
        <li>麦飯</li>
        <li>とろろ</li>
    </ul>

    <h2>ドリンク</h2>

    <ul>
        <li>ウーロン茶</li>
        <li>緑茶</li>
        <li>コーラ</li>
        <li>ジンジャーエール</li>
        <li>オレンジジュース</li>
        <li>カルピス</li>
    </ul>

    <h2>デザート</h2>

    <ul>
        <li>バニラアイス</li>
        <li>ずんだ餅</li>
        <li>季節のシャーベット</li>
    </ul>

    <hr>

    <h2>お問い合わせ</h2>

    <form action="${pageContext.request.contextPath}/GyutanServlet" method="post">

        <input
            type="text"
            name="inquiry"
            placeholder="お問い合わせ内容"
        >

        <button type="submit">検索</button>

    </form>

    <a href="${pageContext.request.contextPath}/index.html">トップページへ戻る</a>

</body>
</html>
