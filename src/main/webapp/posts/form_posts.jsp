<jsp:directive.page contentType="text/html; charset=UTF-8" />
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
	<meta charset="UTF-8">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap.min.css">
	<link rel="stylesheet" href="${pageContext.request.contextPath}/css/bootstrap-icons.css">
	<title>Cadastro de Posts</title>
</head>
<body>
	<div class="container">
		<div class="row">
			<div class="col-md-3"></div>
			
			<div class="col-md-6">
				<form action="${pageContext.request.contextPath}/posts/save" 
					  method="GET">
					<h1>${post eq null ? "Cadastro" : "Atualização"} de Posts</h1>
					
					<div class="mb-3">
						<a class="bi bi-person"
				           href="${pageContext.request.contextPath}/posts">Posts</a>
					</div>
					
					<input type="hidden" 
					       name="postId"
					       value="${post.getId()}"> 
					
					<div class="mb-3">
						<label for="content" class="form-label">
							Mensagem do Post
						</label>
						<input type="text" 
						       id="content" 
						       name="content"
						       class="form-control"
						       placeholder="Mensagem"
						       value="${post.getContent()}">
					</div>
					
					
									
					<div class="mb-3">
						<label for="post_date" class="form-label">
							Data
						</label>
						<input type="date" 
						       id="post_date"
						       name="post_date"
						       class="form-control"
						       placeholder=""
						       value="${post.getPostDate()}">
					</div>
					
					
					<button type="submit" class="btn btn-primary">
						${post eq null ? "Cadastrar" : "Atualizar"}
					</button>
				</form>
			</div>
			
			<div class="col-md-3"></div>
		</div>	
	</div>
</body>
</html>