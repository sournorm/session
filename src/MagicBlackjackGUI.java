package src;

import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URL; 
import java.io.File; 
import javax.imageio.ImageIO;

public class MagicBlackjackGUI extends JFrame {
    private Player player;
    private Dealer dealer;
    private Deck deck;
    private int currentBet = 0;
    private Image backgroundImage;
    private JPanel dealerPanel = new JPanel();
    private JPanel playerPanel = new JPanel();
    private JPanel infoPanel; 
    private JPanel controlPanel = new JPanel();
    private JPanel dealerCardsPanel = new JPanel();
    private JPanel playerCardsPanel = new JPanel();
    private JLabel dealerLabel = new JLabel("Карти Дилера:");
    private JLabel playerLabel = new JLabel("Ваші Карти:");
    private JLabel dealerValueLabel = new JLabel("(Разом: 0)");
    private JLabel playerValueLabel = new JLabel("(Разом: 0)");
    private JLabel balanceLabel = new JLabel("Баланс: 1000 грн");
    private JLabel messageLabel = new JLabel("Зробіть вашу ставку!");
    private JButton hitButton;
    private JButton standButton;
    private JButton betButton;
    private JButton playAgainButton;
    private JButton allInButton;
    private JButton quitButton; 
    private JTextField betField = new JTextField("50", 5);

    // === КОНСТРУКТОР ===
    public MagicBlackjackGUI() {
        player = new Player(1000);
        chooseDealer();

        setTitle("Magic Blackjack (Дилер: " + dealer.getName() + ")");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initComponents(); 
        initActionListeners();
        setGameState(GameState.BETTING);
        
        setLocationRelativeTo(null);
        setVisible(true);
    }
    class BackgroundPanel extends JPanel {
        private Image image;
        public BackgroundPanel(Image image) {
            this.image = image;
            setLayout(new GridBagLayout());
        }
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (image != null) {
                g.drawImage(image, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    private JButton createStyledButton(String text) {
        JButton button = new JButton(text);
        
        Color backgroundColor = new Color(0, 0, 0);         // Чорний
        Color foregroundColor = new Color(255, 255, 255);   // Білий
        Color borderColor = new Color(255, 255, 255);       // Білий бордюр
        Color hoverColor = new Color(50, 50, 50);           // Темно-сірий

        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setBackground(backgroundColor);
        button.setForeground(foregroundColor);
        button.setBorder(BorderFactory.createLineBorder(borderColor, 1)); // Біла рамка
        button.setFocusPainted(false);
        button.setOpaque(true); 
        button.setContentAreaFilled(true); 

        button.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent evt) {
                button.setBackground(hoverColor);
            }
            public void mouseExited(MouseEvent evt) {
                button.setBackground(backgroundColor);
            }
        });
        return button;
    }


    private void initComponents() {
        try {
            String projectPath = System.getProperty("user.dir"); 
            String separator = File.separator;
            String filePath = projectPath + separator + "src" + separator + "background.jpg";
            
            System.out.println("----------------------------------------------------");
            System.out.println("РОБОЧА ПАПКА (user.dir): " + projectPath);
            System.out.println("ШУКАЄМО ФОН ТУТ: " + filePath);
            
            File f = new File(filePath);
            if (!f.exists()) {
                System.out.println("ПОМИЛКА: ФАЙЛ НЕ ІСНУЄ ЗА ЦІЄЮ АДРЕСОЮ.");
                throw new Exception("Файл 'background.jpg' не знайдено за шляхом: " + filePath);
            }
            
            System.out.println("... ФАЙЛ ЗНАЙДЕНО! Читаємо через ImageIO...");
            backgroundImage = ImageIO.read(f);
            
            if (backgroundImage == null) {
                throw new Exception("Файл знайдено, але ImageIO не зміг його прочитати (пошкоджений або не .jpg?).");
            }
            System.out.println("... ФОН УСПІШНО ЗАВАНТАЖЕНО.");
            System.out.println("----------------------------------------------------");

        } catch (Exception e) {
            System.err.println("ПОМИЛКА ПРИ ЗАВАНТАЖЕННІ ФОНУ: " + e.getMessage());
            System.err.println("Використовується аварійний зелений фон.");
            System.err.println("----------------------------------------------------");
            backgroundImage = null;
        }
        
        Color darkGreen = new Color(0, 80, 0); 
        Color midGreen = new Color(0, 100, 0);

        // Панелі Дилера та Гравця 
        dealerPanel.setLayout(new BorderLayout());
        dealerPanel.setBackground(darkGreen);
        dealerLabel.setForeground(Color.WHITE);
        dealerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        dealerValueLabel.setForeground(Color.WHITE);
        dealerValueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        dealerCardsPanel.setBackground(darkGreen);
        dealerCardsPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        dealerPanel.add(dealerLabel, BorderLayout.NORTH);
        dealerPanel.add(dealerCardsPanel, BorderLayout.CENTER);
        dealerPanel.add(dealerValueLabel, BorderLayout.SOUTH);
        add(dealerPanel, BorderLayout.NORTH);

        playerPanel.setLayout(new BorderLayout());
        playerPanel.setBackground(midGreen);
        playerLabel.setForeground(Color.WHITE);
        playerLabel.setHorizontalAlignment(SwingConstants.CENTER);
        playerValueLabel.setForeground(Color.WHITE);
        playerValueLabel.setHorizontalAlignment(SwingConstants.CENTER);
        playerCardsPanel.setBackground(midGreen);
        playerCardsPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));
        playerPanel.add(playerLabel, BorderLayout.NORTH);
        playerPanel.add(playerCardsPanel, BorderLayout.CENTER);
        playerPanel.add(playerValueLabel, BorderLayout.SOUTH);
        add(playerPanel, BorderLayout.SOUTH);

        // --- Інфо-панель  ---
        infoPanel = new BackgroundPanel(backgroundImage); 
        if (backgroundImage == null) {
            infoPanel.setBackground(new Color(0, 120, 0)); 
        }
        
        
        balanceLabel.setForeground(Color.WHITE); // Чисто білий
        balanceLabel.setFont(new Font("Georgia", Font.BOLD, 26)); // "Магічний" шрифт
        balanceLabel.setBorder(null);
        
        messageLabel.setForeground(Color.WHITE); // Чисто білий
        messageLabel.setFont(new Font("Georgia", Font.BOLD, 30)); // "Магічний" шрифт
        messageLabel.setBorder(null);
        
        // Розміщення текст
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.gridy = 0; 
        gbc.anchor = GridBagConstraints.PAGE_START; 
        gbc.insets = new Insets(20, 0, 0, 0);  
        infoPanel.add(balanceLabel, gbc);

        gbc.gridy = 1; 
        gbc.insets = new Insets(10, 0, 0, 0);  
        infoPanel.add(messageLabel, gbc);
        
        gbc.gridy = 2; 
        gbc.weighty = 1.0; 
        infoPanel.add(Box.createVerticalStrut(1), gbc);
        
        add(infoPanel, BorderLayout.CENTER);

        // --- Панель Керування (Права) ---
        controlPanel.setLayout(new GridLayout(8, 1, 5, 10)); 
        controlPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Робимо саму панель чорною
        controlPanel.setBackground(Color.BLACK); 
        controlPanel.setOpaque(true); 

        // Створюємо стилізовані кнопки
        hitButton = createStyledButton("Взяти карту");
        standButton = createStyledButton("Досить");
        betButton = createStyledButton("СТАВКА"); 
        playAgainButton = createStyledButton("Грати Ще");
        allInButton = createStyledButton("All In");
        quitButton = createStyledButton("Вихід"); 

        // Напис "Ставка:"
        JLabel betLabel = new JLabel("Ставка:");
        betLabel.setForeground(Color.WHITE); 
        betLabel.setHorizontalAlignment(SwingConstants.CENTER);
        controlPanel.add(betLabel);
        
        // Поле для ставки (чорно-біле)
        betField.setBackground(new Color(0, 0, 0));
        betField.setForeground(Color.WHITE);
        betField.setCaretColor(Color.WHITE); 
        betField.setBorder(BorderFactory.createLineBorder(Color.WHITE, 1));
        betField.setHorizontalAlignment(JTextField.CENTER);
        
        controlPanel.add(betField);
        controlPanel.add(betButton);
        controlPanel.add(allInButton); 
        controlPanel.add(hitButton);
        controlPanel.add(standButton);
        controlPanel.add(playAgainButton);
        controlPanel.add(quitButton); 
        add(controlPanel, BorderLayout.EAST);
        
        updateGUI(true); 
    }

    private void initActionListeners() {
        betButton.addActionListener(e -> onBet());
        allInButton.addActionListener(e -> onAllIn()); 
        hitButton.addActionListener(e -> onHit());
        standButton.addActionListener(e -> onStand());
        playAgainButton.addActionListener(e -> onPlayAgain());
        quitButton.addActionListener(e -> onQuit()); 
    }

    private void chooseDealer() {
        String[] options = {"1. Містичний Маг", "2. Сварливий Гоблін", "3. Пані Удача"};
        String choice = (String) JOptionPane.showInputDialog(
                this, "Оберіть вашого дилера:",
                "Ласкаво просимо до 'Magic Blackjack'!",
                JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

        if (choice == null) {
            dealer = new MageDealer();
            return;
        }
        if (choice.startsWith("1")) dealer = new MageDealer();
        else if (choice.startsWith("2")) dealer = new GoblinDealer();
        else if (choice.startsWith("3")) dealer = new LuckDealer();
        else dealer = new MageDealer();
    }

    // === ЛОГІКА КНОПОК ===

    private void onQuit() {
        int choice = JOptionPane.showConfirmDialog(
            this, "Ви впевнені, що хочете вийти з гри?", 
            "Вихід з гри", JOptionPane.YES_NO_OPTION, 
            JOptionPane.WARNING_MESSAGE
        );
        if (choice == JOptionPane.YES_OPTION) {
            System.exit(0); 
        }
    }

    private void onAllIn() {
        int bet = player.getBalance();
        if (bet < 50) {
            messageLabel.setText("У вас менше 50 грн, All In неможливий.");
            return;
        }
        betField.setText(String.valueOf(bet));
        onBet(); 
    }

    private void onBet() {
        try {
            int bet = Integer.parseInt(betField.getText());
            if (bet < 50) {
                messageLabel.setText("Мін. ставка 50 грн.");
                return;
            }
            if (bet > player.getBalance()) {
                messageLabel.setText("Недостаньо грошей!");
                return;
            }
            
            this.currentBet = bet;
            player.makeBet(bet);
            balanceLabel.setText("Баланс: " + player.getBalance() + " грн");
            startGame();
            
        } catch (NumberFormatException ex) {
            messageLabel.setText("Введіть число!");
        }
    }

    private void onHit() {
        player.addCard(deck.dealCard());
        updateGUI(true); 

        if (player.getHandValue() > 21) {
            messageLabel.setText("Перебір! (" + player.getHandValue() + ")");
            endRound(false);
        } else if (player.getHandValue() == 21) {
            messageLabel.setText("Блекджек!");
            onStand();
        }
    }

    private void onStand() {
        setGameState(GameState.DEALER_TURN);
        dealer.playTurn(deck);
        updateGUI(false); 
        determineWinner();
    }

    private void onPlayAgain() {
        if (player.getBalance() < 50) {
            messageLabel.setText("У вас недостаньо грошей. Гра закінчена.");
            setGameState(GameState.GAME_OVER);
        } else {
            setGameState(GameState.BETTING);
            messageLabel.setText("Зробіть вашу ставку!");
            
            dealerCardsPanel.removeAll();
            playerCardsPanel.removeAll();
            dealerCardsPanel.add(createStyledCardLabel("[ КАРТИ СХОВАНО ]"));
            dealerValueLabel.setText("");
            playerValueLabel.setText("");
            
            dealerCardsPanel.revalidate();
            dealerCardsPanel.repaint();
            playerCardsPanel.revalidate();
            playerCardsPanel.repaint();
        }
    }

    // === ЛОГІКА ГРИ ===
    private void startGame() {
        deck = new Deck();
        deck.shuffle();
        player.clearHand();
        dealer.clearHand();
        player.addCard(deck.dealCard());
        dealer.addCard(deck.dealCard());
        player.addCard(deck.dealCard());
        dealer.addCard(deck.dealCard());
        messageLabel.setText("Ваш хід.");
        setGameState(GameState.PLAYER_TURN);
        updateGUI(true);
        if (player.getHandValue() == 21) {
            messageLabel.setText("Блекджек!");
            onStand();
        }
    }

    private void determineWinner() {
        int playerValue = player.getHandValue();
        int dealerValue = dealer.getHandValue();

        if (playerValue > 21) {
            messageLabel.setText("У вас перебір. Ви програли " + currentBet + " грн.");
            endRound(false);
            return;
        }
        if (dealerValue > 21) {
            messageLabel.setText("У дилера перебір! Ви виграли!");
            player.winBet(currentBet * 2);
            endRound(true);
            return;
        }
        int winnings = dealer.calculateResult(playerValue, dealerValue, currentBet);
        if (winnings == 0) {
            messageLabel.setText(dealer.getName() + " виграв. Ви програли " + currentBet + " грн.");
        } else if (winnings == currentBet) {
            messageLabel.setText("Нічия! " + dealer.getName() + " повертає ставку.");
            player.winBet(winnings);
        } else {
            messageLabel.setText("Ви перемогли! Ви виграли " + currentBet + " грн.");
            player.winBet(winnings);
        }
        endRound(winnings > 0);
    }
    
    private void endRound(boolean playerWon) {
        balanceLabel.setText("Баланс: " + player.getBalance() + " грн");
        setGameState(GameState.ROUND_OVER);
    }

    private JLabel createStyledCardLabel(String cardText) {
        String bgColor = "#333333";
        String color = "white";
        if (cardText.contains("🔥")) bgColor = "#D9534F";
        else if (cardText.contains("💧")) bgColor = "#5BC0DE";
        else if (cardText.contains("🌍")) bgColor = "#5CB85C";
        else if (cardText.contains("💨")) bgColor = "#F0AD4E";
        else if (cardText.contains("?")) bgColor = "#777777";

        String html = "<html><div style='" +
            "border: 2px solid " + (bgColor.equals("#333333") ? "white" : bgColor) + "; " +
            "border-radius: 8px; " +
            "padding: 10px 15px; " +
            "margin: 3px; " +
            "background-color: " + bgColor + "; " +
            "color: " + color + "; " +
            "font-family: Arial, sans-serif; " +
            "font-size: 14px; " +
            "font-weight: bold; " +
            "'>" + cardText.replace("[", "").replace("]", "") +
            "</div></html>";
            
        return new JLabel(html);
    }

    private void updateGUI(boolean hideDealerCard) {
        playerCardsPanel.removeAll();
        for (Card card : player.hand) {
            playerCardsPanel.add(createStyledCardLabel(card.toString()));
        }
        playerValueLabel.setText("(Разом: " + player.getHandValue() + ")");
        
        dealerCardsPanel.removeAll();
        if (hideDealerCard) {
            if (!dealer.hand.isEmpty()) {
                dealerCardsPanel.add(createStyledCardLabel(dealer.hand.get(0).toString()));
            }
            dealerCardsPanel.add(createStyledCardLabel("[ ??? ]"));
            dealerValueLabel.setText("(Разом: ?)");
        } else {
            for (Card card : dealer.hand) {
                dealerCardsPanel.add(createStyledCardLabel(card.toString()));
            }
            dealerValueLabel.setText("(Разом: " + dealer.getHandValue() + ")");
        }
        
        playerCardsPanel.revalidate();
        playerCardsPanel.repaint();
        dealerCardsPanel.revalidate();
        dealerCardsPanel.repaint();
    }
    
    private enum GameState {
        BETTING, PLAYER_TURN, DEALER_TURN, ROUND_OVER, GAME_OVER
    }
    
    private void setGameState(GameState state) {
        hitButton.setEnabled(false);
        standButton.setEnabled(false);
        betButton.setEnabled(false);
        playAgainButton.setEnabled(false);
        allInButton.setEnabled(false);
        betField.setEditable(false);

        switch (state) {
            case BETTING:
                betButton.setEnabled(true);
                allInButton.setEnabled(true);
                betField.setEditable(true);
                break;
            case PLAYER_TURN:
                hitButton.setEnabled(true);
                standButton.setEnabled(true);
                break;
            case DEALER_TURN:
                break; 
            case ROUND_OVER:
                playAgainButton.setEnabled(true);
                break;
            case GAME_OVER:
                break; 
        }
    }

    // === ТОЧКА ВХОДУ ===
    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new MagicBlackjackGUI();
            }
        });
    }
}