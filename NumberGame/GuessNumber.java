import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.Random;

class GuessNumber extends JFrame {
    private final JLabel status = new JLabel("Угадай число от 1 до 100!", SwingConstants.CENTER);
    private final JTextField inputField = new JTextField();
    private final JButton guessButton = new JButton("Угадать!");
    private final JButton newGameButton = new JButton("Новая игра");
    private final JLabel attemptsLabel = new JLabel("Попытки: 0", SwingConstants.CENTER);
    
    private int secretNumber;
    private int attempts;
    private final int maxAttempts = 10;
    private final Random random = new Random();

    public GuessNumber() {
        setTitle("Угадай число");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(400, 300));

        status.setFont(new Font("Arial", Font.BOLD, 18));
        attemptsLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));
        guessButton.setFont(new Font("Arial", Font.BOLD, 14));
        newGameButton.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(status, BorderLayout.CENTER);
        topPanel.add(attemptsLabel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        
        inputField.setHorizontalAlignment(JTextField.CENTER);
        centerPanel.add(inputField, BorderLayout.CENTER);
        
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.add(guessButton);
        buttonPanel.add(newGameButton);
        centerPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(centerPanel, BorderLayout.CENTER);

        guessButton.addActionListener(this::onGuess);
        newGameButton.addActionListener(e -> startNewGame());
        inputField.addActionListener(this::onGuess);

        startNewGame();
        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void onGuess(ActionEvent e) {
        if (attempts >= maxAttempts) {
            JOptionPane.showMessageDialog(this, 
                "Игра окончена! Загаданное число: " + secretNumber, 
                "Конец игры", 
                JOptionPane.INFORMATION_MESSAGE);
            startNewGame();
            return;
        }

        try {
            int guess = Integer.parseInt(inputField.getText());
            attempts++;
            attemptsLabel.setText("Попытки: " + attempts + "/" + maxAttempts);

            if (guess == secretNumber) {
                status.setText("Поздравляем! Вы угадали!");
                status.setForeground(Color.GREEN);
                guessButton.setEnabled(false);
                inputField.setEnabled(false);
            } else if (guess < secretNumber) {
                status.setText("Загаданное число БОЛЬШЕ");
                status.setForeground(Color.BLUE);
            } else {
                status.setText("Загаданное число МЕНЬШЕ");
                status.setForeground(Color.RED);
            }

            if (attempts >= maxAttempts && guess != secretNumber) {
                status.setText("Игра окончена! Число: " + secretNumber);
                status.setForeground(Color.DARK_GRAY);
                guessButton.setEnabled(false);
                inputField.setEnabled(false);
            }

            inputField.setText("");
            inputField.requestFocus();

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, 
                "Пожалуйста, введите целое число!", 
                "Ошибка", 
                JOptionPane.ERROR_MESSAGE);
            inputField.setText("");
            inputField.requestFocus();
        }
    }

    private void startNewGame() {
        secretNumber = random.nextInt(100) + 1;
        attempts = 0;
        status.setText("Угадай число от 1 до 100!");
        status.setForeground(Color.BLACK);
        attemptsLabel.setText("Попытки: 0/" + maxAttempts);
        inputField.setText("");
        inputField.setEnabled(true);
        guessButton.setEnabled(true);
        inputField.requestFocus();
        
        System.out.println("Загаданное число: " + secretNumber); 
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(GuessNumber::new);
    }
}