package controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.ModelException;
import model.Post;
import model.User;
import model.dao.DAOFactory;


import model.dao.PostDAO;

@WebServlet(urlPatterns = {"/posts", "/posts/save", "/posts/update", "/posts/delete"})
public class PostsController  extends HttpServlet {

	private static final long serialVersionUID = 1L;
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) 
			throws ServletException, IOException {
		
		String action = req.getRequestURI();
		System.out.println(action);
		
		switch (action) {
		case "/facebook/posts": {
			loadPosts(req);
			
			// Redirecionamento para a página de tratamento (index)
			RequestDispatcher rd = req.getRequestDispatcher("/posts/posts.jsp");
			rd.forward(req, resp);
			break;
		}
		case "/facebook/posts/save" : {
			String postIdStr = req.getParameter("postId");
			if (postIdStr == null || postIdStr.isEmpty()) {
				insertPosts(req);
			} else {
				int postId = Integer.parseInt(postIdStr);
				updatePost(req, postId);
			}
			
			resp.sendRedirect("/facebook/posts");
			break;
		} case "/facebook/posts/update": {
			
			loadPost(req);
			
			RequestDispatcher rd = 
					req.getRequestDispatcher("/posts/form_posts.jsp");		
			rd.forward(req, resp);
			break;
		} case "/facebook/posts/delete": {	
			// Deletar o post
			deletePost(req);
			// Redirecionar para a listagem de posts
			resp.sendRedirect("/facebook/posts");
			break;
		} 
		default:
			throw new IllegalArgumentException("Unexpected value: " + action);
		}
	}
	private void deletePost(HttpServletRequest req) {
		String postIdStr = req.getParameter("postId");  
		int postId = Integer.parseInt(postIdStr);
		
		Post post = new Post(postId);
		
		PostDAO postDAO = DAOFactory.createDAO(PostDAO.class);	
		try {
			postDAO.delete(post); 
		} catch (ModelException e) {
			// Log no servidor
			e.printStackTrace();
		}
	}
	
	private void loadPost(HttpServletRequest req) {
		String postIdStr = req.getParameter("postId");
		int postId = Integer.parseInt(postIdStr);
		
		PostDAO postDAO = DAOFactory.createDAO(PostDAO.class);
		Post post = null;
		try {
			post = postDAO.findById(postId);
		} catch (ModelException e) {
			// Log no servidor
			e.printStackTrace();
		}
		
		// Colocar no contexto da requisição original
		req.setAttribute("post", post);	
	}
	
	private void updatePost(HttpServletRequest req, int postId){
		Post post = fillPost(req, postId);
		
		// Criar um UserDAO e atualiza o user
		PostDAO postDAO = DAOFactory.createDAO(PostDAO.class);	
		try {
			postDAO.update(post);
		} catch (ModelException e) {
			// Log no servidor
			e.printStackTrace();
		}
	}
	
	private void insertPosts(HttpServletRequest req) {
		Post post = fillPost(req, null);
		
		// Criar um UserDAO e persistir o user
		PostDAO postDAO = DAOFactory.createDAO(PostDAO.class);
		try {
			postDAO.save(post);
		} catch (ModelException e) {
			// Log no servidor
			e.printStackTrace();
		}
	}
	
	private void loadPosts(HttpServletRequest req) {
		PostDAO postDAO = DAOFactory.createDAO(PostDAO.class);
		
		List<Post> posts = List.of();
		
		try {
			posts = postDAO.listAll(); //arrumar esse aqui 
		} catch (Exception e) {
			e.printStackTrace(); // Só loga no servidor
		}
		
		// Adiciona a lista de usuários na requisição original
		req.setAttribute("posts", posts);
	}
	
	private Post fillPost(HttpServletRequest req, Integer postId) {
		// Recuperar os dados do form
		
		String content = req.getParameter("content");
		String date = req.getParameter("post_date");
		
		
		// Criar um post a partir dos dados do form
		Post post;
		if (postId == null) post = new Post();
		else post = new Post(postId);
		
		
		post.setContent(content);
		
		try {
	        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat("yyyy-MM-dd");
	        post.setPostDate(sdf.parse(date));
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		
		User user = new User(1);
		post.setUser(user);
		
		return post;
	}
}


