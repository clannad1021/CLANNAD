public class Picture extends MediaItem {
    private String country;
    private int length;
    private int width;

    public Picture(int id, String title, String author, String rating, String country, int length, int width) {
        super(id, title, author, rating);
        this.country = country;
        this.length = length;
        this.width = width;
    }

    @Override
    public String getType() {
        return "Picture";
    }

    @Override
    public String getDetails() {
        return String.format("Country: %s, Dimensions: %dx%d cm", country, length, width);
    }
}
