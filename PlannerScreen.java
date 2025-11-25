import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;

public class PlannerScreen {

    private BorderPane view;
    private HashMap<LocalDate, String> notes = new HashMap<>();
    private LocalDate selectedDate = null;
    private YearMonth currentYearMonth;
    private Label monthYearLabel;
    private GridPane calendarGrid;
    private TextArea notesArea;
    private VBox dayDetailsPanel;

    private static final String BACKGROUND_STYLE = "-fx-background-color: linear-gradient(to bottom right, #f8d7da, #d1ecf1);";
    private static final String PANEL_STYLE = "-fx-background-color: rgba(255, 255, 255, 0.9); -fx-border-color: #f5c6cb; -fx-border-radius: 10; -fx-background-radius: 10;";
    private static final String BUTTON_STYLE = "-fx-background-color: #f5c6cb; -fx-text-fill: #721c24; -fx-font-weight: bold; -fx-border-radius: 5; -fx-background-radius: 5;";
    private static final String HOVER_BUTTON_STYLE = "-fx-background-color: #f1b0b7; -fx-text-fill: #721c24; -fx-font-weight: bold; -fx-border-radius: 5; -fx-background-radius: 5;";

    public PlannerScreen() {
        view = new BorderPane();
        view.setStyle(BACKGROUND_STYLE);
        currentYearMonth = YearMonth.of(2025, 11); // Start with November 2025

        initializeHeader();
        initializeCalendar();
        initializeRightPanel();

        view.setTop(createHeader());
        view.setCenter(createCenterPanel());
        view.setRight(createRightPanel());
    }

    private HBox createHeader() {
        monthYearLabel = new Label(currentYearMonth.getMonth().toString() + " " + currentYearMonth.getYear());
        monthYearLabel.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        monthYearLabel.setTextFill(Color.web("#721c24"));

        Button prevBtn = new Button("←");
        Button nextBtn = new Button("→");

        styleNavigationButton(prevBtn);
        styleNavigationButton(nextBtn);

        prevBtn.setOnAction(e -> {
            currentYearMonth = currentYearMonth.minusMonths(1);
            updateCalendar();
        });

        nextBtn.setOnAction(e -> {
            currentYearMonth = currentYearMonth.plusMonths(1);
            updateCalendar();
        });

        HBox header = new HBox(20, prevBtn, monthYearLabel, nextBtn);
        header.setAlignment(Pos.CENTER);
        header.setPadding(new Insets(15));
        header.setStyle(PANEL_STYLE);

        return header;
    }

    private void styleNavigationButton(Button button) {
        button.setStyle(BUTTON_STYLE);
        button.setMinSize(40, 40);
        button.setOnMouseEntered(e -> button.setStyle(HOVER_BUTTON_STYLE));
        button.setOnMouseExited(e -> button.setStyle(BUTTON_STYLE));
    }

    private VBox createCenterPanel() {
        calendarGrid = new GridPane();
        calendarGrid.setHgap(8);
        calendarGrid.setVgap(8);
        calendarGrid.setPadding(new Insets(15));
        calendarGrid.setStyle(PANEL_STYLE);

        // Day headers
        String[] days = {"Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat"};
        for (int i = 0; i < days.length; i++) {
            Label dayLabel = new Label(days[i]);
            dayLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            dayLabel.setTextFill(Color.web("#155724"));
            dayLabel.setAlignment(Pos.CENTER);
            dayLabel.setMaxWidth(Double.MAX_VALUE);
            calendarGrid.add(dayLabel, i, 0);
        }

        updateCalendar();

        VBox centerPanel = new VBox(10, calendarGrid);
        centerPanel.setPadding(new Insets(10));
        centerPanel.setAlignment(Pos.CENTER);

        return centerPanel;
    }

    private VBox createRightPanel() {
        VBox rightPanel = new VBox(15);
        rightPanel.setPadding(new Insets(15));
        rightPanel.setStyle(PANEL_STYLE);
        rightPanel.setPrefWidth(300);

        // Notes section
        Label notesLabel = new Label("Notes for Selected Day");
        notesLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        notesLabel.setTextFill(Color.web("#721c24"));

        notesArea = new TextArea();
        notesArea.setPromptText("Select a day to add notes...");
        notesArea.setWrapText(true);
        notesArea.setPrefHeight(200);
        notesArea.setStyle("-fx-control-inner-background: #f8f9fa; -fx-border-color: #b8daff;");

        // Day details section
        Label detailsLabel = new Label("Day Details");
        detailsLabel.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        detailsLabel.setTextFill(Color.web("#721c24"));

        dayDetailsPanel = new VBox(5);
        dayDetailsPanel.setStyle("-fx-background-color: #f8f9fa; -fx-border-color: #b8daff; -fx-border-radius: 5; -fx-padding: 10;");
        dayDetailsPanel.setPrefHeight(300);

        // Save button
        Button saveBtn = new Button("Save Notes");
        saveBtn.setStyle(BUTTON_STYLE);
        saveBtn.setMaxWidth(Double.MAX_VALUE);
        saveBtn.setOnMouseEntered(e -> saveBtn.setStyle(HOVER_BUTTON_STYLE));
        saveBtn.setOnMouseExited(e -> saveBtn.setStyle(BUTTON_STYLE));

        saveBtn.setOnAction(e -> saveNotes());

        rightPanel.getChildren().addAll(notesLabel, notesArea, saveBtn, detailsLabel, dayDetailsPanel);
        return rightPanel;
    }

    private void initializeHeader() {}
    private void initializeCalendar() {}
    private void initializeRightPanel() {}

    private void updateCalendar() {
        calendarGrid.getChildren().removeIf(node -> GridPane.getRowIndex(node) != null && GridPane.getRowIndex(node) > 0);

        monthYearLabel.setText(currentYearMonth.getMonth().toString() + " " + currentYearMonth.getYear());

        LocalDate firstDay = currentYearMonth.atDay(1);
        int daysInMonth = currentYearMonth.lengthOfMonth();
        int startDayOfWeek = firstDay.getDayOfWeek().getValue() % 7; // Convert to Sunday-start

        int row = 1;
        int col = startDayOfWeek;

        for (int day = 1; day <= daysInMonth; day++) {
            LocalDate date = currentYearMonth.atDay(day);
            VBox dayCell = createDayCell(date, day);
            calendarGrid.add(dayCell, col, row);

            col++;
            if (col > 6) {
                col = 0;
                row++;
            }
        }
    }

    private VBox createDayCell(LocalDate date, int day) {
        VBox dayCell = new VBox(2);
        dayCell.setAlignment(Pos.TOP_CENTER);
        dayCell.setPadding(new Insets(8));
        dayCell.setStyle("-fx-background-color: #ffffff; -fx-border-color: #f5c6cb; -fx-border-radius: 5;");
        dayCell.setPrefSize(80, 80);

        Label dayLabel = new Label(String.valueOf(day));
        dayLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        dayLabel.setTextFill(Color.web("#721c24"));

        // Display note preview
        String note = notes.get(date);
        Label notePreview = new Label();
        if (note != null && !note.trim().isEmpty()) {
            String preview = note.length() > 15 ? note.substring(0, 15) + "..." : note;
            notePreview.setText(preview);
            notePreview.setFont(Font.font("Arial", 10));
            notePreview.setTextFill(Color.web("#155724"));
            notePreview.setWrapText(true);
            dayCell.setStyle("-fx-background-color: #d4edda; -fx-border-color: #c3e6cb; -fx-border-radius: 5;");
        }

        dayCell.getChildren().add(dayLabel);
        if (note != null && !note.trim().isEmpty()) {
            dayCell.getChildren().add(notePreview);
        }

        dayCell.setOnMouseClicked(e -> selectDate(date));

        return dayCell;
    }

    private void selectDate(LocalDate date) {
        selectedDate = date;

        // Update notes area
        notesArea.setText(notes.getOrDefault(date, ""));

        // Update day details
        updateDayDetails(date);

        // Highlight selected date
        for (var node : calendarGrid.getChildren()) {
            if (node instanceof VBox) {
                node.setStyle(node.getStyle().contains("d4edda") ?
                        "-fx-background-color: #d4edda; -fx-border-color: #c3e6cb; -fx-border-radius: 5;" :
                        "-fx-background-color: #ffffff; -fx-border-color: #f5c6cb; -fx-border-radius: 5;");
            }
        }
    }

    private void updateDayDetails(LocalDate date) {
        dayDetailsPanel.getChildren().clear();

        Label dateLabel = new Label("Selected: " + date.toString());
        dateLabel.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        dateLabel.setTextFill(Color.web("#721c24"));

        String note = notes.get(date);
        Label noteLabel = new Label("Planned Items:");
        noteLabel.setFont(Font.font("Arial", FontWeight.BOLD, 12));

        TextArea detailsArea = new TextArea();
        detailsArea.setEditable(false);
        detailsArea.setWrapText(true);
        detailsArea.setPrefHeight(200);
        detailsArea.setStyle("-fx-control-inner-background: #f8f9fa; -fx-border-color: #b8daff;");

        if (note != null && !note.trim().isEmpty()) {
            detailsArea.setText(note);
        } else {
            detailsArea.setText("No plans for this day.");
        }

        dayDetailsPanel.getChildren().addAll(dateLabel, noteLabel, detailsArea);
    }

    private void saveNotes() {
        if (selectedDate != null) {
            notes.put(selectedDate, notesArea.getText());
            updateCalendar();
            updateDayDetails(selectedDate);

            // Show confirmation
            Alert saved = new Alert(Alert.AlertType.INFORMATION);
            saved.setHeaderText("Notes Saved");
            saved.setContentText("Notes for " + selectedDate + " have been saved.");
            saved.show();
        } else {
            Alert warning = new Alert(Alert.AlertType.WARNING);
            warning.setHeaderText("No Date Selected");
            warning.setContentText("Please select a date first.");
            warning.show();
        }
    }

    public Parent getView() {
        return view;
    }
}