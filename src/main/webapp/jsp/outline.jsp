<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="ja">

<head>
    <meta charset="UTF-8">
    <title>概略</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <h1>店舗概要</h1>

    <p>牛タン店の紹介ページです。</p>

    <p>住所：宮城県仙台市（サンプル）</p>

    <p>営業時間：11:00～21:00（サンプル）</p>

    <p>定休日：火曜日（サンプル）</p>

    <h2>アクセス</h2>

    <p>店舗周辺の地図を掲載する場所</p>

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