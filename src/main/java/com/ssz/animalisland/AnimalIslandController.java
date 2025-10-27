package com.ssz.animalisland;

import com.ssz.animalisland.AnimalIslandEssence.Animals.Animal;
import com.ssz.animalisland.AnimalIslandEssence.Essence;
import com.ssz.animalisland.AnimalIslandEssence.EssenceFactory;
import com.ssz.animalisland.AnimalIslandEssence.EssenceLifeThread;
import com.ssz.animalisland.AnimalIslandEssence.EssenceScanner;
import com.ssz.animalisland.AnimalIslandEssence.SettingsAnotations.EssenceSettings;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.util.Duration;

import java.net.URL;
import java.util.*;
import java.util.concurrent.*;

public class AnimalIslandController implements Initializable {

    @FXML
    private Label simulationStatusLabel;
    @FXML
    private Button startButton;
    @FXML
    private Button pauseButton;
    @FXML
    private Button stopButton;
    @FXML
    private Button stepButton;
    @FXML
    private Button initButton;
    @FXML
    private Slider speedSlider;
    @FXML
    private TextField widthField;
    @FXML
    private TextField heightField;
    @FXML
    private GridPane islandGrid;
    @FXML
    private ScrollPane mapScrollPane;
    @FXML
    private Label totalEssencesLabel;
    @FXML
    private Label currentTickLabel;
    @FXML
    private ProgressBar simulationProgress;
    @FXML
    private Label selectedEssenceLabel;
    @FXML
    private TextArea essenceDetails;
    @FXML
    private TextArea logArea;


    AnimalIslandArea islandArea;
    private Timeline simulationTimeline;
    private volatile boolean isRunning = false;
    private int currentStep = 0;
    List<Class<?>> essenceClasses;
    private ExecutorService lifeSimulationExecutor;


    @Override
    public void initialize(URL location, ResourceBundle resources) {
        setupSimulationTimeline();
        loadEssenceClasses();
        setupLifeSimulationExecutor();
        log("Симуляция инициализирована. Нажмите 'Инициализировать' для создания и заселения острова.");
    }

    private void setupLifeSimulationExecutor() {
        lifeSimulationExecutor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
    }

    private void loadEssenceClasses() {
        String currentPackage = Essence.class.getPackage().getName();
        //передаем название пакета и получаем все классы с интересующей аннотацией
        essenceClasses = EssenceScanner.getClassesWithEssenceSettings(currentPackage, EssenceSettings.class);
    }


    private void setupSimulationTimeline() {
        simulationTimeline = new Timeline(new KeyFrame(
                Duration.seconds(1),
                e -> runSimulationStep()
        ));
        simulationTimeline.setCycleCount(Animation.INDEFINITE);

        // Привязка скорости к слайдеру
        speedSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            if (simulationTimeline != null) {
                simulationTimeline.setRate(newVal.doubleValue());
            }
        });
    }


    @FXML
    private void initializeIsland() {
        try {
            int width = Integer.parseInt(widthField.getText());
            int height = Integer.parseInt(heightField.getText());
            //ограничиваем размер острова чтобы все не повисло))))
            if (width <= 0 || height <= 0 || width > 200 || height > 200) {
                showError("Размеры острова должны быть между 1 и 200");
                return;
            }

            islandArea = AnimalIslandArea.getInstance(width, height);
            initializeIslandGrid();
            checkInEssence();
            updateStatistics();
            log("Остров инициализирован: " + width + "x" + height);
            updateGridDisplay();

        } catch (NumberFormatException e) {
            showError("Введите корректные числа для размеров острова");
        }
    }


    private void initializeIslandGrid() {
        islandGrid.getChildren().clear();
        islandGrid.getColumnConstraints().clear();
        islandGrid.getRowConstraints().clear();

        int width = islandArea.getWidth();
        int height = islandArea.getHeight();

        // Настройка размеров сетки
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                StackPane cell = createGridCell(x, y);
                islandGrid.add(cell, x, y);
            }
        }
        // Обновление отображения
        updateGridDisplay();
    }

    private void checkInEssence() {
        for (Class<?> e : essenceClasses) {
            EssenceSettings settings = e.getAnnotation(EssenceSettings.class);
            for (int i = 0; i < settings.maximumCountInCell(); i++) {
                Essence essence = null;
                if (Essence.class.isAssignableFrom(e)) {
                    try {
                        essence = EssenceFactory.createEssence((Class<? extends Essence>) e);
                        islandArea.addEssenceToRandomGex(essence);
                    } catch (Exception ex) {
                        System.err.println("Ошибка создания сущности " + e.getSimpleName() + ": " + ex.getMessage());
                    }
                } else {
                    //System.out.println("Класс " + e.getSimpleName() + " не является сущностью Essence");
                }
            }
        }
    }

    private StackPane createGridCell(int x, int y) {
        Rectangle rect = new Rectangle(20, 20);
        rect.setFill(Color.LIGHTGREEN);
        rect.setStroke(Color.GRAY);

        Text text = new Text();
        text.setStyle("-fx-font-size: 8px;");

        StackPane cell = new StackPane(rect, text);
        cell.setOnMouseClicked(e -> handleCellClick(x, y, e));

        return cell;
    }

    private void handleCellClick(int x, int y, MouseEvent event) {
        Gex gex = islandArea.getAnimalIslandGex(x, y);
        List<Essence> essences = gex.getEssences();

        if (!essences.isEmpty()) {
            showEssenceDetails(essences);
        } else {
            selectedEssenceLabel.setText("Клетка пуста");
            essenceDetails.clear();
        }
    }

    private void showEssenceDetails(List<Essence> essences) {
        selectedEssenceLabel.setText("Количество: " + essences.size());
        essenceDetails.setText(createGexInfo(essences));
    }

    private String createGexInfo(List<Essence> essences) {
        StringBuilder builder = new StringBuilder();
        try {
            for (Essence essence : essences) {
                if (essence instanceof Animal) {
                    builder.append(essence.getAvatar())
                            .append(essence.getName()).append(" ")
                            .append("Вес ").append(essence.getWeight()).append(" ")
                            .append("Скорость ").append(essence.getMovementSpeed()).append(" ")
                            .append("Max ").append(essence.getMaximumCountInCell()).append(" ")
                            .append("Сытость ").append(((Animal) essence).getCurrentSatiety() / essence.getNeedFoodToFullSatisfied() * 100)
                            .append("%").append("\n");
                } else {
                    builder.append(essence.getAvatar())
                            .append(essence.getName()).append(" ")
                            .append("Вес ").append(essence.getWeight()).append(" ")
                            .append("Max ").append(essence.getMaximumCountInCell()).append(" ")
                            .append("\n");
                }
            }

        } catch (NullPointerException ignored) {
        }
        return builder.toString();
    }

    @FXML
    private void startSimulation() {
        if (islandArea == null) {
            showError("Сначала инициализируйте остров");
            return;
        }

        isRunning = true;
        simulationTimeline.play();
        updateControlStates();
        simulationStatusLabel.setText("Статус: Запущено");
        simulationStatusLabel.setStyle("-fx-text-fill: green;");
        log("Симуляция запущена");
    }

    @FXML
    private void pauseSimulation() {
        isRunning = false;
        simulationTimeline.pause();
        updateControlStates();
        simulationStatusLabel.setText("Статус: На паузе");
        simulationStatusLabel.setStyle("-fx-text-fill: orange;");
        updateGridDisplay();
        log("Симуляция на паузе");
    }

    @FXML
    private void stopSimulation() {
        isRunning = false;
        simulationTimeline.stop();
        currentStep = 0;
        updateControlStates();
        simulationStatusLabel.setText("Статус: Остановлено");
        simulationStatusLabel.setStyle("-fx-text-fill: red;");
        updateGridDisplay();
        log("Симуляция остановлена");
    }

    @FXML
    private void stepSimulation() {
        if (islandArea == null) {
            showError("Сначала инициализируйте остров");
            return;
        }
        runSimulationStep();
    }

    private void runSimulationStep() {
        currentStep++;

        Platform.runLater(() -> {

            simulateEssenceBehavior();
            updateGridDisplay();
            updateStatistics();

            currentTickLabel.setText("Начало хода: " + currentStep);
            simulationProgress.setProgress((double) currentStep % 100 / 100);
        });
    }

    private void simulateEssenceBehavior() {
        // - Движение
        // - Питание
        // - Размножение
        // - Смерть
        List<Future<?>> futures = new ArrayList<>();
        List<Essence> allEssence = islandArea.getAllEssence();
        for (Essence essence : allEssence) {
            EssenceLifeThread movementTask = new EssenceLifeThread(essence, islandArea);
            Future<?> future = lifeSimulationExecutor.submit(movementTask);
            futures.add(future);
        }
        // Ждем завершения всех движений
        for (Future<?> future : futures) {
            try {
                future.get(5000, TimeUnit.MILLISECONDS); // Ждем до 5000ms
            } catch (TimeoutException e) {
                future.cancel(true);
            } catch (Exception e) {
                // Игнорируем
            }
        }
        log("Ход " + currentStep + " выполнен");
    }

    private void updateGridDisplay() {
        if (islandArea == null) return;

        for (int x = 0; x < islandArea.getWidth(); x++) {
            for (int y = 0; y < islandArea.getHeight(); y++) {
                updateGridCell(x, y);
            }
        }
    }

    private void updateGridCell(int x, int y) {
        StackPane cell = (StackPane) islandGrid.getChildren().get(
                x * islandArea.getHeight() + y
        );

        Rectangle rect = (Rectangle) cell.getChildren().get(0);
        Text text = (Text) cell.getChildren().get(1);

        Gex gex = islandArea.getAnimalIslandGex(x, y);
        int essenceCount = gex.getEssences().size();

        // Обновление цвета в зависимости от количества сущностей
        if (essenceCount == 0) {
            rect.setFill(Color.LIGHTGREEN);
        } else if (essenceCount < 5) {
            rect.setFill(Color.YELLOW);
        } else if (essenceCount < 10) {
            rect.setFill(Color.ORANGE);
        } else {
            rect.setFill(Color.RED);
        }

        text.setText(String.valueOf(essenceCount));
    }

    private void updateStatistics() {
        if (islandArea != null) {
            int totalEssences = islandArea.getTotalEssenceCount();
            totalEssencesLabel.setText("Всего сущностей: " + totalEssences);
        }
    }

    private void updateControlStates() {
        startButton.setDisable(isRunning);
        pauseButton.setDisable(!isRunning);
        stepButton.setDisable(isRunning);
    }

    private void log(String message) {
        Platform.runLater(() -> {
            logArea.appendText("[T" + currentStep + "] " + message + "\n");
            // Автопрокрутка к последнему сообщению
            logArea.setScrollTop(Double.MAX_VALUE);
        });
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}