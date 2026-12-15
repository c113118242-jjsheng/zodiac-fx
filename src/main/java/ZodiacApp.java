import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.time.DateTimeException;
import java.time.LocalDate;

public class ZodiacApp extends Application {

    /** 四大元素（象） */
    enum Element {
        FIRE("火象"), EARTH("土象"), AIR("風象"), WATER("水象");

        final String label;
        Element(String label) { this.label = label; }
    }

    /** 十二星座：名稱、符號、元素、起訖日期（以 月*100+日 表示） */
    enum Zodiac {
        CAPRICORN("魔羯座", "♑", Element.EARTH, 1222, 119),   // 跨年
        AQUARIUS("水瓶座", "♒", Element.AIR,   120, 218),
        PISCES("雙魚座",   "♓", Element.WATER, 219, 320),
        ARIES("牡羊座",    "♈", Element.FIRE,  321, 419),
        TAURUS("金牛座",   "♉", Element.EARTH, 420, 520),
        GEMINI("雙子座",   "♊", Element.AIR,   521, 621),
        CANCER("巨蟹座",   "♋", Element.WATER, 622, 722),
        LEO("獅子座",      "♌", Element.FIRE,  723, 822),
        VIRGO("處女座",    "♍", Element.EARTH, 823, 922),
        LIBRA("天秤座",    "♎", Element.AIR,   923, 1023),
        SCORPIO("天蠍座",  "♏", Element.WATER, 1024, 1122),
        SAGITTARIUS("射手座", "♐", Element.FIRE, 1123, 1221);

        final String name;
        final String symbol;
        final Element element;
        final int start;
        final int end;

        Zodiac(String name, String symbol, Element element, int start, int end) {
            this.name = name;
            this.symbol = symbol;
            this.element = element;
            this.start = start;
            this.end = end;
        }

        boolean contains(int md) {
            if (start > end) {               // 魔羯座：12/22 ~ 1/19
                return md >= start || md <= end;
            }
            return md >= start && md <= end;
        }

        static Zodiac of(int month, int day) {
            int md = month * 100 + day;
            for (Zodiac z : values()) {
                if (z.contains(md)) return z;
            }
            throw new IllegalArgumentException("無法判斷星座");
        }
    }

    @Override
    public void start(Stage stage) {
        Label title = new Label("十二星座查詢");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        ComboBox<Integer> monthBox = new ComboBox<>();
        for (int i = 1; i <= 12; i++) monthBox.getItems().add(i);
        monthBox.setPromptText("月");

        ComboBox<Integer> dayBox = new ComboBox<>();
        for (int i = 1; i <= 31; i++) dayBox.getItems().add(i);
        dayBox.setPromptText("日");

        HBox inputRow = new HBox(8, monthBox, new Label("月"), dayBox, new Label("日"));
        inputRow.setAlignment(Pos.CENTER);

        Button queryBtn = new Button("查詢星座");

        Label result = new Label("請選擇你的出生月日");
        result.setStyle("-fx-font-size: 16px;");
        result.setWrapText(true);

        queryBtn.setOnAction(e -> {
            Integer m = monthBox.getValue();
            Integer d = dayBox.getValue();
            if (m == null || d == null) {
                result.setText("⚠ 請先選擇月份與日期");
                return;
            }
            try {
                LocalDate.of(2024, m, d);   // 用閏年驗證，讓 2/29 也合法
            } catch (DateTimeException ex) {
                result.setText("⚠ " + m + " 月沒有 " + d + " 日，請重新選擇");
                return;
            }
            Zodiac z = Zodiac.of(m, d);
            result.setText(String.format("你的星座是：%s %s%n屬於：%s",
                    z.symbol, z.name, z.element.label));
        });

        VBox root = new VBox(16, title, inputRow, queryBtn, result);
        root.setPadding(new Insets(24));
        root.setAlignment(Pos.CENTER);

        stage.setTitle("十二星座查詢");
        stage.setScene(new Scene(root, 380, 280));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
