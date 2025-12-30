<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>ELM API</title>
</head>
<body>
<h1>ELM Servlet API Server</h1>
<p>Server is running on: <%= request.getScheme() %>://<%= request.getServerName() %>
    :<%= request.getServerPort() %><%= request.getContextPath() %>
</p>
<p>Test API: <a href="<%= request.getContextPath() %>/test/hello">/test/hello</a></p>
</body>
</html>