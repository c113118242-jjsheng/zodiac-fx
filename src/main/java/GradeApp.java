import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class GradeApp extends Application {

    @Override
    public void start(Stage stage) {
        Label title = new Label("成績等第計算");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        // 三個分數輸入框
        TextField chineseField = new TextField();
        TextField englishField = new TextField();
        TextField mathField = new TextField();
        chineseField.setPromptText("0 ~ 100");
        englishField.setPromptText("0 ~ 100");
        mathField.setPromptText("0 ~ 100");

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setAlignment(Pos.CENTER);
        grid.add(new Label("國文："), 0, 0);
        grid.add(chineseField, 1, 0);
        grid.add(new Label("英文："), 0, 1);
        grid.add(englishField, 1, 1);
        grid.add(new Label("數學："), 0, 2);
        grid.add(mathField, 1, 2);

        // 計算按鈕
        Button calcBtn = new Button("計算");

        // 顯示結果的地方
        Label resultLabel = new Label("請輸入三科分數後按「計算」");
        resultLabel.setStyle("-fx-font-size: 16px;");

        Score score = new Score();

        calcBtn.setOnAction(e -> {
            try {
                int a = Integer.parseInt(chineseField.getText().trim());
                int b = Integer.parseInt(englishField.getText().trim());
                int c = Integer.parseInt(mathField.getText().trim());

                if (!inRange(a) || !inRange(b) || !inRange(c)) {
                    resultLabel.setText("⚠ 分數必須在 0 ~ 100 之間");
                    return;
                }

                score.setScores(a, b, c);
                resultLabel.setText(String.format("平均 %.1f，等第 %s",
                        score.getAverage(), score.getGrade()));
            } catch (NumberFormatException ex) {
                resultLabel.setText("⚠ 請在三個欄位都輸入整數分數");
            }
        });

        VBox root = new VBox(16, title, grid, calcBtn, resultLabel);
        root.setPadding(new Insets(24));
        root.setAlignment(Pos.CENTER);

        stage.setTitle("成績等第");
        stage.setScene(new Scene(root, 360, 330));
        stage.show();
    }

    private boolean inRange(int n) {
        return n >= 0 && n <= 100;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
