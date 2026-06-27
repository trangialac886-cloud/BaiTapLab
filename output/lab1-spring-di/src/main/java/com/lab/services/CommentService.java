import org.springframework.beans.factory.annotation.Qualifier;

public CommentService(
        @Qualifier("DBCommentRepository") CommentRepository repo, // Hoặc đổi sang "fileCommentRepository"
        CommentNotificationProxy proxy) {
    this.commentRepository = repo;
    this.notificationProxy = proxy;
    System.out.println("[INIT] CommentService created!");
}