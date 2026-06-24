public class HurricaneRowData {

    private int year;
    private int aceIndex;
    private int tropicalStorms;
    private int hurricanes;
    private int majorHurricanes;

    public HurricaneRowData(int year, int aceIndex, int tropicalStorms,
                            int hurricanes, int majorHurricanes) {
        this.year            = year;
        this.aceIndex        = aceIndex;
        this.tropicalStorms  = tropicalStorms;
        this.hurricanes      = hurricanes;
        this.majorHurricanes = majorHurricanes;
    }

    public int getYear()            { return year; }
    public int getAceIndex()        { return aceIndex; }
    public int getTropicalStorms()  { return tropicalStorms; }
    public int getHurricanes()      { return hurricanes; }
    public int getMajorHurricanes() { return majorHurricanes; }

    @Override
    public String toString() {
        return String.format("%10d %10d %10d %10d %10d",
            year, aceIndex, tropicalStorms, hurricanes, majorHurricanes);
    }
}
