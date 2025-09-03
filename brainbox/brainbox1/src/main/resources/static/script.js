const apiBase = "/api/articles";

function fetchArticles() {
  fetch(apiBase)
    .then(res => res.json())
    .then(data => {
      const container = document.getElementById("articles");
      container.innerHTML = "";
      data.forEach(article => renderArticle(article));
    });
}

function renderArticle(article) {
  const div = document.createElement("div");
  div.className = "article-card";
  div.innerHTML = `
    <h3>${article.title}</h3>
    <p><strong>Author:</strong> ${article.author}</p>
    <p>${article.content}</p>
    <p><em>Posted on:</em> ${new Date(article.createdAt).toLocaleString()}</p>
    <button onclick="editArticle(${article.id})">✏️ Edit</button>
    <button onclick="deleteArticle(${article.id})">🗑️ Delete</button>

    <div>
      <h4>Comments</h4>
      <div id="comments-${article.id}"></div>
      <input type="text" placeholder="Add comment..." id="comment-input-${article.id}" />
      <button onclick="addComment(${article.id})">Add Comment</button>
    </div>
  `;
  document.getElementById("articles").appendChild(div);
  loadComments(article.id);
}

function addArticle() {
  const title = document.getElementById("title").value;
  const author = document.getElementById("author").value;
  const content = document.getElementById("content").value;

  fetch(apiBase, {
    method: "POST",
    headers: {"Content-Type": "application/json"},
    body: JSON.stringify({ title, author, content })
  })
    .then(() => {
      fetchArticles();
      document.getElementById("title").value = "";
      document.getElementById("author").value = "";
      document.getElementById("content").value = "";
    });
}

function editArticle(id) {
  const newTitle = prompt("Enter new title:");
  const newAuthor = prompt("Enter new author:");
  const newContent = prompt("Enter new content:");

  if (newTitle && newAuthor && newContent) {
    fetch(`${apiBase}/${id}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({
        title: newTitle,
        author: newAuthor,
        content: newContent
      })
    }).then(() => fetchArticles());
  }
}

function deleteArticle(id) {
  if (confirm("Are you sure you want to delete this article?")) {
    fetch(`${apiBase}/${id}`, {
      method: "DELETE"
    }).then(() => fetchArticles());
  }
}

function searchArticles() {
  const searchInput = document.getElementById("searchInput").value;
  fetch(`http://localhost:8080/api/articles/search?title=${searchInput}`)
    .then((response) => response.json())
    .then((data) => {
      displayArticles(data); // Implement this to show articles dynamically
    })
    .catch((error) => {
      console.error("Error fetching articles:", error);
    });
}

function loadComments(articleId) {
  fetch(`${apiBase}/${articleId}/comments`)
    .then(res => res.json())
    .then(comments => {
      const commentDiv = document.getElementById(`comments-${articleId}`);
      commentDiv.innerHTML = comments.map(comment => `
        <p>
          💬 ${comment.content}
          <button onclick="editComment(${articleId}, ${comment.id})">✏️</button>
          <button onclick="deleteComment(${articleId}, ${comment.id})">🗑️</button>
        </p>
      `).join("");
    });
}

function addComment(articleId) {
  const input = document.getElementById(`comment-input-${articleId}`);
  const content = input.value;

  fetch(`${apiBase}/${articleId}/comments`, {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ content })
  }).then(() => {
    input.value = "";
    loadComments(articleId);
  });
}

function editComment(articleId, commentId) {
  const newContent = prompt("Edit your comment:");
  if (newContent) {
    fetch(`${apiBase}/${articleId}/comments/${commentId}`, {
      method: "PUT",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ content: newContent })
    }).then(() => loadComments(articleId));
  }
}

function deleteComment(articleId, commentId) {
  if (confirm("Delete this comment?")) {
    fetch(`${apiBase}/${articleId}/comments/${commentId}`, {
      method: "DELETE"
    }).then(() => loadComments(articleId));
  }
}

document.addEventListener("DOMContentLoaded", fetchArticles);
