
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="ja">

<head>
    <meta charset="UTF-8">
    <title>牛タン通販</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <h1>牛タン通販</h1>

    <p>ご自宅でも本格的な牛タン料理をお楽しみいただけます。</p>

    <h2>牛タン商品一覧</h2>

    <h3>定番商品</h3>

    <ul>
        <li>味付け牛タン</li>
        <li>厚切り牛タン</li>
        <li>薄切り牛タン</li>
        <li>塩だれ牛タン</li>
        <li>味噌だれ牛タン</li>
        <li>ねぎ塩牛タン</li>
        <li>牛タン切り落とし</li>
    </ul>

    <h3>加工食品</h3>

    <ul>
        <li>牛タンソーセージ</li>
        <li>牛タンハンバーグ</li>
        <li>牛タンつくね</li>
        <li>牛タンシチュー</li>
        <li>牛タンカレー</li>
        <li>牛タン煮込み</li>
    </ul>

    <h3>セット商品</h3>

    <ul>
        <li>牛タン食べ比べセット</li>
        <li>厚切り牛タン満足セット</li>
        <li>牛タン焼肉セット</li>
        <li>牛タンギフトセット</li>
        <li>牛タンファミリーセット</li>
    </ul>

    <h3>その他の商品</h3>

    <ul>
        <li>牛テールスープ</li>
        <li>牛タンカレー用ソース</li>
        <li>牛タン専用味付けだれ</li>
    </ul>

    <hr>

    <h2>ご注文・お問い合わせ</h2>

    <p>
        商品についてのご質問やご注文に関するお問い合わせは、
        以下のフォームからご入力ください。
    </p>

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
