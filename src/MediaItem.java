public abstract class MediaItem {
    private int id;
    private String title;
    private String author;
    private String rating;

    public MediaItem(int id, String title, String author, String rating) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.rating = rating;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public String getRating() {
        return rating;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public abstract String getType(); // 子类实现，返回物品类型

    public abstract String getDetails(); // 子类实现，返回物品详细信息

    @Override
    public String toString() {
        return String.format(
                "%s{id=%d, title='%s', author='%s', rating='%s', details='%s'}",
                getType(), id, title, author, rating, getDetails()
        );
    }
}
