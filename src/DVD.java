public class DVD extends MediaItem {
    private String chupingfang;
    private int year;
    private int time;

    public DVD(int id, String title, String author, String rating, String chupingfang, int year, int time) {
        super(id, title, author, rating);
        this.chupingfang = chupingfang;
        this.year = year;
        this.time = time;
    }

    @Override
    public String getType() {
        return "DVD";
    }

    @Override
    public String getDetails() {
        return String.format("Producer: %s, Year: %d, Duration: %d mins", chupingfang, year, time);
    }
}

