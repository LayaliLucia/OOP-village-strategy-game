package gui;

import army.Archer;
import army.ArmyUnit;
import army.Catapult;
import army.Enemy;
import army.Knight;
import building.ArcherTower;
import building.Building;
import building.Cannon;
import building.Farm;
import building.GoldMine;
import building.IronMine;
import building.LumberMill;
import building.ProductionBuilding;
import building.StorageBuilding;
import building.VillageHall;
import inhabitant.Collector;
import inhabitant.Farmer;
import inhabitant.Inhabitant;
import inhabitant.Miner;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;
import javax.swing.*;
import network.GameClient;
import player.Player;
import player.PlayerProfile;
import player.PurchaseItem;
import storage.GameFile;
import village.ProductionThread;
import village.Village;

public class VillageForm extends JFrame {

    private String[] enemyNames = {"Goblin Raider", "Orc Warlord", "Bandit Chief", "Dark Knight", "Cave Troll"};
    private int enemyCounter = 0;
    private int dayNumber = 1;

    private Player player;
    private Village village;
    private GameFile gameFile;
    private GameClient gameClient;
    private Enemy waitingEnemy;

    private JPanel scorePanel;
    private JLabel scoreLbl;

    private JPanel mapPanel;
    private JLabel hallLbl;
    private JLabel farmLbl;
    private JLabel houseLbl;
    private JLabel treeLbl;
    private JLabel knightLbl;
    private JLabel goblinLbl;

    private JTextArea output;

    private JButton statusButton;
    private JButton buildingsButton;
    private JButton buildButton;
    private JButton upgradeBuildingButton;
    private JButton repairButton;
    private JButton upgradeVillageButton;
    private JButton hireButton;
    private JButton recruitButton;
    private JButton armyButton;
    private JButton inventoryButton;
    private JButton nextDayButton;
    private JButton fightButton;
    private JButton saveButton;
    private JButton tradeButton;

    public VillageForm(Player player, Village village, GameFile gameFile) {
        this.player = player;
        this.village = village;
        this.gameFile = gameFile;
        

        setTitle("Village Strategy Game - " + village.getName());
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        scorePanel = new JPanel();
        scorePanel.setBackground(Color.BLUE);
        scoreLbl = new JLabel();
        scoreLbl.setForeground(Color.WHITE);
        scoreLbl.setFont(new Font("Monospaced", Font.BOLD, 16));
        scorePanel.add(scoreLbl);
        add(scorePanel, BorderLayout.NORTH);

        mapPanel = new JPanel();
        mapPanel.setLayout(null);
        mapPanel.setBackground(new Color(106, 190, 48));

        hallLbl = new JLabel(loadImage("castle.png"));
        farmLbl = new JLabel(loadImage("farm.png"));
        houseLbl = new JLabel(loadImage("house.png"));
        treeLbl = new JLabel(loadImage("tree.png"));
        knightLbl = new JLabel(loadImage("knight.png"));
        goblinLbl = new JLabel(loadImage("goblin.png"));

        hallLbl.setBounds(30, 30, 100, 100);
        farmLbl.setBounds(180, 30, 100, 100);
        houseLbl.setBounds(330, 30, 100, 100);
        treeLbl.setBounds(30, 380, 100, 100);
        knightLbl.setBounds(180, 250, 100, 100);
        goblinLbl.setBounds(380, 380, 100, 100);
        goblinLbl.setVisible(false);

        mapPanel.add(hallLbl);
        mapPanel.add(farmLbl);
        mapPanel.add(houseLbl);
        mapPanel.add(treeLbl);
        mapPanel.add(knightLbl);
        mapPanel.add(goblinLbl);
        mapPanel.addMouseMotionListener(new MyMouseMoveHandler());

        output = new JTextArea();
        output.setEditable(false);
        output.setFont(new Font("Monospaced", Font.PLAIN, 13));
        gameClient = new GameClient(player.getUsername(), output, village);
        gameClient.connect();

        JPanel center = new JPanel(new GridLayout(1, 2, 5, 5));
        center.add(mapPanel);
        center.add(new JScrollPane(output));
        add(center, BorderLayout.CENTER);

        statusButton = new JButton("Village status");
        buildingsButton = new JButton("List the buildings");
        buildButton = new JButton("Build something");
        upgradeBuildingButton = new JButton("Upgrade a building");
        repairButton = new JButton("Repair a building");
        upgradeVillageButton = new JButton("Upgrade the village");
        hireButton = new JButton("Hire an inhabitant");
        recruitButton = new JButton("Recruit a soldier");
        armyButton = new JButton("Army and people");
        inventoryButton = new JButton("Inventory");
        nextDayButton = new JButton("NEXT DAY");
        fightButton = new JButton("Fight an enemy");
        saveButton = new JButton("Save the game");
        tradeButton = new JButton("Trade");

        JPanel buttons = new JPanel(new GridLayout(3, 5, 5, 5));
        buttons.add(statusButton);
        buttons.add(buildingsButton);
        buttons.add(buildButton);
        buttons.add(upgradeBuildingButton);
        buttons.add(repairButton);
        buttons.add(upgradeVillageButton);
        buttons.add(hireButton);
        buttons.add(recruitButton);
        buttons.add(armyButton);
        buttons.add(inventoryButton);
        buttons.add(nextDayButton);
        buttons.add(fightButton);
        buttons.add(saveButton);
        buttons.add(tradeButton);
        add(buttons, BorderLayout.SOUTH);

        ButtonHandler handler = new ButtonHandler();
        statusButton.addActionListener(handler);
        buildingsButton.addActionListener(handler);
        buildButton.addActionListener(handler);
        upgradeBuildingButton.addActionListener(handler);
        repairButton.addActionListener(handler);
        upgradeVillageButton.addActionListener(handler);
        hireButton.addActionListener(handler);
        recruitButton.addActionListener(handler);
        armyButton.addActionListener(handler);
        inventoryButton.addActionListener(handler);
        nextDayButton.addActionListener(handler);
        fightButton.addActionListener(handler);
        saveButton.addActionListener(handler);
        tradeButton.addActionListener(handler);

        updateScore();
        output.append("Welcome to " + village.getName() + "!\n");
        output.append("Tip: move the mouse over the map to walk your Knight.\n");

        ProductionThread worker = new ProductionThread(village);
        worker.start();
    }

    private ImageIcon loadImage(String fileName) {
        try {
            BufferedImage myImage;
            if (getClass().getResource(fileName) != null) {
                myImage = ImageIO.read(getClass().getResource(fileName));
            } else {
                myImage = ImageIO.read(new File("src/gui/" + fileName));
            }
            Image resizedImage = myImage.getScaledInstance(100, 100, Image.SCALE_DEFAULT);
            return new ImageIcon(resizedImage);
        } catch (Exception e) {
            System.out.println("Could not load " + fileName + ": " + e.getMessage());
            return null;
        }
    }

    private void updateScore() {
        scoreLbl.setText(village.getName() + "   |   Day " + dayNumber
                + "   |   Level " + village.getLevel()
                + "   |   Gold " + village.getTotalStored("Gold")
                + "   Wood " + village.getTotalStored("Wood")
                + "   Iron " + village.getTotalStored("Iron")
                + "   Food " + village.getFood());
    }

    private int askNumber(String question, int min, int max) {
        String text = JOptionPane.showInputDialog(this, question);
        if (text == null) {
            return -1;
        }
        try {
            int number = Integer.parseInt(text.trim());
            if (number >= min && number <= max) {
                return number;
            }
        } catch (NumberFormatException e) {
        }
        JOptionPane.showMessageDialog(this, "Please enter a number from " + min + " to " + max + ".");
        return -1;
    }

    private void saveGame() {
        boolean saved = gameFile.update(player);
        if (!saved) {
            output.append("WARNING: the game could not be saved.\n");
        }
    }

    private void recordPurchase(String itemName, double price) {
        PlayerProfile profile = player.getProfile();
        PurchaseItem item = new PurchaseItem(profile.getPurchaseCount() + 1, itemName, price);
        if (item.validatePurchase()) {
            item.completePurchase("Day " + dayNumber);
            profile.addPurchase(item);
            gameFile.update(player);
            output.append(item.getReceipt() + "\n");
        } else {
            item.cancelPurchase();
        }
    }

    private void showStatus() {
        output.append("\n--- " + village.getName() + " ---\n");
        output.append("Level      : " + village.getLevel() + " (the Village Hall allows up to level "
                + village.getVillageHall().getVillageLevelLimit() + ")\n");
        output.append("Population : " + village.calculatePopulation() + " of " + village.getPopulationLimit()
                + " (" + village.getInhabitantCount() + " inhabitants, " + village.getUnitCount() + " soldiers)\n");
        output.append("Food       : " + village.getFood() + " (everybody eats 1 per day)\n");
        output.append("Gold " + village.getTotalStored("Gold") + ", Wood " + village.getTotalStored("Wood")
                + ", Iron " + village.getTotalStored("Iron") + "  (storage " + village.getTotalUsage()
                + "/" + village.getTotalCapacity() + ")\n");
        output.append("Defense power: " + village.calculateTotalDefense() + "\n");
    }

    private void showBuildings() {
        output.append("\n--- Buildings ---\n");
        for (int i = 0; i < village.getBuildingCount(); i++) {
            Building b = village.getBuilding(i);
            String line = (i + 1) + ". " + b.getName() + ", level " + b.getLevel()
                    + ", health " + b.getHealth() + "/" + b.getMaxHealth();
            if (b.isDestroyed()) {
                line += " [DESTROYED]";
            }
            if (b instanceof ProductionBuilding) {
                line += ", workers " + ((ProductionBuilding) b).getWorkerCount() + "/"
                        + ((ProductionBuilding) b).getWorkersRequired();
            } else if (b instanceof Farm) {
                line += ", farmers " + ((Farm) b).getFarmerCount() + ", food per day " + ((Farm) b).calculateFoodOutput();
            } else if (b instanceof ArcherTower) {
                line += ", archers " + ((ArcherTower) b).getArcherCount();
            } else if (b instanceof StorageBuilding) {
                line += ", " + ((StorageBuilding) b).getCurrentUsage() + "/" + ((StorageBuilding) b).getStorageCapacity();
            } else if (b instanceof VillageHall) {
                line += ", tax per day " + (int) ((VillageHall) b).calculateTax();
            }
            output.append(line + "\n");
        }
    }

    private Building chooseBuilding(String question) {
        showBuildings();
        int choice = askNumber(question + " (1 - " + village.getBuildingCount() + ")", 1, village.getBuildingCount());
        if (choice == -1) {
            return null;
        }
        return village.getBuilding(choice - 1);
    }

    private void buildSomething() {
        String menu = "Build (the cost in gold, plus half of it in wood)\n"
                + "1. Farm (80)        2. Lumber Mill (100)   3. Gold Mine (150)\n"
                + "4. Iron Mine (150, needs Village Hall level 2)\n"
                + "5. Archer Tower (120)   6. Cannon (200, needs Village Hall level 2)   7. Storage (100)";
        int choice = askNumber(menu, 1, 7);
        if (choice == -1) {
            return;
        }
        int id = village.generateId();
        Building building;
        if (choice == 1) {
            building = new Farm(id, "Farm");
        } else if (choice == 2) {
            building = new LumberMill(id, "Lumber Mill");
        } else if (choice == 3) {
            building = new GoldMine(id, "Gold Mine");
        } else if (choice == 4) {
            building = new IronMine(id, "Iron Mine");
        } else if (choice == 5) {
            building = new ArcherTower(id, "Archer Tower");
        } else if (choice == 6) {
            building = new Cannon(id, "Cannon");
        } else {
            building = new StorageBuilding(id, "Storage");
        }
        double price = building.calculateCost();
        try {
            if (village.purchaseBuilding(building)) {
                output.append(building.getName() + " was built!\n");
                recordPurchase("Build " + building.getName(), price);
            } else {
                output.append("You cannot build it: not enough Gold or Wood, or the Village Hall level is too low.\n");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void upgradeBuilding() {
        Building building = chooseBuilding("Upgrade which building?");
        if (building == null) {
            return;
        }
        int price = building.calculateUpgradeCost();
        output.append("The upgrade costs " + price + " Gold and " + (price / 4) + " Iron.\n");
        if (village.upgradeBuilding(building)) {
            output.append(building.getName() + " is now level " + building.getLevel() + ".\n");
            recordPurchase("Upgrade " + building.getName() + " to level " + building.getLevel(), price);
        } else {
            output.append("You cannot upgrade it: not enough Gold or Iron, or it is at the maximum level.\n");
        }
    }

    private void repairBuilding() {
        Building building = chooseBuilding("Repair which building?");
        if (building == null) {
            return;
        }
        output.append("The repair costs " + village.calculateRepairCost(building) + " Wood.\n");
        if (village.repairBuilding(building)) {
            output.append(building.getName() + " is repaired.\n");
        } else {
            output.append("Nothing to repair, or not enough Wood.\n");
        }
    }

    private void upgradeVillage() {
        int price = village.calculateVillageUpgradeCost();
        String question = "Level " + (village.getLevel() + 1) + " costs " + price
                + " Gold and gives room for 10 more people.\n"
                + "If it fails, upgrade the Village Hall first.\nUpgrade the village?";
        String answer = JOptionPane.showInputDialog(question + "\nType yes to upgrade:");
        if (answer == null || !answer.equals("yes")) {
            return;
        }
        if (village.upgradeVillage()) {
            output.append(village.getName() + " is now level " + village.getLevel() + "!\n");
            recordPurchase("Upgrade village to level " + village.getLevel(), price);
        } else {
            output.append("You cannot upgrade: not enough Gold, or the Village Hall level is too low.\n");
        }
    }

    private void hireInhabitant() {
        String menu = "Hire (" + Village.INHABITANT_COST + " Gold)\n"
                + "1. Farmer (works on farms)   2. Collector   3. Miner\n"
                + "Collectors and miners work in the lumber mill and the mines.";
        int choice = askNumber(menu, 1, 3);
        if (choice == -1) {
            return;
        }
        int id = village.generateId();
        Inhabitant person;
        if (choice == 1) {
            person = new Farmer(id, "Farmer " + id);
        } else if (choice == 2) {
            person = new Collector(id, "Collector " + id);
        } else {
            person = new Miner(id, "Miner " + id);
        }
        try {
            if (village.hireInhabitant(person)) {
                output.append(person.getName() + " joined the village and got a job.\n");
                recordPurchase("Hire " + person.getName(), Village.INHABITANT_COST);
            } else {
                output.append("You cannot hire: not enough Gold or the village is full.\n");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void recruitSoldier() {
        int id = village.generateId();
        ArmyUnit[] options = {new Knight(id, "Knight " + id), new Archer(id, "Archer " + id), new Catapult(id, "Catapult " + id)};
        String menu = "Recruit a soldier\n";
        for (int i = 0; i < options.length; i++) {
            menu += (i + 1) + ". " + options[i].getType() + ": " + village.calculateUnitCost(options[i])
                    + " Gold (health " + options[i].getMaxHealth() + ", attack " + options[i].calculateDamage() + ")\n";
        }
        int choice = askNumber(menu, 1, options.length);
        if (choice == -1) {
            return;
        }
        ArmyUnit unit = options[choice - 1];
        int price = village.calculateUnitCost(unit);
        try {
            if (village.recruitUnit(unit)) {
                output.append(unit.getName() + " joined the army. (Archers guard the Archer Towers.)\n");
                recordPurchase("Recruit " + unit.getName(), price);
            } else {
                output.append("You cannot recruit: not enough Gold or the village is full.\n");
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e.getMessage());
        }
    }

    private void showArmyAndPeople() {
        output.append("\n--- Inhabitants ---\n");
        for (int i = 0; i < village.getInhabitantCount(); i++) {
            Inhabitant p = village.getInhabitant(i);
            String job;
            if (p.isAvailable()) {
                job = ", no job";
            } else {
                job = ", working";
            }
            output.append(p.getName() + " (" + p.getRole() + "), health " + p.getHealth() + "/" + p.getMaxHealth()
                    + job + "\n");
        }
        output.append("--- Army ---\n");
        if (village.getUnitCount() == 0) {
            output.append("You have no soldiers.\n");
            return;
        }
        for (int i = 0; i < village.getUnitCount(); i++) {
            ArmyUnit u = village.getUnit(i);
            output.append((i + 1) + ". " + u.getName() + ", level " + u.getLevel() + ", health " + u.getHealth()
                    + "/" + u.getMaxHealth() + ", attack " + u.calculateDamage() + ", defense " + u.getDefense() + "\n");
        }
        int choice = askNumber("Upgrade which soldier? (1 - " + village.getUnitCount() + ", Cancel = back)",
                1, village.getUnitCount());
        if (choice == -1) {
            return;
        }
        ArmyUnit unit = village.getUnit(choice - 1);
        int price = village.calculateUnitUpgradeCost(unit);
        output.append("The upgrade costs " + price + " Gold and " + (price / 3) + " Iron.\n");
        if (village.upgradeUnit(unit)) {
            output.append(unit.getName() + " is now level " + unit.getLevel() + ".\n");
            recordPurchase("Upgrade " + unit.getName() + " to level " + unit.getLevel(), price);
        } else {
            output.append("You cannot upgrade: not enough Gold or Iron, or maximum level.\n");
        }
    }

    private void showInventory() {
        output.append("\n--- Inventory ---\n");
        output.append("Gold: " + village.getTotalStored("Gold") + "\n");
        output.append("Wood: " + village.getTotalStored("Wood") + "\n");
        output.append("Iron: " + village.getTotalStored("Iron") + "\n");
        output.append("Food: " + village.getFood() + "\n");
        output.append("Storage used: " + village.getTotalUsage() + "/" + village.getTotalCapacity() + "\n");
    }

    private void nextDay() {
        output.append("\n*** End of day " + dayNumber + " ***\n");
        output.append(village.processDay());
        dayNumber++;
        player.getProfile().addExperience(5);
        if (dayNumber % 3 == 0) {
            output.append("\n!!! Enemy raiders are attacking !!!\n");
            enemyCounter++;
            String name = enemyNames[enemyCounter % enemyNames.length];
            Enemy enemy = new Enemy(1000 + enemyCounter, name, village.getLevel());
            fight(enemy);
        }
        saveGame();
    }

    private void callEnemy() {
        if (waitingEnemy != null) {
            output.append(waitingEnemy.getName() + " is still waiting. Move your Knight onto it!\n");
            return;
        }
        enemyCounter++;
        int difficulty = village.getLevel();
        String name = enemyNames[enemyCounter % enemyNames.length];
        waitingEnemy = new Enemy(1000 + enemyCounter, name, difficulty);
        output.append("\n" + name + " (difficulty " + difficulty + ", health " + waitingEnemy.getHealth()
                + ", attack " + waitingEnemy.getAttackDamage() + ") is waiting outside.\n");
        output.append("Move your Knight onto it with the mouse to fight!\n");
        goblinLbl.setVisible(true);
    }

    private void fight(Enemy enemy) {
        PlayerProfile profile = player.getProfile();
        int levelBefore = profile.getLevel();
        int difficulty = enemy.getDifficultyLevel();

        village.receiveAttack(enemy);
        output.append(village.getLastBattleReport());

        if (village.wasLastBattleWon()) {
            profile.recordVictory();
            profile.addExperience(15 * difficulty);
        } else {
            profile.recordDefeat();
            profile.addExperience(5);
        }
        for (int i = 0; i < village.getBuildingCount(); i++) {
            if (village.getBuilding(i).isDestroyed()) {
                output.append("  The " + village.getBuilding(i).getName() + " was destroyed! Repair it with wood.\n");
            }
        }
        if (profile.getLevel() > levelBefore) {
            output.append("*** You reached player level " + profile.getLevel() + "! ***\n");
        }
        updateScore();
    }

    private class ButtonHandler implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            if (e.getSource() == statusButton) {
                showStatus();
            } else if (e.getSource() == buildingsButton) {
                showBuildings();
            } else if (e.getSource() == buildButton) {
                buildSomething();
            } else if (e.getSource() == upgradeBuildingButton) {
                upgradeBuilding();
            } else if (e.getSource() == repairButton) {
                repairBuilding();
            } else if (e.getSource() == upgradeVillageButton) {
                upgradeVillage();
            } else if (e.getSource() == hireButton) {
                hireInhabitant();
            } else if (e.getSource() == recruitButton) {
                recruitSoldier();
            } else if (e.getSource() == armyButton) {
                showArmyAndPeople();
            } else if (e.getSource() == inventoryButton) {
                showInventory();
            } else if (e.getSource() == nextDayButton) {
                nextDay();
            } else if (e.getSource() == fightButton) {
                callEnemy();
            } else if (e.getSource() == saveButton) {
                saveGame();
                output.append("Game saved.\n");
            }
            else if (e.getSource() == tradeButton) {
    TradeForm tradeForm = new TradeForm(player, village, gameClient);
    tradeForm.setVisible(true);
}
            updateScore();
        }
    }

    private class MyMouseMoveHandler implements MouseMotionListener {

        @Override
        public void mouseDragged(MouseEvent e) {
        }

        @Override
        public void mouseMoved(MouseEvent e) {
            knightLbl.setBounds(e.getX() - 50, e.getY() - 50, 100, 100);

            if (goblinLbl.isVisible() && knightLbl.getBounds().intersects(goblinLbl.getBounds())) {
                goblinLbl.setVisible(false);
                fight(waitingEnemy);
                waitingEnemy = null;
                saveGame();
            }
        }
    }
}
