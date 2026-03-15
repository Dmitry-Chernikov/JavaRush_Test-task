/**
 * Класс реализует логику игры "Крестики-Нолики".
 * Игра поддерживает взаимодействие с пользователем через мышь и клавиатуру.
 * Используется движок JavaRush Game Engine для отрисовки игрового поля.
 */
package com.javarush.games.ticktacktoe;

import com.javarush.engine.cell.*;

public class TicTacToeGame extends Game {

    private static final int SIZE = 3;
    private int [][] model = new int[SIZE][SIZE];
    private int currentPlayer = 0;
    private boolean isGameStopped = true;

    /**
     * Проверяет, выиграет ли игрок при ходе в указанную ячейку.
     * @param x координата X (строка)
     * @param y координата Y (столбец)
     * @param player номер игрока (1 - крестик, 2 - нолик)
     * @return true, если игрок выигрывает при таком ходе
     */
    public boolean checkFutureWin(int x, int y, int player) {
        if (model[x][y] != 0) return false;

        model[x][y] = player;
        boolean result = checkWin(y, x, player);
        model[x][y] = 0;
        return result;
    }

    /**
     * Выполняет ход компьютера по заданной стратегии:
     * 1. Сначала пытается выиграть.
     * 2. Затем блокирует победу игрока.
     * 3. Если нет возможности, ходит в центр.
     * 4. В противном случае выбирает первую доступную ячейку.
     */
    public void computerTurn(){
        int middle = (SIZE % 2 == 0) ? SIZE / 2 : (SIZE - 1) / 2 ;

        if (model[middle][middle] == 0) {
            setSignAndCheck(middle, middle);
            return;
        }

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (checkFutureWin(i, j, currentPlayer)) {
                    setSignAndCheck(i, j);
                    return;
                }
            }
        }

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (checkFutureWin(i, j, (3 - currentPlayer))) {
                    setSignAndCheck(i, j);
                    return;
                }
            }
        }

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (model[i][j] == 0) {
                    setSignAndCheck(i, j);
                    return;
                }
            }
        }
    }

    /**
     * Обрабатывает событие нажатия клавиши.
     * SPACE - перезапускает игру.
     * ESCAPE - также перезапускает игру.
     * @param key нажатая клавиша
     */
    public void onKeyPress(Key key) {
        switch (key) {
            case SPACE:
                if (isGameStopped) {
                    startGame();
                    updateView();
                }
                break;
            case ESCAPE:
                startGame();
                updateView();
                break;
        }
    }

    /**
     * Проверяет наличие свободных ячеек на поле.
     * @return true, если есть хотя бы одна пустая ячейка
     */
    public boolean hasEmptyCell(){
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (model[i][j] == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Устанавливает значение текущего игрока в указанную ячейку,
     * обновляет отображение, проверяет победу и передаёт ход следующему игроку.
     * @param x координата X (строка)
     * @param y координата Y (столбец)
     */
    public void setSignAndCheck(int x, int y) {
        model[x][y] = currentPlayer;
        updateView();

        if (checkWin(y, x, currentPlayer)) {
            isGameStopped = true;
            if (currentPlayer == 1) {
                showMessageDialog(Color.NONE, "You Win!", Color.GREEN, 75);
            }else{
                showMessageDialog(Color.NONE, "Game Over", Color.RED, 75);
            }
            return;
        }

        if (!hasEmptyCell() && !isGameStopped) {
            isGameStopped = true;
            showMessageDialog(Color.NONE, "Draw!", Color.BLUE, 75);
            return;
        }

        currentPlayer = 3 - currentPlayer;
    }

    /**
     * Проверяет, выиграл ли игрок после последнего хода.
     * @param x координата X (строка)
     * @param y координата Y (столбец)
     * @param player номер игрока (1 - крестик, 2 - нолик)
     * @return true, если игрок выиграл
     */
    public boolean checkWin(int x, int y, int player) {
        return  checkHorizon(x, y, player) ||
                checkVertical(x, y, player) ||
                checkLeftDiagonal(x, y, player) ||
                checkRightDiagonal(x, y, player);
    }

    /**
     * Проверяет победу по горизонтали.
     * @param x координата X (строка)
     * @param y координата Y (столбец)
     * @param player номер игрока
     * @return true, если игрок выиграл по горизонтали
     */
    public boolean checkHorizon (int x, int y, int player){
        int count = 0;
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (model[j][i] == player) {
                    count++;
                }
            }
            if (count == SIZE){
                return true;
            } else {
                count = 0;
            }
        }
        return false;
    }

    /**
     * Проверяет победу по вертикали.
     * @param x координата X (строка)
     * @param y координата Y (столбец)
     * @param player номер игрока
     * @return true, если игрок выиграл по вертикали
     */
    public boolean checkVertical (int x, int y, int player){
        int count = 0;
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (model[i][j] == player) {
                    count++;
                }
            }
            if (count == SIZE){
                return true;
            } else {
                count = 0;
            }
        }
        return false;
    }

    /**
     * Проверяет победу по левой диагонали (слева сверху направо вниз).
     * @param x координата X (строка)
     * @param y координата Y (столбец)
     * @param player номер игрока
     * @return true, если игрок выиграл по левой диагонали
     */
    public boolean checkLeftDiagonal (int x, int y, int player){
        int count = 0;
        for (int i = 0; i < SIZE; i++) {
            if (model[i][i] == player) {
                count++;
            }
        }
        return count == SIZE;
    }

    /**
     * Проверяет победу по правой диагонали (справа сверху налево вниз).
     * @param x координата X (строка)
     * @param y координата Y (столбец)
     * @param player номер игрока
     * @return true, если игрок выиграл по правой диагонали
     */
    public boolean checkRightDiagonal (int x, int y, int player){
        int count = 0;
        for (int i = SIZE - 1; i >= 0; i--){
            if (model[(SIZE - 1) - i][i] == player) {
                count++;
            }
        }
        return count == SIZE;
    }

    /**
     * Обрабатывает событие левого клика мыши.
     * Если ячейка пустая и игра не остановлена — ставит символ игрока,
     * проверяет победу и передаёт ход компьютеру.
     * @param x координата X (строка)
     * @param y координата Y (столбец)
     */
    public void onMouseLeftClick(int x, int y) {
        if (model[x][y] != 0 || isGameStopped) {
            return;
        }
        setSignAndCheck(x, y);
        computerTurn();
    }

    /**
     * Обновляет отображение всего игрового поля.
     * Для каждой ячейки вызывает метод updateCellView.
     */
    public void updateView(){
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                updateCellView(i, j, model[i][j]);
            }
        }
    }

    /**
     * Обновляет отображение конкретной ячейки в зависимости от её значения.
     * @param x координата X (строка)
     * @param y координата Y (столбец)
     * @param value значение ячейки: 1 - крестик, 2 - нолик, 0 - пустая
     */
    public void updateCellView(int x, int y, int value) {
        switch (value) {
            case 1:
                setCellValueEx(x, y, Color.WHITE, "X", Color.RED);
                break;
            case 2:
                setCellValueEx(x, y, Color.WHITE, "O", Color.BLUE);
                break;
            default:
                setCellValueEx(x, y, Color.WHITE, " ", Color.NONE);
        }
    }

    /**
     * Начинает новую игру: очищает поле, устанавливает первого игрока.
     */
    public void startGame() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                model[i][j] = 0;
            }
        }
        currentPlayer = 1;
        isGameStopped = false;
    }

    /**
     * Инициализирует игру: устанавливает размер экрана и запускает новую игру.
     * Также содержит закомментированные примеры использования API движка.
     */
    @Override
    public void initialize() {
        setScreenSize(model.length, model[0].length);
        startGame();
        updateView();
        // getScreenWidth();
        // getScreenHeight();

        // showGrid(true);
        // showGrid(false);

        // setCellValueEx(1, 1, Color.BLUE, "X");
        // setCellValueEx(1, 1, Color.BLUE, "X", Color.ORANGE);
        // setCellValueEx(1, 1, Color.BLUE, "X", Color.ORANGE, 50);

        // setCellColor(0, 0, Color.RED);
        // getCellColor(0, 0);

        // setCellValue(0, 0, "X");
        // getCellValue(0, 0);

        // setCellTextSize(1, 1, 50);
        // getCellTextSize(1, 1);

        // setCellNumber(1, 1, 1);
        // getCellNumber(1, 1);

        // setCellTextColor(1, 1, Color.WHITE);
        // getCellTextColor(1, 1);

        // Color[] colors = Color.values();
        // int redIndex = Color.RED.ordinal();
        // Color color = Color.values()[10];

        // showMessageDialog(Color.ORANGE, "Hello!", Color.RED, 50);

        // getRandomNumber(20);
        // getRandomNumber(10, 20);

        // currentTimeMillis(); // System
        // setOut(); // System
        // setErr(); // System
        // arrayscopy(); // System
    }
}