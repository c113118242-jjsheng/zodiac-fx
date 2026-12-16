/**
 * 計算類別 Score：儲存三科分數，計算平均與等第。
 */
public class Score {
    private int chinese;
    private int english;
    private int math;

    /** 設定三科分數 */
    public void setScores(int a, int b, int c) {
        this.chinese = a;
        this.english = b;
        this.math = c;
    }

    /** 傳回平均 */
    public double getAverage() {
        return (chinese + english + math) / 3.0;
    }

    /** 傳回等第：90以上A、80~89 B、70~79 C、60~69 D、60以下F */
    public String getGrade() {
        double avg = getAverage();
        if (avg >= 90) return "A";
        if (avg >= 80) return "B";
        if (avg >= 70) return "C";
        if (avg >= 60) return "D";
        return "F";
    }
}
