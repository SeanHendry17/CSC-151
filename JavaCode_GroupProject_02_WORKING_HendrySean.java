import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.*;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;

public class AtlantafalconsinfoFinal3 {
    public static void main(String[] args) {
        // Welcome message
        JOptionPane.showMessageDialog(null,
                "<html><body style='width: 450px; background-color: #000000; color: #FFFFFF; text-align: center;'>" +
                        "<div style='background-color: #A71930; padding: 20px; margin-bottom: 15px;'>" +
                        "<h1 style='color: #FFFFFF; margin: 5px; font-size: 24px;'>🦅 ATLANTA FALCONS 🦅</h1>" +
                        "<h2 style='color: #FFFFFF; margin: 10px 0; font-size: 18px;'>Information Program</h2>" +
                        "</div>" +
                        "<p style='color: #FFFFFF; font-size: 16px; margin: 20px 0;'>" +
                        "Welcome to the ultimate source for<br>" +
                        "Atlanta Falcons history, stats, and information!</p>" +
                        "<div style='background-color: #1a1a1a; padding: 15px; margin: 15px 0; border: 2px solid #A71930;'>"
                        +
                        "<p style='color: #A5ACAF; margin: 5px; font-size: 13px;'>" +
                        "✓ Team History & Achievements<br>" +
                        "✓ Player Profiles by Position<br>" +
                        "✓ Stadium & Branding Info<br>" +
                        "✓ Interactive 10-Question Quiz</p>" +
                        "</div>" +
                        "<div style='margin-top: 15px; padding: 12px; background-color: #A71930;'>" +
                        "<b style='color: #FFFFFF; font-size: 18px;'>RISE UP!</b>" +
                        "</div>" +
                        "</body></html>",
                "Atlanta Falcons Info",
                JOptionPane.INFORMATION_MESSAGE);

        boolean running = true;

        while (running) {
            // Main menu using dropdown
            String[] options = {
                    "Select an option...",
                    "Team History",
                    "Ownership & Front Office",
                    "Business & Partnerships",
                    "Stadium & Branding",
                    "Championships & Achievements",
                    "Notable Players",
                    "Current Team Info",
                    "2026 Roster 📋",
                    "Take a Quiz! 🎯",
                    "Games 🎮",
                    "Exit"
            };

            String choice = (String) JOptionPane.showInputDialog(
                    null,
                    "<html><body style='width: 400px; background-color: #000000; color: #FFFFFF; text-align: center;'>"
                            +
                            "<div style='background-color: #A71930; padding: 15px; margin-bottom: 15px;'>" +
                            "<h1 style='color: #FFFFFF; margin: 5px;'>🦅 ATLANTA FALCONS 🦅</h1>" +
                            "<h3 style='color: #FFFFFF; margin: 5px;'>Information Program</h3>" +
                            "</div>" +
                            "<p style='color: #FFFFFF; font-size: 14px; margin: 15px 0;'>" +
                            "Select a topic from the dropdown menu below:</p>" +
                            "<div style='margin-top: 15px; padding: 8px; background-color: #1a1a1a; border: 2px solid #A71930;'>"
                            +
                            "<b style='color: #A71930;'>RISE UP!</b>" +
                            "</div>" +
                            "</body></html>",
                    "Atlanta Falcons Menu",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    options,
                    options[0]);

            // If user closes dialog or cancels, exit
            if (choice == null) {
                JOptionPane.showMessageDialog(null,
                        "<html><body style='width: 350px; background-color: #000000; color: #FFFFFF; text-align: center;'>"
                                +
                                "<div style='background-color: #A71930; padding: 10px; margin-bottom: 10px;'>" +
                                "<h3 style='color: #FFFFFF; margin: 5px;'>Thank You!</h3>" +
                                "</div>" +
                                "<p style='color: #FFFFFF;'>Thanks for learning about the<br>Atlanta Falcons!</p>" +
                                "<div style='margin-top: 10px; padding: 8px; background-color: #A71930;'>" +
                                "<b style='color: #FFFFFF;'>RISE UP! 🦅</b>" +
                                "</div>" +
                                "</body></html>",
                        "Goodbye",
                        JOptionPane.INFORMATION_MESSAGE);
                break;
            }

            // Skip if user didn't change selection
            if (choice.equals("Select an option...")) {
                continue;
            }

            // Handle selection
            switch (choice) {
                case "Team History" -> showTeamHistory();
                case "Ownership & Front Office" -> showOwnershipAndFrontOffice();
                case "Business & Partnerships" -> showBusinessInfo();
                case "Stadium & Branding" -> showStadiumAndBranding();
                case "Championships & Achievements" -> showChampionships();
                case "Notable Players" -> showNotablePlayers();
                case "Current Team Info" -> showCurrentTeam();
                case "2026 Roster 📋" -> showRoster();
                case "Take a Quiz! 🎯" -> takeQuiz();
                case "Games 🎮" -> showGamesMenu();
                case "Exit" -> {
                    running = false;
                    JOptionPane.showMessageDialog(null,
                            "<html><body style='width: 350px; background-color: #000000; color: #FFFFFF; text-align: center;'>"
                                    +
                                    "<div style='background-color: #A71930; padding: 10px; margin-bottom: 10px;'>" +
                                    "<h3 style='color: #FFFFFF; margin: 5px;'>Thank You!</h3>" +
                                    "</div>" +
                                    "<p style='color: #FFFFFF;'>Thanks for learning about the<br>Atlanta Falcons!</p>" +
                                    "<div style='margin-top: 10px; padding: 8px; background-color: #A71930;'>" +
                                    "<b style='color: #FFFFFF;'>RISE UP! 🦅</b>" +
                                    "</div>" +
                                    "</body></html>",
                            "Goodbye",
                            JOptionPane.INFORMATION_MESSAGE);
                }
                default -> {
                }
            }
        }
    }

    private static void showTeamHistory() {
        String history = "<html><body style='width: 500px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
                +
                "<div style='text-align: center; background-color: #A71930; padding: 10px; margin-bottom: 15px;'>" +
                "<h2 style='color: #FFFFFF; margin: 5px;'>ATLANTA FALCONS HISTORY</h2>" +
                "</div>" +
                "<table style='width: 100%; color: #FFFFFF;'>" +
                "<tr>" +
                "<td style='padding: 5px;'><b style='color: #A71930;'>Founded:</b> 1966</td>" +
                "<td style='padding: 5px;'><b style='color: #A71930;'>Division:</b> NFC South</td>" +
                "</tr>" +
                "</table>" +
                "<p style='margin-top: 10px; color: #FFFFFF;'><b style='color: #A71930;'>Team Colors:</b> Red, Black, Silver, and White</p>"
                +
                "<hr style='border: 1px solid #A71930;'>" +
                "<p style='color: #FFFFFF; line-height: 1.6;'>" +
                "The Atlanta Falcons joined the NFL as an expansion " +
                "team in 1966. The team's name was chosen through a " +
                "fan contest, symbolizing pride, courage, and a " +
                "fighting spirit.</p>" +
                "<p style='color: #FFFFFF; line-height: 1.6;'>" +
                "The Falcons have had periods of great success, " +
                "including multiple playoff appearances and two " +
                "Super Bowl appearances.</p>" +
                "<div style='text-align: center; margin-top: 15px; padding: 8px; background-color: #A71930;'>" +
                "<b style='color: #FFFFFF; font-size: 14px;'>RISE UP! 🦅</b>" +
                "</div>" +
                "</body></html>";

        JOptionPane.showMessageDialog(null, history,
                "Team History", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showOwnershipAndFrontOffice() {
        String ownership = "<html><body style='width: 550px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
                +
                "<div style='text-align: center; background-color: #A71930; padding: 10px; margin-bottom: 15px;'>" +
                "<h2 style='color: #FFFFFF; margin: 5px;'>OWNERSHIP & FRONT OFFICE</h2>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 10px; border-left: 4px solid #A71930; margin-bottom: 10px;'>"
                +
                "<h3 style='color: #A71930; margin-top: 0;'>OWNER: Arthur M. Blank</h3>" +
                "<table style='width: 100%; color: #FFFFFF;'>" +
                "<tr><td style='padding: 3px;'>Purchase Date:</td><td style='padding: 3px;'>February 2002</td></tr>" +
                "<tr><td style='padding: 3px;'>Purchase Price:</td><td style='padding: 3px;'>$545 million</td></tr>" +
                "<tr><td style='padding: 3px;'>Co-founder:</td><td style='padding: 3px;'>The Home Depot</td></tr>" +
                "</table>" +
                "<ul style='color: #FFFFFF; margin: 10px 0;'>" +
                "<li>Also owns Atlanta United FC (MLS)</li>" +
                "<li>Mercedes-Benz Stadium (opened 2017)</li>" +
                "<li>Known for fan-first philosophy</li>" +
                "<li>Arthur M. Blank Family Foundation</li>" +
                "</ul>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 10px; margin-bottom: 10px;'>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'><b>Previous Owners:</b></p>" +
                "<p style='color: #FFFFFF; margin: 5px 0;'>• Rankin Smith Sr. (1966-1997)</p>" +
                "<p style='color: #FFFFFF; margin: 5px 0;'>• Taylor Smith (1997-2002)</p>" +
                "</div>" +
                "<hr style='border: 1px solid #A71930;'>" +
                "<h3 style='color: #A71930; text-align: center;'>FRONT OFFICE EXECUTIVES</h3>" +
                "<table style='width: 100%; color: #FFFFFF;'>" +
                "<tr>" +
                "<td style='width: 50%; padding: 10px; vertical-align: top;'>" +
                "<b style='color: #A71930;'>CEO:</b> Rich McKay<br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>NFL Competition Committee Chairman<br>Joined: 2004</span>"
                +
                "</td>" +
                "<td style='width: 50%; padding: 10px; vertical-align: top;'>" +
                "<b style='color: #A71930;'>GM:</b> Terry Fontenot<br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>Appointed: 2021<br>Previous: New Orleans Saints</span>"
                +
                "</td>" +
                "</tr>" +
                "<tr>" +
                "<td style='padding: 10px; vertical-align: top;'>" +
                "<b style='color: #A71930;'>Head Coach:</b> Raheem Morris<br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>Appointed: 2024</span>" +
                "</td>" +
                "<td style='padding: 10px; vertical-align: top;'>" +
                "<b style='color: #A71930;'>President/CEO AMB Sports:</b><br>Steve Cannon" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "<div style='text-align: center; margin-top: 15px; padding: 8px; background-color: #A71930;'>" +
                "<b style='color: #FFFFFF;'>RISE UP! 🦅</b>" +
                "</div>" +
                "</body></html>";

        JOptionPane.showMessageDialog(null, ownership,
                "Ownership & Front Office", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showBusinessInfo() {
        String business = "<html><body style='width: 520px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
                +
                "<div style='text-align: center; background-color: #A71930; padding: 10px; margin-bottom: 15px;'>" +
                "<h2 style='color: #FFFFFF; margin: 5px;'>BUSINESS & PARTNERSHIPS</h2>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>AMB SPORTS & ENTERTAINMENT</h3>" +
                "<p style='color: #FFFFFF; margin: 8px 0; font-size: 13px;'>Parent company that operates:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px; color: #FFFFFF;'>" +
                "<li>Atlanta Falcons (NFL)</li>" +
                "<li>Atlanta United FC (MLS)</li>" +
                "<li>Mercedes-Benz Stadium</li>" +
                "<li>PGA TOUR Superstore</li>" +
                "<li>Mountain Sky Guest Ranch</li>" +
                "</ul>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>MAJOR PARTNERSHIPS</h3>" +
                "<p style='color: #A5ACAF; font-weight: bold; margin: 8px 0 5px 0; font-size: 13px;'>Stadium Naming Rights:</p>"
                +
                "<p style='color: #FFFFFF; margin: 5px 0; font-size: 13px;'>• Mercedes-Benz</p>" +
                "<p style='color: #A5ACAF; font-weight: bold; margin: 10px 0 5px 0; font-size: 13px;'>Jersey Sponsor:</p>"
                +
                "<p style='color: #FFFFFF; margin: 5px 0; font-size: 13px;'>• Worldpay</p>" +
                "<p style='color: #A5ACAF; font-weight: bold; margin: 10px 0 5px 0; font-size: 13px;'>Official Partners:</p>"
                +
                "<p style='color: #FFFFFF; margin: 5px 0; font-size: 13px;'>" +
                "• Coca-Cola (Atlanta-based)<br>" +
                "• The Home Depot<br>" +
                "• Delta Air Lines<br>" +
                "• Chick-fil-A (Georgia-based)<br>" +
                "• IBM<br>" +
                "• Anheuser-Busch<br>" +
                "• Pepsi (beverage partner)</p>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>INNOVATIVE PRACTICES</h3>" +
                "<p style='color: #FFFFFF; margin: 8px 0; font-size: 13px;'>" +
                "<b style='color: #A5ACAF;'>Fan-First Pricing:</b><br>" +
                "$2 hot dogs, $2 sodas<br><br>" +
                "<b style='color: #A5ACAF;'>Technology:</b><br>" +
                "Cashless payments, mobile ticketing<br><br>" +
                "<b style='color: #A5ACAF;'>Community:</b><br>" +
                "Arthur Blank Family Foundation<br><br>" +
                "<b style='color: #A5ACAF;'>Sustainability:</b><br>" +
                "LEED Platinum certified stadium</p>" +
                "</div>" +
                "<div style='background-color: #A71930; padding: 12px;'>" +
                "<h4 style='color: #FFFFFF; margin: 5px 0;'>ECONOMIC IMPACT</h4>" +
                "<p style='color: #FFFFFF; margin: 8px 0; font-size: 13px;'>" +
                "• 100+ events annually<br>" +
                "• Significant revenue for Atlanta<br>" +
                "• Major metro area employer</p>" +
                "</div>" +
                "<div style='text-align: center; margin-top: 15px; padding: 10px; background-color: #A71930;'>" +
                "<b style='color: #FFFFFF; font-size: 16px;'>RISE UP! 🦅</b>" +
                "</div>" +
                "</body></html>";

        JOptionPane.showMessageDialog(null, business,
                "Business & Partnerships", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showStadiumAndBranding() {
        String combined = "<html><body style='width: 550px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
                +
                "<div style='text-align: center; background-color: #A71930; padding: 10px; margin-bottom: 15px;'>" +
                "<h2 style='color: #FFFFFF; margin: 5px;'>STADIUM & BRANDING</h2>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin-top: 0;'>MERCEDES-BENZ STADIUM</h3>" +
                "<table style='width: 100%; color: #FFFFFF;'>" +
                "<tr><td style='width: 50%;'><b style='color: #A5ACAF;'>Opened:</b> 2017</td>" +
                "<td><b style='color: #A5ACAF;'>Location:</b> Atlanta, GA</td></tr>" +
                "<tr><td><b style='color: #A5ACAF;'>Capacity:</b> 71,000</td>" +
                "<td><b style='color: #A5ACAF;'>Expandable:</b> 75,000</td></tr>" +
                "</table>" +
                "<p style='color: #A71930; font-weight: bold; margin: 10px 0 5px 0;'>Notable Features:</p>" +
                "<ul style='color: #FFFFFF; margin: 5px 0;'>" +
                "<li>Revolutionary retractable pinwheel roof</li>" +
                "<li>360° halo video board (largest in NFL)</li>" +
                "<li>Fan-friendly pricing ($2 hot dogs!)</li>" +
                "<li>LEED Platinum certified</li>" +
                "<li>Home to Atlanta United FC (MLS)</li>" +
                "</ul>" +
                "</div>" +
                "<hr style='border: 1px solid #A71930;'>" +
                "<h3 style='color: #A71930; text-align: center; margin: 15px 0;'>LOGO EVOLUTION</h3>" +
                "<table style='width: 100%; color: #FFFFFF;'>" +
                "<tr>" +
                "<td style='width: 33%; padding: 8px; vertical-align: top; background-color: #1a1a1a;'>" +
                "<b style='color: #A71930;'>1966-1989</b><br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>Black falcon<br>Classic design</span>" +
                "</td>" +
                "<td style='width: 33%; padding: 8px; vertical-align: top; background-color: #1a1a1a;'>" +
                "<b style='color: #A71930;'>1990-2002</b><br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>Aggressive design<br>\"Dirty Bird\" era</span>" +
                "</td>" +
                "<td style='width: 33%; padding: 8px; vertical-align: top; background-color: #1a1a1a;'>" +
                "<b style='color: #A71930;'>2003-Present</b><br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>F-shaped falcon<br>Current logo</span>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "<hr style='border: 1px solid #A71930; margin: 15px 0;'>" +
                "<h3 style='color: #A71930; text-align: center;'>TEAM COLORS & BRANDING</h3>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='padding: 8px; background-color: #A71930; text-align: center; font-weight: bold;'>RED<br>#A71930</td>"
                +
                "<td style='padding: 8px; background-color: #000000; border: 1px solid #A71930; text-align: center; font-weight: bold;'>BLACK<br>#000000</td>"
                +
                "<td style='padding: 8px; background-color: #A5ACAF; color: #000000; text-align: center; font-weight: bold;'>SILVER<br>#A5ACAF</td>"
                +
                "<td style='padding: 8px; background-color: #FFFFFF; color: #000000; text-align: center; font-weight: bold;'>WHITE<br>#FFFFFF</td>"
                +
                "</tr>" +
                "</table>" +
                "<div style='background-color: #1a1a1a; padding: 10px; margin-top: 15px;'>" +
                "<table style='width: 100%; color: #FFFFFF;'>" +
                "<tr><td><b style='color: #A71930;'>Motto:</b> \"Rise Up!\" (since 2007)</td></tr>" +
                "<tr><td><b style='color: #A71930;'>Mascot:</b> Freddie Falcon (since 1966)</td></tr>" +
                "<tr><td><b style='color: #A71930;'>Fight Song:</b> \"We Are Falcon Proud\"</td></tr>" +
                "</table>" +
                "</div>" +
                "<div style='text-align: center; margin-top: 15px; padding: 10px; background-color: #A71930;'>" +
                "<b style='color: #FFFFFF; font-size: 16px;'>RISE UP! 🦅</b>" +
                "</div>" +
                "</body></html>";

        JOptionPane.showMessageDialog(null, combined,
                "Stadium & Branding", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showChampionships() {
        String achievements = "<html><body style='width: 550px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
                +
                "<div style='text-align: center; background-color: #A71930; padding: 10px; margin-bottom: 15px;'>" +
                "<h2 style='color: #FFFFFF; margin: 5px;'>CHAMPIONSHIPS & ACHIEVEMENTS</h2>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 15px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; text-align: center; margin-top: 0;'>SUPER BOWL APPEARANCES: 2</h3>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; padding: 10px; background-color: #0d0d0d;'>" +
                "<b style='color: #A71930;'>Super Bowl XXXIII</b><br>" +
                "<span style='color: #A5ACAF;'>1998 Season</span><br>" +
                "Lost to Denver Broncos" +
                "</td>" +
                "<td style='width: 50%; padding: 10px; background-color: #0d0d0d;'>" +
                "<b style='color: #A71930;'>Super Bowl LI</b><br>" +
                "<span style='color: #A5ACAF;'>2016 Season</span><br>" +
                "Lost to New England Patriots" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<hr style='border: 1px solid #A71930;'>" +
                "<table style='width: 100%; color: #FFFFFF; margin: 15px 0;'>" +
                "<tr>" +
                "<td style='width: 50%; padding: 10px; text-align: center; background-color: #1a1a1a;'>" +
                "<h3 style='color: #A71930; margin: 5px 0;'>NFC CHAMPIONSHIPS</h3>" +
                "<p style='font-size: 32px; font-weight: bold; color: #FFFFFF; margin: 10px 0;'>2</p>" +
                "<span style='color: #A5ACAF;'>1998 • 2016</span>" +
                "</td>" +
                "<td style='width: 50%; padding: 10px; text-align: center; background-color: #1a1a1a;'>" +
                "<h3 style='color: #A71930; margin: 5px 0;'>DIVISION TITLES</h3>" +
                "<p style='font-size: 32px; font-weight: bold; color: #FFFFFF; margin: 10px 0;'>6</p>" +
                "<span style='color: #A5ACAF;'>1980, 1998, 2004<br>2010, 2012, 2016</span>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "<div style='text-align: center; padding: 10px; background-color: #1a1a1a; margin: 10px 0;'>" +
                "<b style='color: #A71930;'>PLAYOFF APPEARANCES:</b> <span style='color: #FFFFFF; font-size: 20px;'>14+</span>"
                +
                "</div>" +
                "<hr style='border: 1px solid #A71930;'>" +
                "<div style='background-color: #A71930; padding: 12px; margin-top: 15px;'>" +
                "<h4 style='color: #FFFFFF; margin: 5px 0;'>2016 SEASON HIGHLIGHTS</h4>" +
                "<p style='color: #FFFFFF; margin: 8px 0; font-size: 13px;'>" +
                "Led Super Bowl LI 28-3 in the third quarter<br>" +
                "• Matt Ryan - NFL MVP<br>" +
                "• Julio Jones - All-Pro WR<br>" +
                "• Highest-scoring offense in NFL history" +
                "</p>" +
                "</div>" +
                "<div style='text-align: center; margin-top: 15px; padding: 10px; background-color: #A71930;'>" +
                "<b style='color: #FFFFFF; font-size: 16px;'>RISE UP! 🦅</b>" +
                "</div>" +
                "</body></html>";

        JOptionPane.showMessageDialog(null, achievements,
                "Championships & Achievements", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showNotablePlayers() {
        // Player position menu using dropdown
        String[] playerOptions = {
                "Select a position...",
                "Quarterbacks (QB)",
                "Running Backs (RB)",
                "Wide Receivers & Tight Ends",
                "Offensive Line",
                "Defensive Line & Linebackers",
                "Defensive Backs (CB/S)",
                "Hall of Fame Overview",
                "Back to Main Menu"
        };

        String choice = (String) JOptionPane.showInputDialog(
                null,
                "<html><body style='width: 450px; background-color: #000000; color: #FFFFFF; text-align: center;'>" +
                        "<div style='background-color: #A71930; padding: 12px; margin-bottom: 12px;'>" +
                        "<h2 style='color: #FFFFFF; margin: 5px;'>NOTABLE PLAYERS</h2>" +
                        "</div>" +
                        "<p style='color: #FFFFFF; font-size: 14px;'>" +
                        "Select a position group to explore Falcons legends:</p>" +
                        "<div style='margin-top: 12px; padding: 6px; background-color: #1a1a1a; border: 2px solid #A71930;'>"
                        +
                        "<span style='color: #A5ACAF; font-size: 12px;'>Organized by football positions</span>" +
                        "</div>" +
                        "</body></html>",
                "Notable Falcons Players by Position",
                JOptionPane.QUESTION_MESSAGE,
                null,
                playerOptions,
                playerOptions[0]);

        // If user closes dialog or selects back, return
        if (choice == null || choice.equals("Back to Main Menu")) {
            return;
        }

        // Skip if user didn't change selection
        if (choice.equals("Select a position...")) {
            return;
        }

        // Handle selection
        switch (choice) {
            case "Quarterbacks (QB)" -> showQuarterbacks();
            case "Running Backs (RB)" -> showRunningBacks();
            case "Wide Receivers & Tight Ends" -> showReceiversAndTightEnds();
            case "Offensive Line" -> showOffensiveLine();
            case "Defensive Line & Linebackers" -> showDefensiveLineLB();
            case "Defensive Backs (CB/S)" -> showDefensiveBacks();
            case "Hall of Fame Overview" -> showHallOfFamers();
            default -> {
            }
        }
    }

    private static void showQuarterbacks() {
        String qbs = "<html><body style='width: 550px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
                +
                "<div style='text-align: center; background-color: #A71930; padding: 10px; margin-bottom: 15px;'>" +
                "<h2 style='color: #FFFFFF; margin: 5px;'>NOTABLE FALCONS QUARTERBACKS</h2>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>MATT RYAN - \"MATTY ICE\"</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 2008-2021 • Jersey #2 • College: Boston College</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>2016 NFL MVP (unanimous)</li>" +
                "<li>2008 Offensive ROY</li>" +
                "<li>4× Pro Bowl selection</li>" +
                "<li>Led to Super Bowl LI</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Franchise Records:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>Passing yards: 59,735</li>" +
                "<li>Passing TDs: 367</li>" +
                "<li>Completions: 5,339</li>" +
                "<li>Games started: 222</li>" +
                "</ul>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "<p style='color: #FFFFFF; margin: 8px 0; font-size: 13px; font-style: italic;'>" +
                "Ring of Honor candidate • Led highest-scoring offense in NFL (2016)</p>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>MICHAEL VICK</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 2001-2006 • Jersey #7 • College: Virginia Tech</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>1st overall pick (2001)</li>" +
                "<li>First African American QB #1</li>" +
                "<li>3× Pro Bowl w/ Falcons</li>" +
                "<li>First QB 1,000 rush yards</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Career Stats:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>11,505 passing yards</li>" +
                "<li>3,859 rushing yards</li>" +
                "<li>4.33 40-yard dash</li>" +
                "</ul>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "<p style='color: #FFFFFF; margin: 8px 0; font-size: 13px; font-style: italic;'>" +
                "Revolutionary dual-threat QB • Most electrifying Falcon ever</p>" +
                "</div>" +
                "<hr style='border: 1px solid #A71930;'>" +
                "<h4 style='color: #A71930; text-align: center; margin: 10px 0;'>OTHER NOTABLE QBs</h4>" +
                "<table style='width: 100%; color: #FFFFFF;'>" +
                "<tr>" +
                "<td style='width: 50%; padding: 10px; background-color: #1a1a1a; text-align: center;'>" +
                "<b style='color: #A71930;'>Steve Bartkowski</b><br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>(1975-1985)</span><br>" +
                "<span style='font-size: 13px;'>1st overall pick<br>2× Pro Bowl</span>" +
                "</td>" +
                "<td style='width: 50%; padding: 10px; background-color: #1a1a1a; text-align: center;'>" +
                "<b style='color: #A71930;'>Chris Chandler</b><br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>(1997-2001)</span><br>" +
                "<span style='font-size: 13px;'>Led to SB XXXIII</span>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "<div style='text-align: center; margin-top: 15px; padding: 10px; background-color: #A71930;'>" +
                "<b style='color: #FFFFFF; font-size: 16px;'>RISE UP! 🦅</b>" +
                "</div>" +
                "</body></html>";

        JOptionPane.showMessageDialog(null, qbs,
                "Quarterbacks", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showRunningBacks() {
        String rbs = "<html><body style='width: 550px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
                +
                "<div style='text-align: center; background-color: #A71930; padding: 10px; margin-bottom: 15px;'>" +
                "<h2 style='color: #FFFFFF; margin: 5px;'>NOTABLE FALCONS RUNNING BACKS</h2>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>WILLIAM ANDREWS</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 1979-1983, 1986 • College: Auburn</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>4× Pro Bowl selection</li>" +
                "<li>1979 NFL Offensive ROY</li>" +
                "<li>Led NFC in rushing (1983)</li>" +
                "<li>Ring of Honor inductee</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Legacy:</p>" +
                "<p style='font-size: 13px; margin: 5px 0;'>" +
                "One of the most talented running backs of his era, career cut short by injury.</p>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>JAMAL ANDERSON</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 1994-2001 • College: Utah</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>Pro Bowl selection (1998)</li>" +
                "<li>1,846 rushing yards (1998)</li>" +
                "<li>Franchise single-season record</li>" +
                "<li>Key to Super Bowl XXXIII run</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Legacy:</p>" +
                "<p style='font-size: 13px; margin: 5px 0;'>" +
                "Famous 'Dirty Bird' celebration creator. Beloved Falcon.</p>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>WARRICK DUNN</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 2004-2007 (ATL) • College: Florida State</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>3× Pro Bowl selection</li>" +
                "<li>2004 Walter Payton Man of Year</li>" +
                "<li>10,967 career rushing yards</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Off-Field:</p>" +
                "<p style='font-size: 13px; margin: 5px 0;'>" +
                "Warrick Dunn Charities builds homes for single parents.</p>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<hr style='border: 1px solid #A71930;'>" +
                "<h4 style='color: #A71930; text-align: center; margin: 10px 0;'>CURRENT STAR</h4>" +
                "<div style='padding: 10px; background-color: #1a1a1a; text-align: center;'>" +
                "<b style='color: #A71930; font-size: 16px;'>BIJAN ROBINSON</b><br>" +
                "<span style='color: #A5ACAF; font-size: 13px;'>8th overall pick (2023) • Texas</span><br>" +
                "<span style='color: #FFFFFF; font-size: 13px;'>Dynamic playmaker - Future franchise cornerstone</span>"
                +
                "</div>" +
                "<div style='text-align: center; margin-top: 15px; padding: 10px; background-color: #A71930;'>" +
                "<b style='color: #FFFFFF; font-size: 16px;'>RISE UP! 🦅</b>" +
                "</div>" +
                "</body></html>";

        JOptionPane.showMessageDialog(null, rbs,
                "Running Backs", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showReceiversAndTightEnds() {
        String wrs = "<html><body style='width: 550px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
                +
                "<div style='text-align: center; background-color: #A71930; padding: 10px; margin-bottom: 15px;'>" +
                "<h2 style='color: #FFFFFF; margin: 5px;'>RECEIVERS & TIGHT ENDS</h2>" +
                "</div>" +
                "<h3 style='color: #A71930; text-align: center; margin: 10px 0;'>WIDE RECEIVERS</h3>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>RODDY WHITE</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 2005-2015 • Jersey #84 • College: UAB</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>4× Pro Bowl (2008-2011)</li>" +
                "<li>2× Second-team All-Pro</li>" +
                "<li>Led NFL in receptions (115, 2010)</li>" +
                "<li>Ring of Honor inductee</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Franchise Records:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>Receptions: 808</li>" +
                "<li>Receiving yards: 10,863</li>" +
                "<li>Receiving TDs: 63</li>" +
                "<li>Six 1,000+ yard seasons</li>" +
                "</ul>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>JULIO JONES</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 2011-2020 • Jersey #11 • College: Alabama</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>7× Pro Bowl selection</li>" +
                "<li>2× First-team All-Pro</li>" +
                "<li>2015 NFL receiving yards leader</li>" +
                "<li>1,871 yards (2015)</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Career Stats:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>12,896 receiving yards</li>" +
                "<li>6'3\", 4.39 40-yard dash</li>" +
                "<li>Future Hall of Fame candidate</li>" +
                "</ul>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<hr style='border: 1px solid #A71930;'>" +
                "<h4 style='color: #A71930; text-align: center; margin: 10px 0;'>OTHER NOTABLE WRs</h4>" +
                "<table style='width: 100%; color: #FFFFFF;'>" +
                "<tr>" +
                "<td style='width: 33%; padding: 10px; background-color: #1a1a1a; text-align: center;'>" +
                "<b style='color: #A71930;'>Andre Rison</b><br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>(1990-1994)</span><br>" +
                "<span style='font-size: 13px;'>4× Pro Bowl<br>\"Bad Moon\"</span>" +
                "</td>" +
                "<td style='width: 33%; padding: 10px; background-color: #1a1a1a; text-align: center;'>" +
                "<b style='color: #A71930;'>Terance Mathis</b><br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>(1994-2001)</span><br>" +
                "<span style='font-size: 13px;'>1998 Pro Bowl<br>Super Bowl run</span>" +
                "</td>" +
                "<td style='width: 33%; padding: 10px; background-color: #1a1a1a; text-align: center;'>" +
                "<b style='color: #A71930;'>Drake London</b><br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>(2022-Present)</span><br>" +
                "<span style='font-size: 13px;'>8th pick (2022)<br>USC - Rising star</span>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "<hr style='border: 1px solid #A71930; margin: 15px 0;'>" +
                "<h3 style='color: #A71930; text-align: center; margin: 10px 0;'>TIGHT ENDS</h3>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>TONY GONZALEZ - Hall of Famer</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 2009-2013 • Jersey #88 • College: California</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Career Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>1,325 receptions (TE record)</li>" +
                "<li>15,127 receiving yards</li>" +
                "<li>14× Pro Bowl, 10× All-Pro</li>" +
                "<li>Hall of Fame (2019)</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>With Falcons:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>5× Pro Bowl (2009-2013)</li>" +
                "<li>409 receptions, 4,187 yards</li>" +
                "<li>35 touchdowns</li>" +
                "<li>Revolutionized TE position</li>" +
                "</ul>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<div style='padding: 10px; background-color: #1a1a1a; text-align: center;'>" +
                "<b style='color: #A71930; font-size: 16px;'>KYLE PITTS (Current)</b><br>" +
                "<span style='color: #A5ACAF; font-size: 13px;'>4th overall pick (2021) • Florida</span><br>" +
                "<span style='color: #FFFFFF; font-size: 13px;'>Elite receiving TE - Future star</span>" +
                "</div>" +
                "<div style='text-align: center; margin-top: 15px; padding: 10px; background-color: #A71930;'>" +
                "<b style='color: #FFFFFF; font-size: 16px;'>RISE UP! 🦅</b>" +
                "</div>" +
                "</body></html>";

        JOptionPane.showMessageDialog(null, wrs,
                "Receivers & Tight Ends", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showOffensiveLine() {
        String ol = "<html><body style='width: 550px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
                +
                "<div style='text-align: center; background-color: #A71930; padding: 10px; margin-bottom: 15px;'>" +
                "<h2 style='color: #FFFFFF; margin: 5px;'>NOTABLE OFFENSIVE LINEMEN</h2>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>JEFF VAN NOTE - Center</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 1969-1986 • College: Kentucky</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>6× Pro Bowl selection</li>" +
                "<li>Ring of Honor inductee</li>" +
                "<li>246 games played</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Legacy:</p>" +
                "<p style='font-size: 13px; margin: 5px 0;'>" +
                "Franchise record holder. One of best centers in NFL history. Anchored line for 18 seasons.</p>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>MIKE KENN - Tackle</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 1978-1994 • College: Michigan</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>5× Pro Bowl selection</li>" +
                "<li>3× All-Pro</li>" +
                "<li>Ring of Honor inductee</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Legacy:</p>" +
                "<p style='font-size: 13px; margin: 5px 0;'>" +
                "251 games played. Longest-tenured Falcon ever.</p>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>CHRIS HINTON - Guard/Tackle</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 1993-1998 (ATL) • College: Northwestern</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>7× Pro Bowl (career)</li>" +
                "<li>2× Pro Bowl with Falcons</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Legacy:</p>" +
                "<p style='font-size: 13px; margin: 5px 0;'>" +
                "Key blocker in 1998 Super Bowl run.</p>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<hr style='border: 1px solid #A71930;'>" +
                "<h4 style='color: #A71930; text-align: center; margin: 10px 0;'>OTHER NOTABLE LINEMEN</h4>" +
                "<table style='width: 100%; color: #FFFFFF;'>" +
                "<tr>" +
                "<td style='width: 33%; padding: 10px; background-color: #1a1a1a; text-align: center;'>" +
                "<b style='color: #A71930;'>Bill Fralic</b><br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>Guard (1985-1993)</span><br>" +
                "<span style='font-size: 13px;'>4× Pro Bowl</span>" +
                "</td>" +
                "<td style='width: 33%; padding: 10px; background-color: #1a1a1a; text-align: center;'>" +
                "<b style='color: #A71930;'>Bob Whitfield</b><br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>Tackle (1992-2001)</span><br>" +
                "<span style='font-size: 13px;'>Pro Bowl blocker</span>" +
                "</td>" +
                "<td style='width: 33%; padding: 10px; background-color: #1a1a1a; text-align: center;'>" +
                "<b style='color: #A71930;'>Todd McClure</b><br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>Center (1999-2013)</span><br>" +
                "<span style='font-size: 13px;'>2× Pro Bowl</span>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "<div style='text-align: center; margin-top: 15px; padding: 10px; background-color: #A71930;'>" +
                "<b style='color: #FFFFFF; font-size: 16px;'>RISE UP! 🦅</b>" +
                "</div>" +
                "</body></html>";

        JOptionPane.showMessageDialog(null, ol,
                "Offensive Line", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showDefensiveLineLB() {
        String def = "<html><body style='width: 550px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
                +
                "<div style='text-align: center; background-color: #A71930; padding: 10px; margin-bottom: 15px;'>" +
                "<h2 style='color: #FFFFFF; margin: 5px;'>DEFENSIVE LINE & LINEBACKERS</h2>" +
                "</div>" +
                "<h3 style='color: #A71930; text-align: center; margin: 10px 0;'>DEFENSIVE LINE</h3>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>CLAUDE HUMPHREY - DE</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 1968-1978 • Hall of Famer (2014)</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>6× Pro Bowl selection</li>" +
                "<li>1968 Defensive ROY</li>" +
                "<li>First defensive player in franchise</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Legacy:</p>" +
                "<p style='font-size: 13px; margin: 5px 0;'>" +
                "Fierce pass rusher who set the standard for Falcons defense.</p>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>JOHN ABRAHAM - DE</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 2006-2012</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>3× Pro Bowl with Falcons</li>" +
                "<li>68.5 sacks with Atlanta</li>" +
                "<li>Elite pass rusher</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Impact:</p>" +
                "<p style='font-size: 13px; margin: 5px 0;'>" +
                "Dominated opponents with speed and technique.</p>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<div style='padding: 10px; background-color: #1a1a1a; text-align: center; margin-bottom: 15px;'>" +
                "<b style='color: #A71930; font-size: 16px;'>GRADY JARRETT - DT (Current)</b><br>" +
                "<span style='color: #A5ACAF; font-size: 13px;'>Years: 2015-present</span><br>" +
                "<span style='color: #FFFFFF; font-size: 13px;'>5× Pro Bowl • Defensive captain • Team leader</span>" +
                "</div>" +
                "<hr style='border: 1px solid #A71930;'>" +
                "<h3 style='color: #A71930; text-align: center; margin: 10px 0;'>LINEBACKERS</h3>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>TOMMY NOBIS - 'MR. FALCON'</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 1966-1976 • Ring of Honor • Jersey #60 Retired</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>5× Pro Bowl selection</li>" +
                "<li>1966 NFL Rookie of the Year</li>" +
                "<li>First-ever Falcons draft pick</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Legacy:</p>" +
                "<p style='font-size: 13px; margin: 5px 0;'>" +
                "Known as 'Mr. Falcon' - the original franchise icon.</p>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>JESSIE TUGGLE - 'THE HAMMER'</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 1987-2000 • Ring of Honor</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>5× Pro Bowl selection</li>" +
                "<li>All-time leading tackler</li>" +
                "<li>Undrafted free agent success</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Legacy:</p>" +
                "<p style='font-size: 13px; margin: 5px 0;'>" +
                "Ultimate underdog story and defensive force.</p>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<div style='padding: 10px; background-color: #1a1a1a; text-align: center;'>" +
                "<b style='color: #A71930; font-size: 16px;'>KEITH BROOKING</b><br>" +
                "<span style='color: #A5ACAF; font-size: 13px;'>Years: 1998-2008</span><br>" +
                "<span style='color: #FFFFFF; font-size: 13px;'>5× Pro Bowl • Team captain • 1,188 career tackles</span>"
                +
                "</div>" +
                "<div style='text-align: center; margin-top: 15px; padding: 10px; background-color: #A71930;'>" +
                "<b style='color: #FFFFFF; font-size: 16px;'>RISE UP! 🦅</b>" +
                "</div>" +
                "</body></html>";

        JOptionPane.showMessageDialog(null, def,
                "Defensive Line & Linebackers", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showDefensiveBacks() {
        String dbs = "<html><body style='width: 550px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
                +
                "<div style='text-align: center; background-color: #A71930; padding: 10px; margin-bottom: 15px;'>" +
                "<h2 style='color: #FFFFFF; margin: 5px;'>DEFENSIVE BACKS (CB/S)</h2>" +
                "</div>" +
                "<h3 style='color: #A71930; text-align: center; margin: 10px 0;'>CORNERBACKS</h3>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>DEION SANDERS - 'PRIME TIME'</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 1989-1993 • Jersey #21 • College: Florida State • Hall of Famer (2011)</p>"
                +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>With Falcons:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>First 5 NFL seasons in Atlanta</li>" +
                "<li>24 interceptions in 5 seasons</li>" +
                "<li>Pro Bowl selection</li>" +
                "<li>Return specialist & shutdown corner</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Overall Career:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>8× Pro Bowl, 6× All-Pro</li>" +
                "<li>2× Super Bowl Champion</li>" +
                "<li>1994 Defensive Player of Year</li>" +
                "<li>Also played MLB (1989-2001)</li>" +
                "</ul>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "<p style='color: #FFFFFF; margin: 8px 0; font-size: 13px; font-style: italic;'>" +
                "Only athlete in both Super Bowl AND World Series. Greatest cornerback debate. Current Colorado head coach.</p>"
                +
                "</div>" +
                "<div style='padding: 10px; background-color: #1a1a1a; text-align: center; margin-bottom: 15px;'>" +
                "<b style='color: #A71930; font-size: 16px;'>ROLANDO MCCLAIN</b><br>" +
                "<span style='color: #A5ACAF; font-size: 13px;'>Years: 1988-1995</span><br>" +
                "<span style='color: #FFFFFF; font-size: 13px;'>Pro Bowl cornerback • Solid coverage skills</span>" +
                "</div>" +
                "<hr style='border: 1px solid #A71930;'>" +
                "<h3 style='color: #A71930; text-align: center; margin: 10px 0;'>SAFETIES</h3>" +
                "<div style='background-color: #1a1a1a; padding: 12px; border-left: 4px solid #A71930; margin-bottom: 15px;'>"
                +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>WILLIAM WHITE</h3>" +
                "<p style='color: #A5ACAF; margin: 5px 0;'>Years: 1988-1999</p>" +
                "<table style='width: 100%; color: #FFFFFF; margin-top: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Achievements:</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; font-size: 13px;'>" +
                "<li>2× Pro Bowl selection</li>" +
                "<li>Franchise record 39 INTs</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; vertical-align: top;'>" +
                "<p style='color: #A71930; font-weight: bold; margin: 5px 0;'>Legacy:</p>" +
                "<p style='font-size: 13px; margin: 5px 0;'>" +
                "Consistent playmaker and team leader.</p>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "</div>" +
                "<table style='width: 100%; color: #FFFFFF;'>" +
                "<tr>" +
                "<td style='width: 50%; padding: 10px; background-color: #1a1a1a; text-align: center;'>" +
                "<b style='color: #A71930;'>Scott Case</b><br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>(1989-1994)</span><br>" +
                "<span style='font-size: 13px;'>Pro Bowl (1993)<br>Ball-hawking safety</span>" +
                "</td>" +
                "<td style='width: 50%; padding: 10px; background-color: #1a1a1a; text-align: center;'>" +
                "<b style='color: #A71930;'>Jessie Bates III</b><br>" +
                "<span style='color: #A5ACAF; font-size: 12px;'>(2023-Present)</span><br>" +
                "<span style='font-size: 13px;'>All-Pro safety<br>Defensive leader</span>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "<div style='text-align: center; margin-top: 15px; padding: 10px; background-color: #A71930;'>" +
                "<b style='color: #FFFFFF; font-size: 16px;'>RISE UP! 🦅</b>" +
                "</div>" +
                "</body></html>";

        JOptionPane.showMessageDialog(null, dbs,
                "Defensive Backs", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showHallOfFamers() {
        String hof = "<html><body style='width: 550px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
                +
                "<div style='text-align: center; background-color: #A71930; padding: 10px; margin-bottom: 15px;'>" +
                "<h2 style='color: #FFFFFF; margin: 5px;'>ATLANTA FALCONS HALL OF FAMERS</h2>" +
                "</div>" +
                "<table style='width: 100%; color: #FFFFFF; margin-bottom: 10px;'>" +
                "<tr>" +
                "<td style='width: 50%; padding: 10px; background-color: #1a1a1a; vertical-align: top;'>" +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>DEION SANDERS</h3>" +
                "<p style='color: #A5ACAF; margin: 0; font-size: 13px;'>Cornerback • Jersey #21</p>" +
                "<p style='margin: 8px 0;'><b style='color: #A71930;'>Inducted:</b> 2011<br>" +
                "<b style='color: #A71930;'>Years:</b> 1989-1993</p>" +
                "</td>" +
                "<td style='width: 50%; padding: 10px; background-color: #1a1a1a; vertical-align: top;'>" +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>CLAUDE HUMPHREY</h3>" +
                "<p style='color: #A5ACAF; margin: 0; font-size: 13px;'>Defensive End</p>" +
                "<p style='margin: 8px 0;'><b style='color: #A71930;'>Inducted:</b> 2014<br>" +
                "<b style='color: #A71930;'>Years:</b> 1968-1978</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; color: #FFFFFF; font-size: 12px;'>" +
                "<li>6× Pro Bowl</li>" +
                "<li>1968 Defensive ROY</li>" +
                "</ul>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "<table style='width: 100%; color: #FFFFFF;'>" +
                "<tr>" +
                "<td style='width: 50%; padding: 10px; background-color: #1a1a1a; vertical-align: top;'>" +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>TOMMY NOBIS</h3>" +
                "<p style='color: #A5ACAF; margin: 0; font-size: 13px;'>Linebacker • Jersey #60 (Retired)</p>" +
                "<p style='margin: 8px 0;'><b style='color: #A71930;'>Ring of Honor</b><br>" +
                "<b style='color: #A71930;'>Years:</b> 1966-1976</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; color: #FFFFFF; font-size: 12px;'>" +
                "<li>5× Pro Bowl</li>" +
                "<li>1966 NFL ROY</li>" +
                "<li>First Falcons draft pick</li>" +
                "<li>\"Mr. Falcon\"</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; padding: 10px; background-color: #1a1a1a; vertical-align: top;'>" +
                "<h3 style='color: #A71930; margin: 0 0 8px 0;'>TONY GONZALEZ</h3>" +
                "<p style='color: #A5ACAF; margin: 0; font-size: 13px;'>Tight End • Jersey #88</p>" +
                "<p style='margin: 8px 0;'><b style='color: #A71930;'>Inducted:</b> 2019<br>" +
                "<b style='color: #A71930;'>Years:</b> 2009-2013</p>" +
                "<ul style='margin: 5px 0; padding-left: 20px; color: #FFFFFF; font-size: 12px;'>" +
                "<li>5× Pro Bowl w/ Atlanta</li>" +
                "<li>Career: 1,325 rec</li>" +
                "<li>15,127 yards</li>" +
                "<li>Revolutionized TE position</li>" +
                "</ul>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "<div style='text-align: center; margin-top: 15px; padding: 10px; background-color: #A71930;'>" +
                "<b style='color: #FFFFFF; font-size: 16px;'>RISE UP! 🦅</b>" +
                "</div>" +
                "</body></html>";

        JOptionPane.showMessageDialog(null, hof,
                "Hall of Famers", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showRoster() {
        // ── Load CSV data ──────────────────────────────────────────────────────
        String csvPath = "atlanta_falcons_2026_roster.csv";
        List<String[]> rows = new ArrayList<>();
        String[] columnNames = null;

        // Try several locations so the file can sit next to the .class or .java
        String[] searchPaths = {
                csvPath,
                "uploads/" + csvPath,
                System.getProperty("user.dir") + "/" + csvPath,
                System.getProperty("user.dir") + "/uploads/" + csvPath,
                "/mnt/user-data/uploads/" + csvPath
        };

        for (String path : searchPaths) {
            File f = new File(path);
            if (f.exists()) {
                try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                    String line;
                    boolean first = true;
                    while ((line = br.readLine()) != null) {
                        String[] parts = line.split(",", -1);
                        if (first) {
                            columnNames = parts;
                            first = false;
                        } else {
                            rows.add(parts);
                        }
                    }
                    break;
                } catch (IOException ex) {
                    /* try next path */ }
            }
        }

        // Fallback if file not found
        if (columnNames == null) {
            JOptionPane.showMessageDialog(null,
                    "<html><body style='width:380px;background-color:#000;color:#FFF;text-align:center;'>" +
                            "<div style='background-color:#A71930;padding:10px;margin-bottom:10px;'>" +
                            "<h3 style='color:#FFF;margin:5px;'>File Not Found</h3></div>" +
                            "<p>Could not locate <b>atlanta_falcons_2026_roster.csv</b>.<br>" +
                            "Please place it in the same folder as this program.</p>" +
                            "<div style='margin-top:10px;padding:8px;background-color:#A71930;'>" +
                            "<b style='color:#FFF;'>RISE UP! 🦅</b></div></body></html>",
                    "Roster Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        final List<String[]> allRows = rows;
        final String[] cols = columnNames;

        // ── Build JDialog ──────────────────────────────────────────────────────
        JDialog dialog = new JDialog((Frame) null, "2026 Atlanta Falcons Roster", true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setSize(1200, 640);
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(true);

        // Master panel – black background
        JPanel master = new JPanel(new BorderLayout(0, 0));
        master.setBackground(Color.BLACK);

        // ── Header ────────────────────────────────────────────────────────────
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(0xA71930));
        header.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        JLabel title = new JLabel("🦅  2026 ATLANTA FALCONS ROSTER  🦅", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        header.add(title, BorderLayout.CENTER);

        // Roster stats bar
        long active = allRows.stream().filter(r -> r.length > 8 && r[8].trim().equalsIgnoreCase("Active")).count();
        long reserve = allRows.stream().filter(r -> r.length > 8 && r[8].trim().startsWith("Reserve")).count();
        long practice = allRows.stream().filter(r -> r.length > 8 && r[8].trim().startsWith("Practice")).count();
        JLabel stats = new JLabel(
                String.format("Total Players: %d  |  Active: %d  |  Reserve: %d  |  Practice Squad: %d",
                        allRows.size(), active, reserve, practice),
                SwingConstants.CENTER);
        stats.setForeground(new Color(0xA5ACAF));
        stats.setFont(new Font("Arial", Font.PLAIN, 12));
        stats.setBorder(BorderFactory.createEmptyBorder(4, 0, 0, 0));
        header.add(stats, BorderLayout.SOUTH);
        master.add(header, BorderLayout.NORTH);

        // ── Filter bar ────────────────────────────────────────────────────────
        JPanel filterBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        filterBar.setBackground(new Color(0x1a1a1a));
        filterBar.setBorder(BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(0xA71930)));

        JLabel searchLbl = new JLabel("🔍 Search:");
        searchLbl.setForeground(Color.WHITE);
        searchLbl.setFont(new Font("Arial", Font.BOLD, 13));
        JTextField searchField = new JTextField(15);
        searchField.setBackground(new Color(0x2a2a2a));
        searchField.setForeground(Color.WHITE);
        searchField.setCaretColor(Color.WHITE);
        searchField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(0xA71930), 1),
                BorderFactory.createEmptyBorder(3, 6, 3, 6)));
        searchField.setFont(new Font("Arial", Font.PLAIN, 13));

        JLabel posLbl = new JLabel("  Position:");
        posLbl.setForeground(Color.WHITE);
        posLbl.setFont(new Font("Arial", Font.BOLD, 13));

        // Collect unique positions
        Set<String> posSet = new TreeSet<>();
        for (String[] r : allRows)
            if (r.length > 2)
                posSet.add(r[2].trim());
        String[] posOptions = new String[posSet.size() + 1];
        posOptions[0] = "All Positions";
        int pi = 1;
        for (String p : posSet)
            posOptions[pi++] = p;
        JComboBox<String> posFilter = new JComboBox<>(posOptions);
        posFilter.setBackground(new Color(0x2a2a2a));
        posFilter.setForeground(Color.WHITE);
        posFilter.setFont(new Font("Arial", Font.PLAIN, 13));

        JLabel statusLbl = new JLabel("  Status:");
        statusLbl.setForeground(Color.WHITE);
        statusLbl.setFont(new Font("Arial", Font.BOLD, 13));
        String[] statusOptions = { "All Statuses", "Active", "Reserve", "Practice Squad" };
        JComboBox<String> statusFilter = new JComboBox<>(statusOptions);
        statusFilter.setBackground(new Color(0x2a2a2a));
        statusFilter.setForeground(Color.WHITE);
        statusFilter.setFont(new Font("Arial", Font.PLAIN, 13));

        JButton clearBtn = new JButton("Clear Filters");
        clearBtn.setBackground(new Color(0xA71930));
        clearBtn.setForeground(Color.WHITE);
        clearBtn.setFocusPainted(false);
        clearBtn.setFont(new Font("Arial", Font.BOLD, 12));
        clearBtn.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        clearBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JButton addPlayerBtn = new JButton("+ Add Player");
        addPlayerBtn.setBackground(new Color(0x2a8a2a));
        addPlayerBtn.setForeground(Color.WHITE);
        addPlayerBtn.setFocusPainted(false);
        addPlayerBtn.setFont(new Font("Arial", Font.BOLD, 12));
        addPlayerBtn.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        addPlayerBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JButton removePlayerBtn = new JButton("- Remove Player");
        removePlayerBtn.setBackground(new Color(0x8a2a2a));
        removePlayerBtn.setForeground(Color.WHITE);
        removePlayerBtn.setFocusPainted(false);
        removePlayerBtn.setFont(new Font("Arial", Font.BOLD, 12));
        removePlayerBtn.setBorder(BorderFactory.createEmptyBorder(5, 12, 5, 12));
        removePlayerBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        filterBar.add(searchLbl);
        filterBar.add(searchField);
        filterBar.add(posLbl);
        filterBar.add(posFilter);
        filterBar.add(statusLbl);
        filterBar.add(statusFilter);
        filterBar.add(clearBtn);
        filterBar.add(Box.createHorizontalStrut(10));
        filterBar.add(addPlayerBtn);
        filterBar.add(removePlayerBtn);
        master.add(filterBar, BorderLayout.CENTER); // temporarily; will rearrange below

        // ── Table ─────────────────────────────────────────────────────────────
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        for (String[] row : allRows) {
            // Pad short rows
            String[] padded = Arrays.copyOf(row, cols.length);
            for (int i = 0; i < padded.length; i++)
                if (padded[i] == null)
                    padded[i] = "";
            model.addRow(padded);
        }

        JTable table = new JTable(model);
        table.setBackground(new Color(0x121212));
        table.setForeground(Color.WHITE);
        table.setGridColor(new Color(0x2d2d2d));
        table.setRowHeight(26);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setSelectionBackground(new Color(0xA71930));
        table.setSelectionForeground(Color.WHITE);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_ALL_COLUMNS);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(true);
        table.setIntercellSpacing(new Dimension(1, 1));

        // Header styling
        table.getTableHeader().setBackground(new Color(0xA71930));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        table.getTableHeader().setReorderingAllowed(false);
        table.getTableHeader().setPreferredSize(new Dimension(0, 32));

        // Alternating row colours + Status colour coding
        int statusCol = -1;
        for (int i = 0; i < cols.length; i++) {
            if (cols[i].equalsIgnoreCase("Status")) {
                statusCol = i;
                break;
            }
        }
        final int SC = statusCol;
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(
                    JTable t, Object val, boolean sel, boolean focus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, sel, focus, row, col);
                if (!sel) {
                    String statusVal = SC >= 0
                            ? (String) t.getModel().getValueAt(t.convertRowIndexToModel(row), SC)
                            : "";
                    if (statusVal.startsWith("Reserve")) {
                        c.setBackground(new Color(0x1e1010));
                    } else if (statusVal.startsWith("Practice")) {
                        c.setBackground(new Color(0x101a10));
                    } else {
                        c.setBackground(row % 2 == 0 ? new Color(0x121212) : new Color(0x1c1c1c));
                    }
                    c.setForeground(Color.WHITE);
                } else {
                    c.setBackground(new Color(0xA71930));
                    c.setForeground(Color.WHITE);
                }
                ((JLabel) c).setBorder(BorderFactory.createEmptyBorder(0, 6, 0, 6));
                return c;
            }
        });

        // Sorting
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        // Column widths
        int[] widths = { 45, 175, 55, 55, 60, 40, 80, 150, 210 };
        for (int i = 0; i < Math.min(widths.length, table.getColumnCount()); i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(new Color(0x121212));
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(0xA71930), 1));

        // ── Footer ────────────────────────────────────────────────────────────
        JLabel resultCount = new JLabel("Showing all " + allRows.size() + " players", SwingConstants.LEFT);
        resultCount.setForeground(new Color(0xA5ACAF));
        resultCount.setFont(new Font("Arial", Font.ITALIC, 12));

        JPanel footer = new JPanel(new BorderLayout());
        footer.setBackground(new Color(0x1a1a1a));
        footer.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(2, 0, 0, 0, new Color(0xA71930)),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)));
        footer.add(resultCount, BorderLayout.WEST);
        JLabel riseUp = new JLabel("RISE UP! 🦅", SwingConstants.RIGHT);
        riseUp.setForeground(new Color(0xA71930));
        riseUp.setFont(new Font("Arial", Font.BOLD, 14));
        footer.add(riseUp, BorderLayout.EAST);

        // ── Assemble layout properly ───────────────────────────────────────────
        master.remove(filterBar); // was added temporarily above
        JPanel centerStack = new JPanel(new BorderLayout());
        centerStack.setBackground(Color.BLACK);
        centerStack.add(filterBar, BorderLayout.NORTH);
        centerStack.add(scrollPane, BorderLayout.CENTER);
        master.add(centerStack, BorderLayout.CENTER);
        master.add(footer, BorderLayout.SOUTH);

        dialog.setContentPane(master);

        // ── Filter logic ──────────────────────────────────────────────────────
        Runnable applyFilters = () -> {
            String text = searchField.getText().trim().toLowerCase();
            String pos = (String) posFilter.getSelectedItem();
            String status = (String) statusFilter.getSelectedItem();

            List<RowFilter<DefaultTableModel, Integer>> filters = new ArrayList<>();
            if (!text.isEmpty()) {
                filters.add(RowFilter.regexFilter("(?i)" + java.util.regex.Pattern.quote(text)));
            }
            if (pos != null && !pos.equals("All Positions")) {
                final String fp = pos;
                filters.add(RowFilter.regexFilter("(?i)^" + java.util.regex.Pattern.quote(fp) + "$",
                        getColIndex(cols, "Position")));
            }
            if (status != null && !status.equals("All Statuses")) {
                final String fs = status;
                filters.add(RowFilter.regexFilter("(?i)^" + java.util.regex.Pattern.quote(fs),
                        getColIndex(cols, "Status")));
            }
            if (filters.isEmpty()) {
                sorter.setRowFilter(null);
            } else if (filters.size() == 1) {
                sorter.setRowFilter(filters.get(0));
            } else {
                sorter.setRowFilter(RowFilter.andFilter(filters));
            }
            resultCount.setText("Showing " + table.getRowCount() + " of " + allRows.size() + " players");
        };

        searchField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                applyFilters.run();
            }
        });
        posFilter.addActionListener(e -> applyFilters.run());
        statusFilter.addActionListener(e -> applyFilters.run());
        clearBtn.addActionListener(e -> {
            searchField.setText("");
            posFilter.setSelectedIndex(0);
            statusFilter.setSelectedIndex(0);
            applyFilters.run();
        });

        addPlayerBtn.addActionListener(e -> {
            addPlayerDialog(dialog, model, cols, allRows, resultCount, applyFilters);
        });

        removePlayerBtn.addActionListener(e -> {
            removeSelectedPlayer(table, model, allRows, resultCount, applyFilters);
        });

        dialog.setVisible(true);
    }

    /** Helper: find column index by name (case-insensitive). */
    private static int getColIndex(String[] cols, String name) {
        for (int i = 0; i < cols.length; i++) {
            if (cols[i].trim().equalsIgnoreCase(name))
                return i;
        }
        return 0;
    }

    /** Add a new player to the roster */
    private static void addPlayerDialog(JDialog parent, DefaultTableModel model, String[] cols,
            List<String[]> allRows, JLabel resultCount, Runnable applyFilters) {
        JDialog addDialog = new JDialog(parent, "Add New Player", true);
        addDialog.setSize(550, 600);
        addDialog.setLocationRelativeTo(parent);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(Color.BLACK);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Header
        JPanel header = new JPanel();
        header.setBackground(new Color(0xA71930));
        header.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
        JLabel title = new JLabel("🦅 ADD NEW PLAYER 🦅", SwingConstants.CENTER);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        header.add(title);
        panel.add(header);
        panel.add(Box.createVerticalStrut(15));

        // Create input fields for each column
        JTextField[] fields = new JTextField[cols.length];
        for (int i = 0; i < cols.length; i++) {
            JPanel fieldPanel = new JPanel(new BorderLayout(10, 5));
            fieldPanel.setBackground(Color.BLACK);
            fieldPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));

            JLabel label = new JLabel(cols[i] + ":");
            label.setForeground(new Color(0xA71930));
            label.setFont(new Font("Arial", Font.BOLD, 13));
            label.setPreferredSize(new Dimension(100, 30));

            fields[i] = new JTextField();
            fields[i].setBackground(new Color(0x2a2a2a));
            fields[i].setForeground(Color.WHITE);
            fields[i].setCaretColor(Color.WHITE);
            fields[i].setFont(new Font("Arial", Font.PLAIN, 13));
            fields[i].setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(0xA71930), 1),
                    BorderFactory.createEmptyBorder(3, 6, 3, 6)));

            fieldPanel.add(label, BorderLayout.WEST);
            fieldPanel.add(fields[i], BorderLayout.CENTER);
            panel.add(fieldPanel);
            panel.add(Box.createVerticalStrut(5));
        }

        panel.add(Box.createVerticalStrut(10));

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(Color.BLACK);
        buttonPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));

        JButton saveBtn = new JButton("Save Player");
        saveBtn.setBackground(new Color(0x2a8a2a));
        saveBtn.setForeground(Color.WHITE);
        saveBtn.setFocusPainted(false);
        saveBtn.setFont(new Font("Arial", Font.BOLD, 14));
        saveBtn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        saveBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        JButton cancelBtn = new JButton("Cancel");
        cancelBtn.setBackground(new Color(0x8a2a2a));
        cancelBtn.setForeground(Color.WHITE);
        cancelBtn.setFocusPainted(false);
        cancelBtn.setFont(new Font("Arial", Font.BOLD, 14));
        cancelBtn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        cancelBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        saveBtn.addActionListener(e -> {
            String[] newPlayer = new String[cols.length];
            boolean hasData = false;
            for (int i = 0; i < cols.length; i++) {
                newPlayer[i] = fields[i].getText().trim();
                if (!newPlayer[i].isEmpty())
                    hasData = true;
            }

            if (!hasData) {
                JOptionPane.showMessageDialog(addDialog,
                        "<html><body style='width:350px;background-color:#000;color:#FFF;text-align:center;'>" +
                                "<div style='background-color:#A71930;padding:10px;margin-bottom:10px;'>" +
                                "<h3 style='color:#FFF;margin:5px;'>Empty Player</h3></div>" +
                                "<p>Please enter at least one field.</p></body></html>",
                        "Validation Error", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Add to both model and allRows list
            model.addRow(newPlayer);
            allRows.add(newPlayer);

            // Update count and apply filters
            resultCount.setText("Showing " + model.getRowCount() + " of " + allRows.size() + " players");
            applyFilters.run();

            JOptionPane.showMessageDialog(addDialog,
                    "<html><body style='width:350px;background-color:#000;color:#FFF;text-align:center;'>" +
                            "<div style='background-color:#A71930;padding:10px;margin-bottom:10px;'>" +
                            "<h3 style='color:#FFF;margin:5px;'>Success!</h3></div>" +
                            "<p>Player added successfully!</p>" +
                            "<div style='margin-top:10px;padding:8px;background-color:#A71930;'>" +
                            "<b style='color:#FFF;'>RISE UP! 🦅</b></div></body></html>",
                    "Player Added", JOptionPane.INFORMATION_MESSAGE);

            addDialog.dispose();
        });

        cancelBtn.addActionListener(e -> addDialog.dispose());

        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);
        panel.add(buttonPanel);

        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.getViewport().setBackground(Color.BLACK);
        scrollPane.setBorder(null);
        addDialog.add(scrollPane);
        addDialog.setVisible(true);
    }

    /** Remove selected player from the roster */
    private static void removeSelectedPlayer(JTable table, DefaultTableModel model,
            List<String[]> allRows, JLabel resultCount, Runnable applyFilters) {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(null,
                    "<html><body style='width:350px;background-color:#000;color:#FFF;text-align:center;'>" +
                            "<div style='background-color:#A71930;padding:10px;margin-bottom:10px;'>" +
                            "<h3 style='color:#FFF;margin:5px;'>No Selection</h3></div>" +
                            "<p>Please select a player to remove.</p></body></html>",
                    "Selection Required", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Get player name for confirmation
        int modelRow = table.convertRowIndexToModel(selectedRow);
        String playerName = (String) model.getValueAt(modelRow, 1); // Assuming column 1 is Name

        int confirm = JOptionPane.showConfirmDialog(null,
                "<html><body style='width:380px;background-color:#000;color:#FFF;text-align:center;'>" +
                        "<div style='background-color:#A71930;padding:10px;margin-bottom:10px;'>" +
                        "<h3 style='color:#FFF;margin:5px;'>Confirm Removal</h3></div>" +
                        "<p style='color:#FFF;'>Are you sure you want to remove:</p>" +
                        "<p style='color:#A71930;font-weight:bold;font-size:16px;'>" + playerName + "</p>" +
                        "<p style='color:#A5ACAF;font-size:12px;'>This action cannot be undone.</p></body></html>",
                "Confirm Removal",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            // Remove from both model and allRows list
            String[] removedRow = new String[model.getColumnCount()];
            for (int i = 0; i < model.getColumnCount(); i++) {
                removedRow[i] = (String) model.getValueAt(modelRow, i);
            }

            // Find and remove from allRows
            for (int i = 0; i < allRows.size(); i++) {
                String[] row = allRows.get(i);
                if (row.length > 1 && row[1].equals(removedRow[1])) {
                    allRows.remove(i);
                    break;
                }
            }

            model.removeRow(modelRow);
            resultCount.setText("Showing " + table.getRowCount() + " of " + allRows.size() + " players");
            applyFilters.run();

            JOptionPane.showMessageDialog(null,
                    "<html><body style='width:350px;background-color:#000;color:#FFF;text-align:center;'>" +
                            "<div style='background-color:#A71930;padding:10px;margin-bottom:10px;'>" +
                            "<h3 style='color:#FFF;margin:5px;'>Removed</h3></div>" +
                            "<p>Player removed successfully!</p>" +
                            "<div style='margin-top:10px;padding:8px;background-color:#A71930;'>" +
                            "<b style='color:#FFF;'>RISE UP! 🦅</b></div></body></html>",
                    "Player Removed", JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private static void showCurrentTeam() {
        String current = "<html><body style='width: 550px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
                +
                "<div style='text-align: center; background-color: #A71930; padding: 10px; margin-bottom: 15px;'>" +
                "<h2 style='color: #FFFFFF; margin: 5px;'>CURRENT TEAM (2024-2025)</h2>" +
                "</div>" +
                "<table style='width: 100%; color: #FFFFFF; margin-bottom: 15px;'>" +
                "<tr>" +
                "<td style='width: 50%; padding: 10px; background-color: #1a1a1a;'>" +
                "<b style='color: #A71930;'>HEAD COACH</b><br>" +
                "<span style='font-size: 16px;'>Raheem Morris</span>" +
                "</td>" +
                "<td style='width: 50%; padding: 10px; background-color: #1a1a1a;'>" +
                "<b style='color: #A71930;'>GENERAL MANAGER</b><br>" +
                "<span style='font-size: 16px;'>Terry Fontenot</span>" +
                "</td>" +
                "</tr>" +
                "<tr>" +
                "<td style='padding: 10px; background-color: #1a1a1a;'>" +
                "<b style='color: #A71930;'>OWNER</b><br>" +
                "<span style='font-size: 16px;'>Arthur Blank</span>" +
                "</td>" +
                "<td style='padding: 10px; background-color: #1a1a1a;'>" +
                "<b style='color: #A71930;'>MOTTO</b><br>" +
                "<span style='font-size: 16px;'>\"Rise Up!\"</span>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "<hr style='border: 1px solid #A71930;'>" +
                "<h3 style='color: #A71930; text-align: center; margin: 15px 0;'>KEY PLAYERS</h3>" +
                "<table style='width: 100%; color: #FFFFFF;'>" +
                "<tr>" +
                "<td style='width: 50%; padding: 10px; vertical-align: top; background-color: #1a1a1a;'>" +
                "<h4 style='color: #A71930; margin: 5px 0;'>OFFENSE</h4>" +
                "<ul style='margin: 8px 0; padding-left: 20px;'>" +
                "<li><b>QB:</b> Desmond Ridder/<br>Taylor Heinicke</li>" +
                "<li><b>RB:</b> Bijan Robinson<br><span style='color: #A5ACAF; font-size: 11px;'>(2023 1st round)</span></li>"
                +
                "<li><b>WR:</b> Drake London</li>" +
                "<li><b>TE:</b> Kyle Pitts</li>" +
                "</ul>" +
                "</td>" +
                "<td style='width: 50%; padding: 10px; vertical-align: top; background-color: #1a1a1a;'>" +
                "<h4 style='color: #A71930; margin: 5px 0;'>DEFENSE</h4>" +
                "<ul style='margin: 8px 0; padding-left: 20px;'>" +
                "<li><b>DT:</b> Grady Jarrett</li>" +
                "<li><b>S:</b> Jessie Bates III</li>" +
                "<li>Multiple young stars</li>" +
                "</ul>" +
                "</td>" +
                "</tr>" +
                "</table>" +
                "<hr style='border: 1px solid #A71930; margin: 15px 0;'>" +
                "<div style='background-color: #1a1a1a; padding: 12px;'>" +
                "<table style='width: 100%; color: #FFFFFF;'>" +
                "<tr>" +
                "<td style='width: 50%;'><b style='color: #A71930;'>Division:</b> NFC South</td>" +
                "<td style='width: 50%;'><b style='color: #A71930;'>Location:</b> Atlanta, GA</td>" +
                "</tr>" +
                "</table>" +
                "<p style='color: #A71930; font-weight: bold; margin: 10px 0 5px 0;'>Division Rivals:</p>" +
                "<p style='color: #FFFFFF; margin: 5px 0;'>• New Orleans Saints<br>• Tampa Bay Buccaneers<br>• Carolina Panthers</p>"
                +
                "</div>" +
                "<div style='text-align: center; margin-top: 15px; padding: 10px; background-color: #A71930;'>" +
                "<b style='color: #FFFFFF; font-size: 16px;'>RISE UP! 🦅</b>" +
                "</div>" +
                "</body></html>";

        JOptionPane.showMessageDialog(null, current,
                "Current Team Info", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void takeQuiz() {
        // Show intro with option to cancel
        int startQuiz = JOptionPane.showConfirmDialog(null,
                "<html><body style='width: 400px; background-color: #000000; color: #FFFFFF; text-align: center;'>" +
                        "<div style='background-color: #A71930; padding: 10px; margin-bottom: 10px;'>" +
                        "<h2 style='color: #FFFFFF; margin: 5px;'>FALCONS QUIZ</h2>" +
                        "</div>" +
                        "<p style='color: #FFFFFF; font-size: 14px;'>" +
                        "Test your knowledge with 10 questions about<br>" +
                        "the Atlanta Falcons!</p>" +
                        "<p style='color: #A5ACAF; margin-top: 15px;'><b>You can exit at any time by clicking Cancel.</b></p>"
                        +
                        "<p style='color: #A5ACAF; margin-top: 10px;'>Ready to begin?</p>" +
                        "<div style='margin-top: 10px; padding: 8px; background-color: #A71930;'>" +
                        "<b style='color: #FFFFFF;'>RISE UP! 🦅</b>" +
                        "</div>" +
                        "</body></html>",
                "Falcons Quiz",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE);

        // If user clicks No or closes dialog, return to main menu
        if (startQuiz != JOptionPane.YES_OPTION) {
            return;
        }

        int score = 0;
        int totalQuestions = 10;
        int questionsAnswered = 0;

        // Question 1: Team History
        String[] q1Options = { "1965", "1966", "1967", "1970" };
        int q1Answer = JOptionPane.showOptionDialog(null,
                "Question 1: What year was the Atlanta Falcons franchise founded?",
                "Quiz Question 1/10",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                q1Options,
                q1Options[0]);
        if (q1Answer == -1) { // User clicked Cancel or closed dialog
            showQuizExitMessage(score, questionsAnswered);
            return;
        }
        questionsAnswered++;
        if (q1Answer == 1) { // 1966 is correct
            score++;
            JOptionPane.showMessageDialog(null, "✓ Correct!", "Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "✗ Incorrect. The correct answer is 1966.",
                    "Result", JOptionPane.INFORMATION_MESSAGE);
        }

        // Question 2: Owner
        String[] q2Options = { "Jerry Jones", "Arthur Blank", "Robert Kraft", "Stan Kroenke" };
        int q2Answer = JOptionPane.showOptionDialog(null,
                "Question 2: Who is the current owner of the Atlanta Falcons?",
                "Quiz Question 2/10",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                q2Options,
                q2Options[0]);
        if (q2Answer == -1) {
            showQuizExitMessage(score, questionsAnswered);
            return;
        }
        questionsAnswered++;
        if (q2Answer == 1) { // Arthur Blank is correct
            score++;
            JOptionPane.showMessageDialog(null, "✓ Correct!", "Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "✗ Incorrect. The correct answer is Arthur Blank.",
                    "Result", JOptionPane.INFORMATION_MESSAGE);
        }

        // Question 3: Stadium
        String[] q3Options = { "Georgia Dome", "Mercedes-Benz Stadium", "Atlanta Stadium", "Falcons Field" };
        int q3Answer = JOptionPane.showOptionDialog(null,
                "Question 3: What is the name of the Falcons' current home stadium?",
                "Quiz Question 3/10",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                q3Options,
                q3Options[0]);
        if (q3Answer == -1) {
            showQuizExitMessage(score, questionsAnswered);
            return;
        }
        questionsAnswered++;
        if (q3Answer == 1) { // Mercedes-Benz Stadium is correct
            score++;
            JOptionPane.showMessageDialog(null, "✓ Correct!", "Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "✗ Incorrect. The correct answer is Mercedes-Benz Stadium.",
                    "Result", JOptionPane.INFORMATION_MESSAGE);
        }

        // Question 4: Super Bowl
        String[] q4Options = { "0", "1", "2", "3" };
        int q4Answer = JOptionPane.showOptionDialog(null,
                "Question 4: How many Super Bowl appearances have the Falcons made?",
                "Quiz Question 4/10",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                q4Options,
                q4Options[0]);
        if (q4Answer == -1) {
            showQuizExitMessage(score, questionsAnswered);
            return;
        }
        questionsAnswered++;
        if (q4Answer == 2) { // 2 is correct
            score++;
            JOptionPane.showMessageDialog(null, "✓ Correct! (1998 and 2016)", "Result",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "✗ Incorrect. The correct answer is 2 (1998 and 2016).",
                    "Result", JOptionPane.INFORMATION_MESSAGE);
        }

        // Question 5: Team Motto
        String[] q5Options = { "Fly High!", "Rise Up!", "Bird Gang!", "In Flight!" };
        int q5Answer = JOptionPane.showOptionDialog(null,
                "Question 5: What is the Atlanta Falcons' team motto?",
                "Quiz Question 5/10",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                q5Options,
                q5Options[0]);
        if (q5Answer == -1) {
            showQuizExitMessage(score, questionsAnswered);
            return;
        }
        questionsAnswered++;
        if (q5Answer == 1) { // Rise Up! is correct
            score++;
            JOptionPane.showMessageDialog(null, "✓ Correct!", "Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "✗ Incorrect. The correct answer is 'Rise Up!'",
                    "Result", JOptionPane.INFORMATION_MESSAGE);
        }

        // Question 6: Colors
        String[] q6Options = { "Red and Blue", "Red and Black", "Black and Gold", "Red and White" };
        int q6Answer = JOptionPane.showOptionDialog(null,
                "Question 6: What are the primary team colors of the Falcons?",
                "Quiz Question 6/10",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                q6Options,
                q6Options[0]);
        if (q6Answer == -1) {
            showQuizExitMessage(score, questionsAnswered);
            return;
        }
        questionsAnswered++;
        if (q6Answer == 1) { // Red and Black is correct
            score++;
            JOptionPane.showMessageDialog(null, "✓ Correct!", "Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "✗ Incorrect. The correct answer is Red and Black.",
                    "Result", JOptionPane.INFORMATION_MESSAGE);
        }

        // Question 7: Division
        String[] q7Options = { "NFC East", "NFC West", "NFC South", "NFC North" };
        int q7Answer = JOptionPane.showOptionDialog(null,
                "Question 7: What division do the Falcons play in?",
                "Quiz Question 7/10",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                q7Options,
                q7Options[0]);
        if (q7Answer == -1) {
            showQuizExitMessage(score, questionsAnswered);
            return;
        }
        questionsAnswered++;
        if (q7Answer == 2) { // NFC South is correct
            score++;
            JOptionPane.showMessageDialog(null, "✓ Correct!", "Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "✗ Incorrect. The correct answer is NFC South.",
                    "Result", JOptionPane.INFORMATION_MESSAGE);
        }

        // Question 8: Matt Ryan
        String[] q8Options = { "2006", "2008", "2010", "2012" };
        int q8Answer = JOptionPane.showOptionDialog(null,
                "Question 8: What year was Matt Ryan drafted by the Falcons?",
                "Quiz Question 8/10",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                q8Options,
                q8Options[0]);
        if (q8Answer == -1) {
            showQuizExitMessage(score, questionsAnswered);
            return;
        }
        questionsAnswered++;
        if (q8Answer == 1) { // 2008 is correct
            score++;
            JOptionPane.showMessageDialog(null, "✓ Correct!", "Result", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "✗ Incorrect. The correct answer is 2008.",
                    "Result", JOptionPane.INFORMATION_MESSAGE);
        }

        // Question 9: NFC Championships
        String[] q9Options = { "1", "2", "3", "4" };
        int q9Answer = JOptionPane.showOptionDialog(null,
                "Question 9: How many NFC Championships have the Falcons won?",
                "Quiz Question 9/10",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                q9Options,
                q9Options[0]);
        if (q9Answer == -1) {
            showQuizExitMessage(score, questionsAnswered);
            return;
        }
        questionsAnswered++;
        if (q9Answer == 1) { // 2 is correct
            score++;
            JOptionPane.showMessageDialog(null, "✓ Correct! (1998 and 2016)", "Result",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "✗ Incorrect. The correct answer is 2 (1998 and 2016).",
                    "Result", JOptionPane.INFORMATION_MESSAGE);
        }

        // Question 10: Super Bowl LI Lead
        String[] q10Options = { "21-3", "24-3", "28-3", "31-3" };
        int q10Answer = JOptionPane.showOptionDialog(null,
                "Question 10: What was the Falcons' famous lead in Super Bowl LI before the comeback?",
                "Quiz Question 10/10",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE,
                null,
                q10Options,
                q10Options[0]);
        if (q10Answer == -1) {
            showQuizExitMessage(score, questionsAnswered);
            return;
        }
        questionsAnswered++;
        if (q10Answer == 2) { // 28-3 is correct
            score++;
            JOptionPane.showMessageDialog(null, "✓ Correct! The infamous 28-3 lead.", "Result",
                    JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "✗ Incorrect. The correct answer is 28-3.",
                    "Result", JOptionPane.INFORMATION_MESSAGE);
        }
        // Display final score
        double percentage = (score * 100.0) / totalQuestions;
        String grade;
        String message;

        if (percentage >= 90) {
            grade = "A - Outstanding!";
            message = "🏆 Excellent! You're a true Falcons expert!";
        } else if (percentage >= 80) {
            grade = "B - Great Job!";
            message = "👏 Great work! You know your Falcons history!";
        } else if (percentage >= 70) {
            grade = "C - Good Effort!";
            message = "👍 Good job! Keep learning about the Falcons!";
        } else if (percentage >= 60) {
            grade = "D - Keep Studying!";
            message = "📚 Not bad! Review the information and try again!";
        } else {
            grade = "F - Need More Study";
            message = "📖 Keep reading! Explore the other sections to learn more!";
        }

        JOptionPane.showMessageDialog(null,
                """
                        \u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550
                        QUIZ COMPLETE!
                        \u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550\u2550

                        Your Score: """
                        + score + " / " + totalQuestions + "\n" +
                        "Percentage: " + String.format("%.1f", percentage) + "%\n" +
                        "Grade: " + grade + "\n\n" +
                        message + "\n\n" +
                        "Rise Up! 🦅",
                "Quiz Results",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // ═══════════════════════════════════════════════════════════════════════
    // FIELD GOAL KICK GAME
    // ═══════════════════════════════════════════════════════════════════════
    private static void playFieldGoalGame() {
        final Color RED = new Color(0xA71930);
        final Color SILVER = new Color(0xA5ACAF);
        final Color DARK = new Color(0x1a1a1a);
        final Color DARKER = new Color(0x0d0d0d);
        final Color SKY = new Color(0x87CEEB);
        final Color GREEN_F = new Color(0x2E7D32);

        // ── Game state ───────────────────────────────────────────────────
        final int[] score = { 0 };
        final int[] attempts = { 0 };
        final int[] streak = { 0 };
        final int[] bestStreak = { 0 };
        final int[] distYards = { 20 };
        final int[] wind = { 0 };
        final int[] power = { 50 };
        final boolean[] charging = { false };
        final boolean[] aimLeft = { false };
        final boolean[] aimRight = { false };
        final int[] aimOffset = { 0 };
        final boolean[] ballFlight = { false };
        final double[] ballX = { 0 };
        final double[] ballY = { 0 };
        final double[] velX = { 0 };
        final double[] velY = { 0 };
        final String[] resultMsg = { "" };
        final Color[] resultCol = { Color.WHITE };
        final boolean[] powerUp = { true };

        Runnable resetWind = () -> wind[0] = (int) (Math.random() * 11) - 5;
        resetWind.run();

        // ── Dialog ───────────────────────────────────────────────────────
        JDialog dialog = new JDialog((java.awt.Frame) null, "Field Goal Kick! 🏈", true);
        dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        dialog.setSize(700, 560);
        dialog.setLocationRelativeTo(null);
        dialog.setResizable(false);

        // ── Canvas ───────────────────────────────────────────────────────
        JPanel canvas = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                int W = getWidth(), H = getHeight();
                int groundY = H * 2 / 3;

                // Sky
                g2.setPaint(new GradientPaint(0, 0, SKY, 0, groundY, new Color(0xC8E6FF)));
                g2.fillRect(0, 0, W, groundY);

                // Crowd silhouette strip
                g2.setColor(new Color(0, 0, 0, 60));
                for (int cx = 0; cx < W; cx += 14) {
                    int headH = 18 + (int) (Math.sin(cx * 0.4) * 6);
                    g2.fillOval(cx, groundY - headH - 8, 12, headH);
                }

                // Field
                g2.setPaint(new GradientPaint(0, groundY, GREEN_F, 0, H, new Color(0x1B5E20)));
                g2.fillRect(0, groundY, W, H - groundY);
                // Field stripes
                for (int i = 0; i < 7; i++) {
                    if (i % 2 == 0) {
                        g2.setColor(new Color(0x2E7D32, false));
                        g2.fillRect(i * W / 7, groundY, W / 7, H - groundY);
                    }
                }
                // Yard line at kicker
                g2.setColor(new Color(255, 255, 255, 60));
                g2.setStroke(new BasicStroke(2, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL,
                        0, new float[] { 10, 8 }, 0));
                g2.drawLine(0, H - 55, W, H - 55);

                // ── Goalpost ──────────────────────────────────────────────
                int postX = W / 2;
                int crossY = groundY - 140;
                int crossHalfW = 50;

                // Post shadow
                g2.setColor(new Color(0, 0, 0, 55));
                g2.setStroke(new BasicStroke(7));
                g2.drawLine(postX + 5, groundY + 5, postX + 5, crossY + 5);

                // Upright pole
                g2.setColor(new Color(0xFFD700));
                g2.setStroke(new BasicStroke(7, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.drawLine(postX, groundY, postX, crossY + 40);

                // Crossbar
                g2.drawLine(postX - crossHalfW, crossY, postX + crossHalfW, crossY);

                // Left upright arm
                g2.drawLine(postX - crossHalfW, crossY, postX - crossHalfW, crossY - 65);
                // Right upright arm
                g2.drawLine(postX + crossHalfW, crossY, postX + crossHalfW, crossY - 65);

                // Goalpost caps (small circles)
                g2.setColor(new Color(0xFFE066));
                g2.fillOval(postX - crossHalfW - 5, crossY - 70, 10, 10);
                g2.fillOval(postX + crossHalfW - 5, crossY - 70, 10, 10);

                // ── Aim guide ─────────────────────────────────────────────
                if (!ballFlight[0]) {
                    int aimX = postX + aimOffset[0];
                    g2.setColor(new Color(255, 255, 255, 80));
                    g2.setStroke(new BasicStroke(1.5f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_BEVEL,
                            0, new float[] { 8, 5 }, 0));
                    g2.drawLine(aimX, H - 38, aimX, crossY - 10);
                    // Chevron at top
                    g2.setColor(new Color(255, 90, 90, 200));
                    g2.setStroke(new BasicStroke(2.5f));
                    g2.drawLine(aimX - 8, crossY - 4, aimX, crossY - 14);
                    g2.drawLine(aimX + 8, crossY - 4, aimX, crossY - 14);
                    // whether aim is inside posts
                    boolean insidePosts = (aimX >= postX - crossHalfW && aimX <= postX + crossHalfW);
                    g2.setColor(insidePosts ? new Color(0x69FF69, false) : new Color(0xFF6B6B, false));
                    g2.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.drawOval(aimX - 6, crossY - 20, 12, 12);
                }

                // ── Flying ball ───────────────────────────────────────────
                if (ballFlight[0]) {
                    int bx = (int) ballX[0];
                    int by = (int) ballY[0];
                    // trail
                    g2.setColor(new Color(255, 200, 50, 60));
                    g2.fillOval(bx - 6, by + 4, 12, 8);
                    // shadow on field
                    double shadowFraction = Math.max(0, Math.min(1, (by - crossY) / (double) (groundY - crossY)));
                    int sAlpha = (int) (shadowFraction * 100);
                    g2.setColor(new Color(0, 0, 0, sAlpha));
                    g2.fillOval(postX - 10 + aimOffset[0] / 2, groundY - 8, 20, 8);
                    // ball body
                    g2.setColor(new Color(0x8B4513));
                    g2.fillOval(bx - 9, by - 12, 18, 24);
                    g2.setColor(new Color(0xA0522D));
                    g2.fillOval(bx - 7, by - 10, 14, 20);
                    // laces
                    g2.setColor(Color.WHITE);
                    g2.setStroke(new BasicStroke(1.5f));
                    g2.drawLine(bx, by - 9, bx, by + 9);
                    g2.drawLine(bx - 5, by - 3, bx + 5, by - 3);
                    g2.drawLine(bx - 5, by + 1, bx + 5, by + 1);
                    g2.drawLine(bx - 5, by + 5, bx + 5, by + 5);
                }

                // ── Ball on tee (idle) ────────────────────────────────────
                if (!ballFlight[0]) {
                    int bx = W / 2;
                    int by = H - 44;
                    // tee
                    g2.setColor(new Color(0xFFD700));
                    g2.setStroke(new BasicStroke(3, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                    g2.drawLine(bx - 4, by + 12, bx + 4, by + 12);
                    g2.drawLine(bx, by + 12, bx, by + 6);
                    // ball
                    g2.setColor(new Color(0x8B4513));
                    g2.fillOval(bx - 9, by - 10, 18, 22);
                    g2.setColor(new Color(0xA0522D));
                    g2.fillOval(bx - 7, by - 8, 14, 18);
                    g2.setColor(Color.WHITE);
                    g2.setStroke(new BasicStroke(1.5f));
                    g2.drawLine(bx, by - 7, bx, by + 8);
                    g2.drawLine(bx - 4, by, bx + 4, by);
                    g2.drawLine(bx - 4, by + 4, bx + 4, by + 4);
                }

                // ── Power bar ─────────────────────────────────────────────
                int barX = 18, barY = H - 60, barW = 22, barH = 120;
                g2.setColor(new Color(0, 0, 0, 160));
                g2.fillRoundRect(barX - 4, barY - 4, barW + 8, barH + 24, 8, 8);
                g2.setColor(new Color(0x222222));
                g2.fillRect(barX, barY, barW, barH);
                int fillH = (int) (barH * power[0] / 100.0);
                if (fillH > 0) {
                    Color c1 = power[0] > 70 ? new Color(0xF44336)
                            : power[0] > 40 ? new Color(0xFFC107) : new Color(0x4CAF50);
                    Color c2 = new Color(0x4CAF50);
                    g2.setPaint(new GradientPaint(barX, barY + barH - fillH, c1, barX, barY + barH, c2));
                    g2.fillRect(barX, barY + barH - fillH, barW, fillH);
                }
                // tick marks
                g2.setColor(new Color(255, 255, 255, 50));
                g2.setStroke(new BasicStroke(1));
                for (int t = 1; t < 5; t++)
                    g2.drawLine(barX, barY + barH - t * barH / 5, barX + barW, barY + barH - t * barH / 5);
                g2.setColor(SILVER);
                g2.setStroke(new BasicStroke(1.5f));
                g2.drawRect(barX, barY, barW, barH);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Arial", Font.BOLD, 9));
                g2.drawString("PWR", barX, barY - 6);
                g2.setFont(new Font("Arial", Font.BOLD, 10));
                g2.setColor(power[0] > 70 ? new Color(0xF44336)
                        : power[0] > 40 ? new Color(0xFFC107) : new Color(0x4CAF50));
                g2.drawString(power[0] + "%", barX - 1, barY + barH + 14);

                // ── Wind indicator ────────────────────────────────────────
                int wx = W - 110, wy = H - 50;
                g2.setColor(new Color(0, 0, 0, 160));
                g2.fillRoundRect(wx - 6, wy - 20, 102, 36, 10, 10);
                g2.setColor(wind[0] == 0 ? SILVER : wind[0] < 0 ? new Color(0x64B5F6) : new Color(0xEF9A9A));
                g2.setFont(new Font("Arial", Font.BOLD, 11));
                String ws = wind[0] == 0 ? "WIND: CALM"
                        : wind[0] < 0 ? "\u2190 WIND: " + Math.abs(wind[0]) : "WIND: " + wind[0] + " \u2192";
                g2.drawString(ws, wx, wy - 4);
                // wind bar
                if (wind[0] != 0) {
                    int wbW = 90, wbH = 6, wbX = wx, wbY = wy + 4;
                    g2.setColor(new Color(0x333333));
                    g2.fillRoundRect(wbX, wbY, wbW, wbH, 3, 3);
                    int wFill = (int) (Math.abs(wind[0]) / 5.0 * wbW / 2);
                    g2.setColor(wind[0] < 0 ? new Color(0x64B5F6) : new Color(0xEF9A9A));
                    if (wind[0] < 0)
                        g2.fillRoundRect(wbX + wbW / 2 - wFill, wbY, wFill, wbH, 3, 3);
                    else
                        g2.fillRoundRect(wbX + wbW / 2, wbY, wFill, wbH, 3, 3);
                    g2.setColor(SILVER);
                    g2.drawLine(wbX + wbW / 2, wbY - 2, wbX + wbW / 2, wbY + wbH + 2);
                }

                // ── Distance + difficulty badge ───────────────────────────
                g2.setColor(new Color(0, 0, 0, 160));
                g2.fillRoundRect(W / 2 - 65, H - 28, 130, 22, 8, 8);
                Color distColor = distYards[0] >= 50 ? new Color(0xF44336)
                        : distYards[0] >= 35 ? new Color(0xFFC107) : new Color(0x69FF69);
                g2.setColor(distColor);
                g2.setFont(new Font("Arial", Font.BOLD, 12));
                String ds = distYards[0] + "-yard attempt";
                FontMetrics dfm = g2.getFontMetrics();
                g2.drawString(ds, W / 2 - dfm.stringWidth(ds) / 2, H - 12);

                // ── Result message ────────────────────────────────────────
                if (!resultMsg[0].isEmpty()) {
                    g2.setFont(new Font("Arial", Font.BOLD, 30));
                    FontMetrics rfm = g2.getFontMetrics();
                    String rm = resultMsg[0];
                    int rx = W / 2 - rfm.stringWidth(rm) / 2;
                    int ry = H / 2 - 10;
                    g2.setColor(new Color(0, 0, 0, 170));
                    g2.fillRoundRect(rx - 16, ry - 36, rfm.stringWidth(rm) + 32, 52, 14, 14);
                    g2.setColor(resultCol[0]);
                    g2.drawString(rm, rx, ry);
                }

                // ── Scoreboard ────────────────────────────────────────────
                g2.setColor(new Color(0, 0, 0, 200));
                g2.fillRect(0, 0, W, 46);
                g2.setColor(RED);
                g2.fillRect(0, 0, W, 4);
                g2.fillRect(0, 42, W, 4);

                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Arial", Font.BOLD, 15));
                g2.drawString("🦅 FALCONS FIELD GOAL CHALLENGE", 10, 30);

                String sc = "Made: " + score[0] + "  Att: " + attempts[0] +
                        "  Streak: " + streak[0] + "  Best: " + bestStreak[0];
                g2.setFont(new Font("Arial", Font.PLAIN, 12));
                FontMetrics scfm = g2.getFontMetrics();
                g2.setColor(SILVER);
                g2.drawString(sc, W - scfm.stringWidth(sc) - 10, 29);

                g2.dispose();
            }
        };
        canvas.setBackground(Color.BLACK);
        canvas.setFocusable(true);
        canvas.setPreferredSize(new Dimension(700, 500));

        // ── Control bar ───────────────────────────────────────────────────
        JPanel controls = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 6));
        controls.setBackground(DARKER);
        controls.setBorder(BorderFactory.createMatteBorder(2, 0, 0, 0, RED));

        JLabel hint = new JLabel(
                "<html><span style='color:#A5ACAF;font-size:11px;'>" +
                        "Hold <b style='color:white'>[SPACE]</b> to charge · Release to kick &nbsp;|&nbsp; " +
                        "<b style='color:white'>[← →]</b> aim &nbsp;|&nbsp; " +
                        "<b style='color:white'>[R]</b> new game" +
                        "</span></html>");
        controls.add(hint);

        JButton kickBtn = styledBtn("⚡ KICK [SPACE]", RED, Color.WHITE);
        JButton resetBtn = styledBtn("🔄 NEW GAME", DARK, SILVER);
        JButton exitBtn = styledBtn("✖ EXIT", DARKER, SILVER);
        resetBtn.setBorder(BorderFactory.createLineBorder(RED, 1));
        exitBtn.setBorder(BorderFactory.createLineBorder(SILVER, 1));
        controls.add(kickBtn);
        controls.add(resetBtn);
        controls.add(exitBtn);

        dialog.setLayout(new BorderLayout());
        dialog.add(canvas, BorderLayout.CENTER);
        dialog.add(controls, BorderLayout.SOUTH);

        // ── Charge timer ──────────────────────────────────────────────────
        javax.swing.Timer chargeTimer = new javax.swing.Timer(28, null);
        chargeTimer.addActionListener(e -> {
            if (powerUp[0]) {
                power[0] = Math.min(100, power[0] + 3);
                if (power[0] >= 100)
                    powerUp[0] = false;
            } else {
                power[0] = Math.max(0, power[0] - 3);
                if (power[0] <= 0)
                    powerUp[0] = true;
            }
            canvas.repaint();
        });

        // ── Aim timer ────────────────────────────────────────────────────
        javax.swing.Timer aimTimer = new javax.swing.Timer(18, null);
        aimTimer.addActionListener(e -> {
            if (!ballFlight[0]) {
                if (aimLeft[0])
                    aimOffset[0] = Math.max(-42, aimOffset[0] - 2);
                if (aimRight[0])
                    aimOffset[0] = Math.min(42, aimOffset[0] + 2);
            }
            canvas.repaint();
        });
        aimTimer.start();

        // ── Launch logic ──────────────────────────────────────────────────
        // We keep a reference so we can stop the in-flight timer if needed
        final javax.swing.Timer[] flightTimerRef = { null };

        Runnable launchBall = () -> {
            if (ballFlight[0])
                return;
            chargeTimer.stop();
            charging[0] = false;
            ballFlight[0] = true;
            resultMsg[0] = "";
            attempts[0]++;

            int W = canvas.getWidth(), H = canvas.getHeight();
            double pw = power[0] / 100.0;
            double baseSpeed = 3.5 + pw * 8.0 + distYards[0] * 0.035;
            velX[0] = aimOffset[0] * 0.07 + wind[0] * 0.10;
            velY[0] = -(baseSpeed * 2.1);
            ballX[0] = W / 2.0;
            ballY[0] = H - 44.0;

            javax.swing.Timer ft = new javax.swing.Timer(15, null);
            flightTimerRef[0] = ft;
            ft.addActionListener(ae -> {
                ballX[0] += velX[0];
                ballY[0] += velY[0];
                velY[0] += 0.30;

                int gW = canvas.getWidth(), gH = canvas.getHeight();
                int gPostX = gW / 2;
                int gCrossY = gH * 2 / 3 - 140;
                int gPostL = gPostX - 50;
                int gPostR = gPostX + 50;

                // Detect crossing crossbar height
                if (ballY[0] <= gCrossY + 8 && ballY[0] >= gCrossY - 22 && velY[0] < 0) {
                    boolean inLine = ballX[0] >= gPostL && ballX[0] <= gPostR;
                    boolean enoughP = power[0] >= Math.max(10, distYards[0] - 8);

                    if (!enoughP) {
                        resultMsg[0] = "\u274C NO GOOD \u2014 Short!";
                        resultCol[0] = new Color(0xFF6B6B);
                        streak[0] = 0;
                        distYards[0] = Math.max(20, distYards[0] - 5);
                    } else if (inLine) {
                        resultMsg[0] = "\u2705 IT'S GOOD!  \uD83E\uDD85";
                        resultCol[0] = new Color(0x69FF69);
                        score[0]++;
                        streak[0]++;
                        if (streak[0] > bestStreak[0])
                            bestStreak[0] = streak[0];
                        distYards[0] = Math.min(60, distYards[0] + 5);
                    } else {
                        boolean left = ballX[0] < gPostL;
                        resultMsg[0] = left ? "\u274C WIDE LEFT!" : "\u274C WIDE RIGHT!";
                        resultCol[0] = new Color(0xFF6B6B);
                        streak[0] = 0;
                        distYards[0] = Math.max(20, distYards[0] - 5);
                    }
                    finishKick(ballFlight, aimOffset, power, powerUp, resetWind, ft, canvas);
                    return;
                }
                // Off-screen
                if (ballY[0] < -60 || ballX[0] < -60 || ballX[0] > gW + 60) {
                    resultMsg[0] = "\u274C OUT OF BOUNDS!";
                    resultCol[0] = new Color(0xFF6B6B);
                    streak[0] = 0;
                    distYards[0] = Math.max(20, distYards[0] - 5);
                    finishKick(ballFlight, aimOffset, power, powerUp, resetWind, ft, canvas);
                }
                canvas.repaint();
            });
            ft.start();
        };

        // ── New game ──────────────────────────────────────────────────────
        Runnable newGame = () -> {
            if (flightTimerRef[0] != null)
                flightTimerRef[0].stop();
            score[0] = attempts[0] = streak[0] = bestStreak[0] = 0;
            distYards[0] = 20;
            aimOffset[0] = 0;
            power[0] = 50;
            powerUp[0] = true;
            ballFlight[0] = false;
            resultMsg[0] = "";
            chargeTimer.stop();
            charging[0] = false;
            resetWind.run();
            canvas.repaint();
        };

        // ── Key bindings ──────────────────────────────────────────────────
        canvas.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                int k = e.getKeyCode();
                if (k == KeyEvent.VK_LEFT)
                    aimLeft[0] = true;
                if (k == KeyEvent.VK_RIGHT)
                    aimRight[0] = true;
                if (k == KeyEvent.VK_R)
                    newGame.run();
                if (k == KeyEvent.VK_SPACE && !charging[0] && !ballFlight[0]) {
                    charging[0] = true;
                    power[0] = 0;
                    powerUp[0] = true;
                    chargeTimer.start();
                }
            }

            @Override
            public void keyReleased(KeyEvent e) {
                int k = e.getKeyCode();
                if (k == KeyEvent.VK_LEFT)
                    aimLeft[0] = false;
                if (k == KeyEvent.VK_RIGHT)
                    aimRight[0] = false;
                if (k == KeyEvent.VK_SPACE && charging[0])
                    launchBall.run();
            }
        });

        // Button actions
        kickBtn.addActionListener(e -> {
            canvas.requestFocusInWindow();
            if (!ballFlight[0] && !charging[0]) {
                charging[0] = true;
                power[0] = 0;
                powerUp[0] = true;
                chargeTimer.start();
                javax.swing.Timer auto = new javax.swing.Timer(1100, ae2 -> {
                    if (charging[0])
                        launchBall.run();
                });
                auto.setRepeats(false);
                auto.start();
            }
        });
        resetBtn.addActionListener(e -> {
            canvas.requestFocusInWindow();
            newGame.run();
        });
        exitBtn.addActionListener(e -> dialog.dispose());
        dialog.addWindowListener(new WindowAdapter() {
            @Override
            public void windowOpened(WindowEvent e) {
                canvas.requestFocusInWindow();
            }

            @Override
            public void windowClosed(WindowEvent e) {
                aimTimer.stop();
                chargeTimer.stop();
            }
        });

        dialog.setVisible(true);
        aimTimer.stop();
        chargeTimer.stop();
    }

    /** Shared clean-up after each kick resolves. */
    private static void finishKick(boolean[] ballFlight, int[] aimOffset, int[] power,
            boolean[] powerUp, Runnable resetWind,
            javax.swing.Timer flightTimer, JPanel canvas) {
        flightTimer.stop();
        ballFlight[0] = false;
        aimOffset[0] = 0;
        power[0] = 50;
        powerUp[0] = true;
        resetWind.run();
        // small delay so player can read result before it fades
        javax.swing.Timer delay = new javax.swing.Timer(1400, ae -> {
            canvas.repaint();
        });
        delay.setRepeats(false);
        delay.start();
    }

    /** Factory for styled game buttons. */
    private static JButton styledBtn(String text, Color bg, Color fg) {
        JButton b = new JButton(text);
        b.setBackground(bg);
        b.setForeground(fg);
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setFocusPainted(false);
        b.setBorder(BorderFactory.createEmptyBorder(6, 14, 6, 14));
        b.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return b;
    }

    // =====================================================================
    // GAMES SUBMENU
    // =====================================================================
    private static void showGamesMenu() {
        String[] gameOptions = {
                "Select a game...",
                "RB Juke Game",
                "Field Goal Kick",
                "Football Game 🏈",
                "Back to Main Menu"
        };

        String choice = (String) JOptionPane.showInputDialog(
                null,
                "<html><body style='width:430px;background-color:#000000;color:#FFFFFF;"
                        + "text-align:center;font-family:Arial,sans-serif;'>"
                        + "<div style='background-color:#A71930;padding:15px;margin-bottom:15px;'>"
                        + "<h1 style='color:#FFFFFF;margin:5px;'>FALCONS GAMES</h1>"
                        + "<h3 style='color:#FFFFFF;margin:5px;'>Choose a game to play</h3>"
                        + "</div>"
                        + "<div style='background-color:#1a1a1a;padding:12px;margin-bottom:12px;"
                        + "border-left:4px solid #A71930;text-align:left;'>"
                        + "<p style='color:#FFF;margin:4px;font-size:13px;'>"
                        + "<b>RB Juke Game</b> - Pick a Falcons RB, face 5 defensive<br>"
                        + "scenarios and choose your moves to gain yards.<br><br>"
                        + "<b>Field Goal Kick</b> - Aim, charge your power and<br>"
                        + "split the uprights in this interactive kicking game!<br><br>"
                        + "<b>Football Game \uD83C\uDFC8</b> - Drive for a touchdown on offense<br>"
                        + "or shut down the opponent on defense!</p>"
                        + "</div>"
                        + "<p style='color:#FFFFFF;font-size:13px;'>Select a game from the dropdown:</p>"
                        + "</body></html>",
                "Falcons Games",
                JOptionPane.QUESTION_MESSAGE, null, gameOptions, gameOptions[0]);

        if (choice == null || choice.equals("Back to Main Menu")
                || choice.equals("Select a game..."))
            return;

        if (choice.equals("RB Juke Game"))
            playRBJukeGame();
        if (choice.equals("Field Goal Kick"))
            playFieldGoalGame();
        if (choice.equals("Football Game 🏈"))
            FalconsFootballGame.launch();
    }

    // =====================================================================
    // GAME STATE FLAG
    // =====================================================================
    private static volatile boolean gameExitRequested = false;

    // =====================================================================
    // RunningBack data class
    // =====================================================================
    static class RunningBack {
        String name, number, college, height, weight, experience;
        int speed, power, agility, stamina;

        RunningBack(String num, String nm, String ht, String wt,
                String exp, String col) {
            number = num.trim();
            name = nm.trim();
            height = ht.trim();
            weight = wt.trim();
            experience = exp.trim();
            college = col.trim();
            int w = 200;
            try {
                w = Integer.parseInt(weight);
            } catch (Exception ignored) {
            }
            int yr = 1;
            try {
                yr = experience.equals("R") ? 1
                        : Integer.parseInt(experience);
            } catch (Exception ignored) {
            }
            agility = Math.max(1, Math.min(10, 12 - (w - 190) / 8));
            speed = Math.max(1, Math.min(10, 11 - (w - 190) / 10));
            power = Math.max(1, Math.min(10, 3 + (w - 190) / 12));
            stamina = Math.max(1, Math.min(10, 4 + yr));
            if (name.contains("Robinson")) {
                speed = Math.min(10, speed + 2);
                agility = Math.min(10, agility + 2);
            }
            if (name.contains("Allgeier"))
                power = Math.min(10, power + 2);
            if (name.contains("Carter"))
                speed = Math.min(10, speed + 1);
        }

        String statBar(int val) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < 10; i++)
                sb.append(i < val ? "\u2588" : "\u2591");
            return sb.toString();
        }

        String statsHtml() {
            return "<table style='color:#FFF;font-size:13px;width:100%;'>"
                    + "<tr><td><b style='color:#A5ACAF;'>Speed  </b></td>"
                    + "<td style='font-family:monospace;color:#A71930;'>"
                    + statBar(speed) + "</td><td> " + speed + "/10</td></tr>"
                    + "<tr><td><b style='color:#A5ACAF;'>Agility</b></td>"
                    + "<td style='font-family:monospace;color:#A71930;'>"
                    + statBar(agility) + "</td><td> " + agility + "/10</td></tr>"
                    + "<tr><td><b style='color:#A5ACAF;'>Power  </b></td>"
                    + "<td style='font-family:monospace;color:#A71930;'>"
                    + statBar(power) + "</td><td> " + power + "/10</td></tr>"
                    + "<tr><td><b style='color:#A5ACAF;'>Stamina</b></td>"
                    + "<td style='font-family:monospace;color:#A71930;'>"
                    + statBar(stamina) + "</td><td> " + stamina + "/10</td></tr>"
                    + "</table>";
        }
    }

    // =====================================================================
    // Scenario data class
    // =====================================================================
    static class Scenario {
        String situation;
        String[] moves, successText, failText;
        int[] successChance;
        String statModifier;
        int yardsOnSuccess, yardsOnFail;

        Scenario(String sit, String[] mv, int[] sc,
                String[] succ, String[] fail,
                String mod, int ys, int yf) {
            situation = sit;
            moves = mv;
            successChance = sc;
            successText = succ;
            failText = fail;
            statModifier = mod;
            yardsOnSuccess = ys;
            yardsOnFail = yf;
        }
    }

    // =====================================================================
    // Load RBs from CSV
    // =====================================================================
    private static List<RunningBack> loadRBsFromCSV() {
        String csvPath = "atlanta_falcons_2026_roster.csv";
        String[] paths = {
                csvPath,
                "uploads/" + csvPath,
                System.getProperty("user.dir") + "/" + csvPath,
                System.getProperty("user.dir") + "/uploads/" + csvPath,
                "/mnt/user-data/uploads/" + csvPath
        };
        List<RunningBack> rbs = new ArrayList<>();
        for (String p : paths) {
            File f = new File(p);
            if (!f.exists())
                continue;
            try (BufferedReader br = new BufferedReader(new FileReader(f))) {
                String line;
                boolean first = true;
                while ((line = br.readLine()) != null) {
                    if (first) {
                        first = false;
                        continue;
                    }
                    String[] col = line.split(",", -1);
                    if (col.length >= 8 && col[2].trim().equals("RB"))
                        rbs.add(new RunningBack(col[0], col[1], col[3],
                                col[4], col[6], col[7]));
                }
                break;
            } catch (IOException ignored) {
            }
        }
        if (rbs.isEmpty()) {
            rbs.add(new RunningBack("7", "Bijan Robinson",
                    "5-11", "215", "3", "Texas"));
            rbs.add(new RunningBack("25", "Tyler Allgeier",
                    "5-10", "225", "4", "BYU"));
            rbs.add(new RunningBack("38", "Nathan Carter",
                    "5-10", "202", "R", "Michigan State"));
            rbs.add(new RunningBack("26", "Carlos Washington Jr.",
                    "5-11", "210", "1", "SE Louisiana"));
        }
        return rbs;
    }

    // =====================================================================
    // Build scenarios
    // =====================================================================
    private static List<Scenario> buildScenarios() {
        List<Scenario> L = new ArrayList<>();
        L.add(new Scenario(
                "A linebacker is charging straight at you through the hole!",
                new String[] { "Juke Left", "Juke Right", "Truck It", "Cut Back", "Slide Under" },
                new int[] { 65, 65, 55, 60, 50 },
                new String[] { "Silky left juke - he grabs air! You burst through!",
                        "Sharp cut right - linebacker dives and misses!",
                        "BOOM - you run right through him!",
                        "Smart cut back - huge open lane appears!",
                        "Low slide and spin - he flies over you!" },
                new String[] { "He mirrors your juke and wraps up hard!",
                        "You slip but he drags you down!",
                        "Too much power - he stops you cold!",
                        "He reads the cut and meets you in the gap!",
                        "He dips low with you and pulls you down!" },
                "agility", 8, 2));
        L.add(new Scenario(
                "Two safeties converging - gap closing FAST!",
                new String[] { "Sprint Straight", "Juke Left", "Juke Right", "Spin Move", "Dive Forward" },
                new int[] { 60, 55, 55, 65, 45 },
                new String[] { "Pure speed - you split the gap!",
                        "Beauty juke left - one safety crashes into the other!",
                        "Nasty step right - they collide!",
                        "360 spin - both safeties grab nothing but air!",
                        "Dive forward - you squeeze through!" },
                new String[] { "Both safeties wrap you up!",
                        "One safety mirrors you and makes the stop!",
                        "They time it and sandwich you!",
                        "Spin too slow - they both grab on!",
                        "You're short - they pile on top!" },
                "speed", 10, 1));
        L.add(new Scenario(
                "Massive DT plugging the hole - it's a wall!",
                new String[] { "Power Through", "Cut Outside", "Jump Over", "Spin Around", "Juke Left" },
                new int[] { 55, 70, 40, 60, 65 },
                new String[] { "Incredible power - you drive him back 3 yards!",
                        "Lightning cut outside - DT can't change direction!",
                        "MASSIVE leap - you hurdle the 320-lb wall!",
                        "Slick spin - he grabs nothing but your jersey!",
                        "Sharp juke - he lunges and you're gone!" },
                new String[] { "He's a brick wall - stuffed at the line!",
                        "He extends his arm and trips you!",
                        "Too heavy - he catches your leg mid-air!",
                        "He wraps both arms and crushes the spin!",
                        "He anticipates and sheds you!" },
                "power", 6, -1));
        L.add(new Scenario(
                "Corner blitz off the edge - blazing fast!",
                new String[] { "Sprint Outside", "Cut Inside", "Stiff Arm", "Juke Right", "Hurdle" },
                new int[] { 60, 65, 55, 70, 50 },
                new String[] { "Out-run him to the edge - nobody catches you!",
                        "Brilliant inside cut - he blazes past harmlessly!",
                        "STIFF ARM - he gets launched backward!",
                        "Ridiculous right juke - he tackles the grass!",
                        "You leap his dive attempt!" },
                new String[] { "His speed matches yours - ankle tackle!",
                        "He adjusts and grabs your waist!",
                        "He ducks the stiff arm!",
                        "He expected it - wraps your leg!",
                        "He gets a hand on your ankle mid-air!" },
                "agility", 9, 1));
        L.add(new Scenario(
                "Three defenders in the secondary - last line!",
                new String[] { "Juke Left", "Juke Right", "Change Pace", "Spin Move", "Truck It" },
                new int[] { 50, 50, 65, 60, 45 },
                new String[] { "Perfect juke - one down, two scrambling!",
                        "Silky right cut - you slip between all three!",
                        "Change of pace - they all overrun you!",
                        "Full 360 - two defenders crash into each other!",
                        "Monster run - one down, others shocked!" },
                new String[] { "Three defenders = too many - gang tackled!",
                        "Numbers game gets you!",
                        "One defender stays disciplined!",
                        "Too many arms reaching - spin stopped!",
                        "All three drag you to the turf!" },
                "agility", 12, 0));
        L.add(new Scenario(
                "One-on-one with the last defender - open field!",
                new String[] { "Juke Left", "Juke Right", "Stiff Arm", "Sprint Past", "Spin Move" },
                new int[] { 65, 65, 60, 70, 60 },
                new String[] { "Perfect juke - he dives, you score!",
                        "Filthy right cut - TOUCHDOWN!",
                        "BOOM stiff arm - TOUCHDOWN!",
                        "Pure speed - nobody catches you!",
                        "Silky spin - you score!" },
                new String[] { "He mirrors the juke - ankle tackle!",
                        "He times it perfectly!",
                        "He ducks the arm and tackles!",
                        "He angles you to the sideline!",
                        "He anticipates and dives at your legs!" },
                "speed", 15, 2));
        L.add(new Scenario(
                "Defender closing in from the blind side!",
                new String[] { "Sense and Cut", "Accelerate", "Brace for Hit", "Spin Away", "Stiff Arm" },
                new int[] { 55, 65, 50, 60, 55 },
                new String[] { "You sense him - cut at the last second!",
                        "You hit the jets before he closes!",
                        "Big brace - take the hit and fight for yards!",
                        "Blind spin lands perfectly - he whiffs!",
                        "Arm out - you launch him away!" },
                new String[] { "Blindsided - fumble scare!",
                        "He's too fast - catches you from behind!",
                        "Hit taken - he wraps your legs!",
                        "Spin the wrong way - right into him!",
                        "Can't find him - dives at your legs!" },
                "stamina", 7, 1));
        L.add(new Scenario(
                "REDZONE - 5 yards out, defense packed tight!",
                new String[] { "Dive Over", "Power Sneak", "Juke Left", "Juke Right", "Spin and Reach" },
                new int[] { 55, 60, 50, 50, 55 },
                new String[] { "LEAP OVER THE PILE - TOUCHDOWN!",
                        "Power drive - you punch it in! TOUCHDOWN!",
                        "Juke left in tight quarters - TOUCHDOWN!",
                        "Quick juke right - TOUCHDOWN!",
                        "Spin and reach the ball over - TOUCHDOWN!" },
                new String[] { "Stuffed at the 1-yard line!",
                        "Held up at the goal line!",
                        "No room to juke - stopped!",
                        "Defenders crash the right gap!",
                        "Ball knocked away!" },
                "power", 5, 0));
        L.add(new Scenario(
                "Open field - safety is the last man!",
                new String[] { "Speed Burst", "Juke Left", "Juke Right", "Stiff Arm", "Cut and Go" },
                new int[] { 70, 65, 65, 60, 60 },
                new String[] { "Untouched speed burst - nobody catches you!",
                        "Perfect juke - safety dives into turf!",
                        "Safety goes the wrong way - gone!",
                        "STIFF ARM - safety launched, you're in!",
                        "Cut back and gone - safety overran!" },
                new String[] { "Safety gets the angle!",
                        "Safety anticipates and dives at your feet!",
                        "Safety mirrors the cut!",
                        "Too far for stiff arm - tackles low!",
                        "Safety reads the cut!" },
                "speed", 20, 3));
        L.add(new Scenario(
                "4th quarter exhaustion - legs heavy, big play needed!",
                new String[] { "Dig Deep", "Smart Cut", "Short Burst", "Fight for Yards", "Quick Spin" },
                new int[] { 50, 65, 55, 60, 50 },
                new String[] { "Heart of a champion - you gut it out!",
                        "IQ play - read and cut into daylight!",
                        "One last burst - surprising the defense!",
                        "Refuse to go down - drag 3 defenders!",
                        "Still spinning - defense can't believe it!" },
                new String[] { "Legs give out - hit the turf hard!",
                        "Smart but no gas - stopped short!",
                        "Burst fizzles - defenders swarm!",
                        "Brave but outnumbered!",
                        "Spin too slow - wrapped up tight!" },
                "stamina", 6, 1));
        return L;
    }

    // =====================================================================
    // Game dialog factory (X button = confirm close whole program)
    // =====================================================================
    private static JDialog makeGameDialog(String title, int w, int h) {
        JDialog d = new JDialog((Frame) null, title, true);
        d.setSize(w, h);
        d.setLocationRelativeTo(null);
        d.setResizable(false);
        d.setDefaultCloseOperation(JDialog.DO_NOTHING_ON_CLOSE);
        d.addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                int c = JOptionPane.showConfirmDialog(d,
                        "<html><body style='width:280px;background:#000;color:#FFF;"
                                + "text-align:center;font-family:Arial,sans-serif;'>"
                                + "<div style='background:#A71930;padding:10px;margin-bottom:10px;'>"
                                + "<b style='font-size:14px;'>EXIT PROGRAM?</b></div>"
                                + "<p>Close the Atlanta Falcons program?</p>"
                                + "</body></html>",
                        "Close Program",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);
                if (c == JOptionPane.YES_OPTION)
                    System.exit(0);
            }
        });
        return d;
    }

    // =====================================================================
    // Styled exit-to-menu button
    // =====================================================================
    private static JButton makeExitToMenuBtn(String label, JDialog owner) {
        JButton btn = new JButton(label);
        btn.setBackground(new Color(0x333333));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Arial", Font.BOLD, 12));
        btn.setBorder(BorderFactory.createLineBorder(new Color(0x666666), 1));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(new Color(0x555555));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(new Color(0x333333));
            }
        });
        btn.addActionListener(e -> {
            gameExitRequested = true;
            owner.dispose();
        });
        return btn;
    }

    // =====================================================================
    // Field position bar e.g. [|....O....+..........|]
    // =====================================================================
    private static String buildFieldBar(int yardLine) {
        int pos = Math.max(0, Math.min(19, yardLine / 5));
        StringBuilder bar = new StringBuilder("[");
        for (int i = 0; i < 20; i++) {
            if (i == pos)
                bar.append("O");
            else if (i == 0 || i == 19)
                bar.append("|");
            else if (i == 10)
                bar.append("+");
            else
                bar.append(".");
        }
        bar.append("]");
        return bar.toString();
    }

    // =====================================================================
    // RB JUKE GAME
    // =====================================================================
    private static void playRBJukeGame() {
        gameExitRequested = false;
        List<RunningBack> rbs = loadRBsFromCSV();

        // ── Step 1: Pick your RB ─────────────────────────────────────
        JDialog pickDlg = makeGameDialog("RB Juke Game - Choose Your Runner", 520, 470);
        pickDlg.getContentPane().setBackground(Color.BLACK);
        pickDlg.setLayout(new BorderLayout());

        JPanel pickHdr = new JPanel();
        pickHdr.setBackground(new Color(0xA71930));
        pickHdr.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        JLabel pickTtl = new JLabel(
                "<html><center><b style='font-size:17px;'>RB JUKE GAME</b><br>"
                        + "<span style='font-size:12px;'>Atlanta Falcons Ball Carrier Simulator"
                        + "</span></center></html>",
                SwingConstants.CENTER);
        pickTtl.setForeground(Color.WHITE);
        pickTtl.setFont(new Font("Arial", Font.BOLD, 14));
        pickHdr.add(pickTtl);
        pickDlg.add(pickHdr, BorderLayout.NORTH);

        JPanel pickCtr = new JPanel();
        pickCtr.setBackground(Color.BLACK);
        pickCtr.setLayout(new BoxLayout(pickCtr, BoxLayout.Y_AXIS));
        pickCtr.setBorder(BorderFactory.createEmptyBorder(12, 20, 8, 20));

        JLabel howTo = new JLabel(
                "<html><div style='width:440px;background:#1a1a1a;padding:10px;"
                        + "border-left:4px solid #A71930;color:#A5ACAF;font-size:12px;'>"
                        + "<b style='color:#FFF;'>HOW TO PLAY:</b><br>"
                        + "Pick a Falcons RB and face 5 defensive scenarios per drive.<br>"
                        + "Each RB has unique Speed / Agility / Power / Stamina stats<br>"
                        + "that affect your success chance. Gain as many yards as you can!<br>"
                        + "<b style='color:#A71930;'>50+ yds = Big Play &nbsp;|&nbsp; 80+ yds = Legendary!</b>"
                        + "</div></html>");
        howTo.setAlignmentX(Component.CENTER_ALIGNMENT);
        pickCtr.add(howTo);
        pickCtr.add(Box.createVerticalStrut(12));

        JLabel chooseLabel = new JLabel("Choose your running back:");
        chooseLabel.setForeground(Color.WHITE);
        chooseLabel.setFont(new Font("Arial", Font.BOLD, 13));
        chooseLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        pickCtr.add(chooseLabel);
        pickCtr.add(Box.createVerticalStrut(8));

        final RunningBack[] selRB = { null };
        JPanel rbPanel = new JPanel(new GridLayout(rbs.size(), 1, 0, 6));
        rbPanel.setBackground(Color.BLACK);
        rbPanel.setMaximumSize(new Dimension(440, 200));
        for (RunningBack rb : rbs) {
            String exp = rb.experience.equals("R") ? "Rookie" : rb.experience + " yrs";
            JButton btn = new JButton(
                    "#" + rb.number + "  " + rb.name
                            + "   |   " + rb.college + "   |   " + exp);
            btn.setBackground(new Color(0x1a1a1a));
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Arial", Font.BOLD, 13));
            btn.setBorder(BorderFactory.createLineBorder(new Color(0xA71930), 1));
            btn.setFocusPainted(false);
            btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            btn.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    btn.setBackground(new Color(0xA71930));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    btn.setBackground(new Color(0x1a1a1a));
                }
            });
            btn.addActionListener(e -> {
                selRB[0] = rb;
                pickDlg.dispose();
            });
            rbPanel.add(btn);
        }
        pickCtr.add(rbPanel);
        pickDlg.add(pickCtr, BorderLayout.CENTER);

        JPanel pickFoot = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        pickFoot.setBackground(Color.BLACK);
        pickFoot.add(makeExitToMenuBtn("Exit to Main Menu", pickDlg));
        pickDlg.add(pickFoot, BorderLayout.SOUTH);
        pickDlg.setVisible(true);

        if (selRB[0] == null || gameExitRequested)
            return;
        RunningBack player = selRB[0];

        // ── Step 2: Player card ──────────────────────────────────────
        JDialog cardDlg = makeGameDialog("Player Card - " + player.name, 480, 390);
        cardDlg.getContentPane().setBackground(Color.BLACK);
        cardDlg.setLayout(new BorderLayout());

        JPanel cardHdr = new JPanel();
        cardHdr.setBackground(new Color(0xA71930));
        cardHdr.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel cardTtl = new JLabel("YOUR RUNNER", SwingConstants.CENTER);
        cardTtl.setForeground(Color.WHITE);
        cardTtl.setFont(new Font("Arial", Font.BOLD, 18));
        cardHdr.add(cardTtl);
        cardDlg.add(cardHdr, BorderLayout.NORTH);

        String expText = player.experience.equals("R") ? "Rookie"
                : player.experience + " yrs";
        JLabel cardBody = new JLabel(
                "<html><body style='width:410px;font-family:Arial,sans-serif;'>"
                        + "<div style='background:#1a1a1a;padding:15px;border:2px solid #A71930;margin:10px;'>"
                        + "<h2 style='color:#A71930;margin:0 0 5px 0;'>#" + player.number
                        + "  " + player.name + "</h2>"
                        + "<table style='color:#A5ACAF;font-size:13px;width:100%;margin-bottom:10px;'>"
                        + "<tr><td><b>Height:</b> " + player.height + "</td>"
                        + "<td><b>Weight:</b> " + player.weight + " lbs</td></tr>"
                        + "<tr><td><b>College:</b> " + player.college + "</td>"
                        + "<td><b>Exp:</b> " + expText + "</td></tr>"
                        + "</table>"
                        + "<hr style='border:1px solid #A71930;margin:8px 0;'>"
                        + "<b style='color:#A71930;'>PLAYER STATS:</b><br><br>"
                        + player.statsHtml()
                        + "</div></body></html>");
        cardDlg.add(cardBody, BorderLayout.CENTER);

        JPanel cardFoot = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        cardFoot.setBackground(Color.BLACK);
        final boolean[] startGame = { false };
        JButton startBtn = new JButton("Start Drive  >");
        startBtn.setBackground(new Color(0xA71930));
        startBtn.setForeground(Color.WHITE);
        startBtn.setFont(new Font("Arial", Font.BOLD, 13));
        startBtn.setBorder(BorderFactory.createEmptyBorder(8, 20, 8, 20));
        startBtn.setFocusPainted(false);
        startBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        startBtn.addActionListener(e -> {
            startGame[0] = true;
            cardDlg.dispose();
        });
        cardFoot.add(startBtn);
        cardFoot.add(makeExitToMenuBtn("Exit to Main Menu", cardDlg));
        cardDlg.add(cardFoot, BorderLayout.SOUTH);
        cardDlg.setVisible(true);
        if (!startGame[0] || gameExitRequested)
            return;

        // ── Step 3: 5 plays ──────────────────────────────────────────
        List<Scenario> allScens = buildScenarios();
        Collections.shuffle(allScens);
        List<Scenario> drive = allScens.subList(0, Math.min(5, allScens.size()));

        int totalYards = 0, successCount = 0, playNum = 1;
        java.util.Random rng = new java.util.Random();
        StringBuilder driveLog = new StringBuilder();

        for (Scenario sc : drive) {
            if (gameExitRequested)
                return;

            int fieldPos = Math.min(99, 20 + totalYards);

            JDialog playDlg = makeGameDialog("Play " + playNum + " of 5", 560, 440);
            playDlg.getContentPane().setBackground(Color.BLACK);
            playDlg.setLayout(new BorderLayout());

            JPanel playHdr = new JPanel();
            playHdr.setBackground(new Color(0xA71930));
            playHdr.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
            JLabel playTtl = new JLabel(
                    "PLAY " + playNum + " OF 5   |   #"
                            + player.number + " " + player.name,
                    SwingConstants.CENTER);
            playTtl.setForeground(Color.WHITE);
            playTtl.setFont(new Font("Arial", Font.BOLD, 14));
            playHdr.add(playTtl);
            playDlg.add(playHdr, BorderLayout.NORTH);

            JPanel playCtr = new JPanel();
            playCtr.setBackground(Color.BLACK);
            playCtr.setLayout(new BoxLayout(playCtr, BoxLayout.Y_AXIS));
            playCtr.setBorder(BorderFactory.createEmptyBorder(10, 15, 5, 15));

            JLabel fieldLbl = new JLabel(
                    "<html><div style='width:490px;background:#1a1a1a;padding:8px;"
                            + "border:2px solid #A71930;text-align:center;'>"
                            + "<span style='color:#A5ACAF;font-size:11px;'>FIELD POSITION</span><br>"
                            + "<span style='font-family:monospace;color:#4CAF50;font-size:13px;'>"
                            + buildFieldBar(fieldPos) + "</span><br>"
                            + "<span style='color:#FFF;font-size:12px;'>Yard Line: " + fieldPos
                            + "  |  Total Yards: <b style='color:#A71930;'>"
                            + totalYards + "</b></span>"
                            + "</div></html>");
            fieldLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
            playCtr.add(fieldLbl);
            playCtr.add(Box.createVerticalStrut(8));

            JLabel sitLbl = new JLabel(
                    "<html><div style='width:490px;background:#1a1a1a;padding:10px;"
                            + "border-left:4px solid #A71930;'>"
                            + "<b style='color:#FFF;font-size:13px;'>"
                            + sc.situation + "</b>"
                            + "</div></html>");
            sitLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
            playCtr.add(sitLbl);
            playCtr.add(Box.createVerticalStrut(8));

            JLabel moveLbl = new JLabel("What do you do? Choose your move:");
            moveLbl.setForeground(new Color(0xA5ACAF));
            moveLbl.setFont(new Font("Arial", Font.PLAIN, 12));
            moveLbl.setAlignmentX(Component.CENTER_ALIGNMENT);
            playCtr.add(moveLbl);
            playCtr.add(Box.createVerticalStrut(6));

            JPanel moveGrid = new JPanel(new GridLayout(0, 2, 8, 6));
            moveGrid.setBackground(Color.BLACK);
            moveGrid.setMaximumSize(new Dimension(490, 160));
            final int[] chosen = { -1 };
            for (int mi = 0; mi < sc.moves.length; mi++) {
                final int idx = mi;
                JButton mb = new JButton(sc.moves[mi]);
                mb.setBackground(new Color(0x1a1a1a));
                mb.setForeground(Color.WHITE);
                mb.setFont(new Font("Arial", Font.BOLD, 12));
                mb.setBorder(BorderFactory.createLineBorder(
                        new Color(0xA71930), 1));
                mb.setFocusPainted(false);
                mb.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                mb.addMouseListener(new MouseAdapter() {
                    @Override
                    public void mouseEntered(MouseEvent e) {
                        mb.setBackground(new Color(0xA71930));
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {
                        mb.setBackground(new Color(0x1a1a1a));
                    }
                });
                mb.addActionListener(e -> {
                    chosen[0] = idx;
                    playDlg.dispose();
                });
                moveGrid.add(mb);
            }
            playCtr.add(moveGrid);
            playDlg.add(playCtr, BorderLayout.CENTER);

            JPanel playFoot = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 6));
            playFoot.setBackground(Color.BLACK);
            playFoot.add(makeExitToMenuBtn("Exit to Main Menu", playDlg));
            playDlg.add(playFoot, BorderLayout.SOUTH);
            playDlg.setVisible(true);

            if (gameExitRequested || chosen[0] < 0)
                return;

            int mc = chosen[0];
            int base = sc.successChance[mc];
            int boost = 0;
            switch (sc.statModifier) {
                case "speed" -> boost = (player.speed - 5) * 3;
                case "agility" -> boost = (player.agility - 5) * 3;
                case "power" -> boost = (player.power - 5) * 3;
                case "stamina" -> boost = (player.stamina - 5) * 3;
            }
            int chance = Math.max(10, Math.min(95, base + boost));
            boolean success = rng.nextInt(100) < chance;

            int yg;
            String rt, bgCol, bdCol;
            if (success) {
                successCount++;
                yg = sc.yardsOnSuccess + rng.nextInt(4);
                rt = sc.successText[mc];
                bgCol = "#1a4a1a";
                bdCol = "#4CAF50";
            } else {
                yg = Math.max(0, sc.yardsOnFail + rng.nextInt(2));
                rt = sc.failText[mc];
                bgCol = "#4a1a1a";
                bdCol = "#FF4444";
            }
            totalYards += yg;
            driveLog.append("Play ").append(playNum).append(": ")
                    .append(sc.moves[mc]).append(" - ")
                    .append(success ? "SUCCESS" : "STOPPED")
                    .append(" (").append(yg).append(" yds)<br>");

            JDialog resDlg = makeGameDialog(
                    "Play " + playNum + " Result", 500, 310);
            resDlg.getContentPane().setBackground(Color.BLACK);
            resDlg.setLayout(new BorderLayout());
            JLabel resBody = new JLabel(
                    "<html><body style='width:440px;font-family:Arial,sans-serif;'>"
                            + "<div style='background:" + bgCol + ";padding:12px;text-align:center;"
                            + "margin:10px 10px 8px 10px;border:2px solid " + bdCol + ";'>"
                            + "<b style='color:" + bdCol + ";font-size:17px;'>"
                            + (success ? "SUCCESS  +" + yg + " YARDS!"
                                    : "STOPPED  " + yg + " yards")
                            + "</b></div>"
                            + "<div style='background:#1a1a1a;padding:10px;"
                            + "margin:0 10px 8px 10px;border-left:4px solid " + bdCol + ";'>"
                            + "<span style='color:#FFF;font-size:13px;'>" + rt + "</span></div>"
                            + "<div style='background:#1a1a1a;padding:8px;"
                            + "margin:0 10px;text-align:center;'>"
                            + "<table style='width:100%;color:#FFF;font-size:13px;'><tr>"
                            + "<td><b style='color:#A5ACAF;'>Move</b><br>"
                            + "<span style='color:#A71930;'>" + sc.moves[mc] + "</span></td>"
                            + "<td><b style='color:#A5ACAF;'>Chance</b><br>" + chance + "%</td>"
                            + "<td><b style='color:#A5ACAF;'>Play Yds</b><br>"
                            + "<span style='color:#A71930;'>" + yg + "</span></td>"
                            + "<td><b style='color:#A5ACAF;'>Total Yds</b><br>"
                            + "<span style='color:#A71930;font-size:16px;font-weight:bold;'>"
                            + totalYards + "</span></td>"
                            + "</tr></table></div>"
                            + "</body></html>");
            resDlg.add(resBody, BorderLayout.CENTER);

            JPanel resFoot = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
            resFoot.setBackground(Color.BLACK);
            JButton nextBtn = new JButton(
                    playNum < 5 ? "Next Play  >" : "See Results  >");
            nextBtn.setBackground(new Color(0xA71930));
            nextBtn.setForeground(Color.WHITE);
            nextBtn.setFont(new Font("Arial", Font.BOLD, 13));
            nextBtn.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
            nextBtn.setFocusPainted(false);
            nextBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            nextBtn.addActionListener(e -> resDlg.dispose());
            resFoot.add(nextBtn);
            resFoot.add(makeExitToMenuBtn("Exit to Main Menu", resDlg));
            resDlg.add(resFoot, BorderLayout.SOUTH);
            resDlg.setVisible(true);
            if (gameExitRequested)
                return;
            playNum++;
        }

        // ── Step 4: Summary ──────────────────────────────────────────
        String rating, rColor;
        if (totalYards >= 80) {
            rating = "LEGENDARY RUN!";
            rColor = "#FFD700";
        } else if (totalYards >= 60) {
            rating = "OUTSTANDING!";
            rColor = "#FFD700";
        } else if (totalYards >= 40) {
            rating = "BIG PLAY!";
            rColor = "#4CAF50";
        } else if (totalYards >= 25) {
            rating = "SOLID DRIVE";
            rColor = "#A5ACAF";
        } else if (totalYards >= 10) {
            rating = "KEEP FIGHTING";
            rColor = "#A5ACAF";
        } else {
            rating = "TOUGH DAY";
            rColor = "#FF4444";
        }

        JDialog summDlg = makeGameDialog("Drive Complete!", 540, 500);
        summDlg.getContentPane().setBackground(Color.BLACK);
        summDlg.setLayout(new BorderLayout());

        JPanel summHdr = new JPanel();
        summHdr.setBackground(new Color(0xA71930));
        summHdr.setBorder(BorderFactory.createEmptyBorder(12, 10, 12, 10));
        JLabel summTtl = new JLabel("DRIVE COMPLETE!", SwingConstants.CENTER);
        summTtl.setForeground(Color.WHITE);
        summTtl.setFont(new Font("Arial", Font.BOLD, 18));
        summHdr.add(summTtl);
        summDlg.add(summHdr, BorderLayout.NORTH);

        JLabel summBody = new JLabel(
                "<html><body style='width:470px;font-family:Arial,sans-serif;'>"
                        + "<div style='background:#1a1a1a;padding:15px;border:2px solid #A71930;"
                        + "margin:10px 10px 8px 10px;text-align:center;'>"
                        + "<span style='color:#A5ACAF;font-size:13px;'>#" + player.number
                        + " " + player.name + "</span><br>"
                        + "<span style='font-size:40px;font-weight:bold;color:#A71930;'>"
                        + totalYards + " YDS</span><br>"
                        + "<span style='font-size:18px;color:" + rColor
                        + ";font-weight:bold;'>" + rating + "</span>"
                        + "</div>"
                        + "<div style='background:#1a1a1a;padding:8px;"
                        + "margin:0 10px 8px 10px;text-align:center;'>"
                        + "<table style='width:100%;color:#FFF;font-size:14px;'><tr>"
                        + "<td style='padding:8px;background:#0d0d0d;'>"
                        + "<b style='color:#A5ACAF;'>Plays</b><br>5</td>"
                        + "<td style='padding:8px;background:#0d0d0d;'>"
                        + "<b style='color:#A5ACAF;'>Success</b><br>"
                        + "<span style='color:#4CAF50;'>" + successCount + "</span></td>"
                        + "<td style='padding:8px;background:#0d0d0d;'>"
                        + "<b style='color:#A5ACAF;'>Stopped</b><br>"
                        + "<span style='color:#FF4444;'>" + (5 - successCount) + "</span></td>"
                        + "<td style='padding:8px;background:#0d0d0d;'>"
                        + "<b style='color:#A5ACAF;'>Total Yds</b><br>"
                        + "<span style='color:#A71930;font-weight:bold;'>"
                        + totalYards + "</span></td>"
                        + "</tr></table></div>"
                        + "<div style='background:#0d0d0d;padding:10px;"
                        + "margin:0 10px 8px 10px;border-left:4px solid #A71930;'>"
                        + "<b style='color:#A71930;'>DRIVE LOG:</b><br>"
                        + "<span style='color:#A5ACAF;font-size:12px;line-height:1.8;'>"
                        + driveLog + "</span>"
                        + "</div>"
                        + "</body></html>");
        summDlg.add(summBody, BorderLayout.CENTER);

        JPanel summFoot = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 8));
        summFoot.setBackground(Color.BLACK);
        JButton againBtn = new JButton("Play Again");
        againBtn.setBackground(new Color(0xA71930));
        againBtn.setForeground(Color.WHITE);
        againBtn.setFont(new Font("Arial", Font.BOLD, 13));
        againBtn.setBorder(BorderFactory.createEmptyBorder(8, 18, 8, 18));
        againBtn.setFocusPainted(false);
        againBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        againBtn.addActionListener(e -> {
            summDlg.dispose();
            playRBJukeGame();
        });
        summFoot.add(againBtn);
        summFoot.add(makeExitToMenuBtn("Back to Main Menu", summDlg));
        summDlg.add(summFoot, BorderLayout.SOUTH);
        summDlg.setVisible(true);
    }

    private static void showQuizExitMessage(int score, int questionsAnswered) {
        JOptionPane.showMessageDialog(null,
                "<html><body style='width: 400px; background-color: #000000; color: #FFFFFF; text-align: center;'>" +
                        "<div style='background-color: #A71930; padding: 10px; margin-bottom: 10px;'>" +
                        "<h3 style='color: #FFFFFF; margin: 5px;'>Quiz Exited</h3>" +
                        "</div>" +
                        "<p style='color: #FFFFFF; font-size: 14px;'>" +
                        "You answered " + questionsAnswered + " out of 10 questions.<br>" +
                        "Your score: " + score + " / " + questionsAnswered + "</p>" +
                        "<p style='color: #A5ACAF; margin-top: 15px;'>Come back anytime to try again!</p>" +
                        "<div style='margin-top: 10px; padding: 8px; background-color: #A71930;'>" +
                        "<b style='color: #FFFFFF;'>RISE UP! 🦅</b>" +
                        "</div>" +
                        "</body></html>",
                "Thanks for Playing",
                JOptionPane.INFORMATION_MESSAGE);
    }

}

// ══════════════════════════════════════════════════════════════════════════════
// FALCONS FOOTBALL GAME
// ══════════════════════════════════════════════════════════════════════════════
class FalconsFootballGame {

    static final java.awt.Color RED = new java.awt.Color(0xA7, 0x19, 0x30);
    static final java.awt.Color BLACK = new java.awt.Color(0x0D, 0x0D, 0x0D);
    static final java.awt.Color DARK = new java.awt.Color(0x1A, 0x1A, 0x1A);
    static final java.awt.Color WHITE = java.awt.Color.WHITE;
    static final java.awt.Color SILVER = new java.awt.Color(0xA5, 0xAC, 0xAF);

    // Columns: name, number, position, speed, power, awareness, catching, coverage
    static final String[][] PLAYERS = {
            { "Kirk Cousins", "18", "QB", "55", "60", "88", "0", "0" },
            { "Easton Stick", "12", "QB", "65", "55", "75", "0", "0" },
            { "Bijan Robinson", "7", "RB", "92", "85", "82", "80", "0" },
            { "Tyler Allgeier", "25", "RB", "82", "80", "72", "72", "0" },
            { "Nate Carter", "38", "RB", "88", "72", "65", "68", "0" },
            { "Drake London", "5", "WR", "84", "80", "85", "91", "0" },
            { "Darnell Mooney", "1", "WR", "91", "65", "80", "87", "0" },
            { "Malik Heath", "18", "WR", "85", "70", "76", "82", "0" },
            { "Deven Thompkins", "13", "WR", "95", "55", "72", "85", "0" },
            { "Dylan Drummond", "81", "WR", "86", "60", "68", "78", "0" },
            { "David Sills", "87", "WR", "80", "68", "74", "82", "0" },
            { "Casey Washington", "82", "WR", "83", "62", "70", "79", "0" },
            { "Kyle Pitts", "8", "TE", "80", "82", "84", "90", "0" },
            { "Feleipe Franks", "84", "TE", "72", "85", "75", "84", "0" },
            { "Teagan Quitoriano", "85", "TE", "70", "83", "72", "80", "0" },
            { "Charlie Woerner", "89", "TE", "68", "78", "70", "76", "0" },
            { "Jake Matthews", "70", "OT", "55", "92", "88", "0", "0" },
            { "Chris Lindstrom", "63", "OG", "52", "90", "86", "0", "0" },
            { "Matthew Bergeron", "65", "OG", "55", "88", "82", "0", "0" },
            { "Ryan Neuzil", "64", "C", "50", "86", "80", "0", "0" },
            { "Jack Nelson", "69", "OT", "54", "87", "75", "0", "0" },
            { "Leonard Floyd", "56", "DE", "80", "85", "84", "0", "82" },
            { "Jalon Walker", "11", "DE", "88", "82", "78", "0", "80" },
            { "Khalid Kareem", "92", "DE", "76", "88", "82", "0", "84" },
            { "Kentavius Street", "93", "DE", "74", "90", "80", "0", "82" },
            { "Brandon Dorlus", "54", "DE", "72", "86", "74", "0", "76" },
            { "James Pearce Jr.", "27", "DE", "90", "80", "72", "0", "78" },
            { "David Onyemata", "90", "DT", "60", "92", "82", "0", "80" },
            { "Ruke Orhorhoro", "98", "DT", "62", "90", "80", "0", "79" },
            { "LaCale London", "94", "DT", "58", "88", "76", "0", "76" },
            { "JD Bertrand", "40", "LB", "78", "82", "80", "0", "82" },
            { "Kaden Elliss", "55", "LB", "74", "84", "82", "0", "80" },
            { "Arnold Ebiketie", "17", "LB", "80", "80", "78", "0", "82" },
            { "Divine Deablo", "0", "LB", "80", "78", "80", "0", "84" },
            { "Josh Woods", "42", "LB", "76", "80", "78", "0", "80" },
            { "Ronnie Harrison", "36", "LB", "78", "78", "82", "0", "84" },
            { "A.J. Terrell", "24", "CB", "90", "72", "86", "0", "92" },
            { "Dee Alford", "20", "CB", "86", "68", "80", "0", "84" },
            { "Natrone Brooks", "35", "CB", "84", "65", "76", "0", "80" },
            { "Cobee Bryant", "37", "CB", "88", "65", "74", "0", "82" },
            { "C.J. Henderson", "39", "CB", "86", "70", "82", "0", "88" },
            { "Mike Ford", "28", "CB", "84", "68", "78", "0", "80" },
            { "Jessie Bates III", "3", "FS", "84", "74", "90", "0", "90" },
            { "Jammie Robinson", "35", "SAF", "86", "72", "84", "0", "86" },
            { "Xavier Watts", "31", "SAF", "82", "74", "80", "0", "84" },
            { "Zane Gonzalez", "45", "K", "60", "70", "80", "0", "0" },
            { "Bradley Pinion", "13", "P", "58", "65", "75", "0", "0" },
            { "Liam McCullough", "49", "LS", "55", "70", "72", "0", "0" },
    };

    static final int SPD = 3, PWR = 4, AWR = 5, CAT = 6, COV = 7;
    static java.util.Random RNG = new java.util.Random();

    static void launch() {
        String[] modes = { "Offense — Drive for a Touchdown", "Defense — Stop the Offense" };
        String mode = (String) javax.swing.JOptionPane.showInputDialog(
                null,
                "<html><body style='width:380px;background:#0D0D0D;color:#FFF;text-align:center;font-family:Arial;'>" +
                        "<div style='background:#A71930;padding:14px;margin-bottom:12px;'>" +
                        "<h2 style='color:#FFF;margin:4px;'>🏈 FALCONS FOOTBALL GAME</h2>" +
                        "<p style='color:#FFF;font-size:12px;margin:2px;'>100-Yard Drive Simulator</p></div>" +
                        "<p style='color:#FFF;font-size:14px;'>Choose your role:</p>" +
                        "</body></html>",
                "Falcons Football Game",
                javax.swing.JOptionPane.QUESTION_MESSAGE,
                null, modes, modes[0]);
        if (mode == null)
            return;
        if (mode.startsWith("Offense"))
            playOffense();
        else
            playDefense();
    }

    static void playOffense() {
        int yard = 0, down = 1, toGo = 10, plays = 0;
        StringBuilder log = new StringBuilder();

        String[][] qbs = filterByPos("QB");
        String[] qbNames = new String[qbs.length];
        for (int i = 0; i < qbs.length; i++)
            qbNames[i] = qbs[i][0] + "  (#" + qbs[i][1] + ")  AWR:" + qbs[i][AWR];
        String qbPick = (String) javax.swing.JOptionPane.showInputDialog(
                null, hdr("Choose Your QB — Offense"),
                "Select QB", javax.swing.JOptionPane.QUESTION_MESSAGE, null, qbNames, qbNames[0]);
        if (qbPick == null)
            return;
        String[] qb = qbs[indexOf(qbNames, qbPick)];

        while (yard < 100) {
            String[] playOptions = {
                    "Pass — Short (5-12 yds)",
                    "Pass — Deep (15-35 yds)",
                    "Run — Inside",
                    "Run — Outside (Sweep)"
            };
            String playPick = (String) javax.swing.JOptionPane.showInputDialog(null,
                    "<html><body style='width:440px;background:#0D0D0D;color:#FFF;font-family:Arial;'>" +
                            "<div style='background:#A71930;padding:10px;text-align:center;margin-bottom:8px;'>" +
                            "<b style='font-size:16px;color:#FFF;'>🏈 OFFENSE — DRIVE FOR TD</b></div>" +
                            "<pre style='color:#7EC87E;font-size:11px;font-family:monospace;background:#0a200a;padding:6px;border:1px solid #228B22;border-radius:4px;'>"
                            + field(yard) + "</pre>" +
                            "<table style='width:100%;color:#FFF;font-size:13px;border-collapse:collapse;'>" +
                            "<tr style='background:#1A1A1A;'><td style='padding:4px 8px;'><b style='color:#A71930;'>Down &amp; Distance:</b></td><td style='padding:4px;'><b>"
                            + ord(down) + " &amp; " + toGo + "</b></td></tr>" +
                            "<tr><td style='padding:4px 8px;'><b style='color:#A71930;'>Ball on:</b></td><td style='padding:4px;'>Own "
                            + yard + " yard line</td></tr>" +
                            "<tr style='background:#1A1A1A;'><td style='padding:4px 8px;'><b style='color:#A71930;'>QB:</b></td><td style='padding:4px;'>"
                            + qb[0] + " #" + qb[1] + " | AWR:" + qb[AWR] + " SPD:" + qb[SPD] + "</td></tr>" +
                            "</table>" +
                            "<div style='margin:8px 0;padding:6px;background:#111;border-left:3px solid #A71930;font-size:11px;color:#A5ACAF;'>"
                            + lastLines(log.toString(), 3) + "</div>" +
                            "<p style='color:#FFF;font-size:13px;'>📋 Call a play:</p>" +
                            "</body></html>",
                    ord(down) + " & " + toGo, javax.swing.JOptionPane.QUESTION_MESSAGE,
                    null, playOptions, playOptions[0]);
            if (playPick == null)
                return;

            String[][] skillPool = playPick.startsWith("Pass") ? filterByPos("WR", "TE") : filterByPos("RB");
            String role = playPick.startsWith("Pass") ? "Target Receiver" : "Ball Carrier";
            String[] skillNames = new String[skillPool.length];
            for (int i = 0; i < skillPool.length; i++) {
                String[] p = skillPool[i];
                skillNames[i] = p[0] + " (" + p[2] + " #" + p[1] + ")  SPD:" + p[SPD] + " CAT:" + p[CAT];
            }
            String skillPick = (String) javax.swing.JOptionPane.showInputDialog(
                    null, hdr("Choose " + role),
                    role, javax.swing.JOptionPane.QUESTION_MESSAGE, null, skillNames, skillNames[0]);
            if (skillPick == null)
                return;
            String[] skill = skillPool[indexOf(skillNames, skillPick)];

            int[] res = simOff(playPick, qb, skill);
            int gain = res[0];
            boolean to = res[1] == 1, sack = res[2] == 1;
            plays++;

            String desc;
            if (to) {
                desc = "TURNOVER! " + qb[0] + " — ball lost!";
                log.append("\n").append(ord(down)).append("&").append(toGo).append(": ").append(desc);
                javax.swing.JOptionPane.showMessageDialog(null,
                        result("💔 TURNOVER!", desc + "\nThe defense takes the ball. Drive ended.", false), "Turnover!",
                        javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            } else if (sack) {
                gain = -(3 + RNG.nextInt(8));
                desc = "SACK! " + qb[0] + " goes down for " + Math.abs(gain) + " yds.";
            } else if (playPick.startsWith("Pass")) {
                desc = qb[0] + " finds " + skill[0] + " for " + gain + " yards.";
            } else {
                desc = skill[0] + " rushes for " + gain + " yards.";
            }
            yard = Math.max(0, yard + gain);
            toGo = Math.max(0, toGo - gain);
            log.append("\n").append(ord(down)).append("&").append((toGo + gain)).append(": ").append(desc);

            if (yard >= 100) {
                javax.swing.JOptionPane.showMessageDialog(null,
                        result("🎉 TOUCHDOWN! RISE UP! 🦅",
                                skill[0] + " punches it in!\n\nQB: " + qb[0] + "\nPlays: " + plays + "\n\nRISE UP! 🦅",
                                true),
                        "TOUCHDOWN!", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            if (toGo <= 0) {
                down = 1;
                toGo = Math.min(10, 100 - yard);
                javax.swing.JOptionPane.showMessageDialog(null,
                        result("✅ FIRST DOWN!", desc + "\n\nNew set of downs! Ball on own " + yard + " yd line.", true),
                        "First Down!", javax.swing.JOptionPane.INFORMATION_MESSAGE);
            } else {
                down++;
                if (down > 4) {
                    javax.swing.JOptionPane.showMessageDialog(null,
                            result("😔 TURNOVER ON DOWNS",
                                    "Failed to convert on 4th down.\nDrive ended at own " + yard
                                            + " yd line.\nTotal plays: " + plays,
                                    false),
                            "Downs", javax.swing.JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        }
    }

    static void playDefense() {
        int yard = 20, down = 1, toGo = 10, plays = 0;
        StringBuilder log = new StringBuilder();

        String[][] defs = filterByPos("CB", "LB", "DE", "FS", "SAF", "DT");
        String[] defNames = new String[defs.length];
        for (int i = 0; i < defs.length; i++) {
            String[] p = defs[i];
            defNames[i] = p[0] + " (" + p[2] + " #" + p[1] + ")  COV:" + p[COV] + " SPD:" + p[SPD] + " PWR:" + p[PWR];
        }
        String defPick = (String) javax.swing.JOptionPane.showInputDialog(
                null, hdr("Choose Your Defensive Player"),
                "Select Defender", javax.swing.JOptionPane.QUESTION_MESSAGE, null, defNames, defNames[0]);
        if (defPick == null)
            return;
        String[] def = defs[indexOf(defNames, defPick)];

        while (yard < 100) {
            String[] defPlays = {
                    "Blitz — Rush the QB",
                    "Zone Cover — Drop into zone",
                    "Man Coverage — Shadow receiver",
                    "Spy — Watch for scramble"
            };
            String defCall = (String) javax.swing.JOptionPane.showInputDialog(null,
                    "<html><body style='width:440px;background:#0D0D0D;color:#FFF;font-family:Arial;'>" +
                            "<div style='background:#1A3A6A;padding:10px;text-align:center;margin-bottom:8px;'>" +
                            "<b style='font-size:16px;color:#FFF;'>🛡️ DEFENSE — STOP THE OFFENSE</b></div>" +
                            "<pre style='color:#7EC87E;font-size:11px;font-family:monospace;background:#0a200a;padding:6px;border:1px solid #228B22;border-radius:4px;'>"
                            + field(yard) + "</pre>" +
                            "<table style='width:100%;color:#FFF;font-size:13px;border-collapse:collapse;'>" +
                            "<tr style='background:#1A1A1A;'><td style='padding:4px 8px;'><b style='color:#6AADFF;'>Down &amp; Distance:</b></td><td style='padding:4px;'><b>"
                            + ord(down) + " &amp; " + toGo + "</b></td></tr>" +
                            "<tr><td style='padding:4px 8px;'><b style='color:#6AADFF;'>Ball on:</b></td><td style='padding:4px;'>Opp "
                            + yard + " yard line</td></tr>" +
                            "<tr style='background:#1A1A1A;'><td style='padding:4px 8px;'><b style='color:#6AADFF;'>Your Player:</b></td><td style='padding:4px;'>"
                            + def[0] + " #" + def[1] + " | COV:" + def[COV] + " SPD:" + def[SPD] + " PWR:" + def[PWR]
                            + "</td></tr>" +
                            "</table>" +
                            "<div style='margin:8px 0;padding:6px;background:#111;border-left:3px solid #1A3A6A;font-size:11px;color:#A5ACAF;'>"
                            + lastLines(log.toString(), 3) + "</div>" +
                            "<p style='color:#FFF;font-size:13px;'>🛡️ Choose your defensive call:</p>" +
                            "</body></html>",
                    ord(down) + " & " + toGo, javax.swing.JOptionPane.QUESTION_MESSAGE,
                    null, defPlays, defPlays[0]);
            if (defCall == null)
                return;

            int[] res = simDef(defCall, def);
            int gain = res[0];
            boolean to = res[1] == 1, sack = res[2] == 1, inc = res[3] == 1;
            plays++;

            String desc;
            if (to) {
                desc = "INTERCEPTION / FUMBLE by " + def[0] + "! Falcons ball!";
                log.append("\n").append(ord(down)).append("&").append(toGo).append(": ").append(desc);
                javax.swing.JOptionPane.showMessageDialog(null,
                        result("🦅 TURNOVER! RISE UP!", desc + "\n\nYou forced a turnover — Falcons take over!", true),
                        "Turnover!", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                return;
            } else if (sack) {
                gain = -(3 + RNG.nextInt(8));
                desc = "SACK by " + def[0] + "! Loss of " + Math.abs(gain) + " yards!";
            } else if (inc) {
                gain = 0;
                desc = "Incomplete pass! " + def[0] + " breaks it up!";
            } else if (gain <= 2) {
                desc = def[0] + " makes the stop! Gain of only " + gain + " yds.";
            } else {
                desc = "Offense gains " + gain + " yards.";
            }
            yard = Math.max(0, yard + gain);
            toGo = Math.max(0, toGo - gain);
            log.append("\n").append(ord(down)).append("&").append((toGo + gain)).append(": ").append(desc);

            if (yard >= 100) {
                javax.swing.JOptionPane.showMessageDialog(null,
                        result("😔 TOUCHDOWN ALLOWED",
                                "The offense scored.\nYour player: " + def[0] + "\nTotal plays: " + plays
                                        + "\n\nBetter luck next drive.",
                                false),
                        "TD Allowed", javax.swing.JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (toGo <= 0) {
                down = 1;
                toGo = Math.min(10, 100 - yard);
                javax.swing.JOptionPane.showMessageDialog(null,
                        result("📣 Offense First Down", desc + "\n\nOffense moves to opp " + yard + " yd line.", false),
                        "First Down", javax.swing.JOptionPane.WARNING_MESSAGE);
            } else {
                down++;
                if (down > 4) {
                    javax.swing.JOptionPane.showMessageDialog(null,
                            result("🦅 STOP ON DOWNS! RISE UP!",
                                    "Offense failed to convert!\nYou held them at opp " + yard
                                            + " yd line!\nTotal plays: " + plays,
                                    true),
                            "Defensive Stop!", javax.swing.JOptionPane.INFORMATION_MESSAGE);
                    return;
                }
            }
        }
    }

    // returns [gain, turnover, sack]
    static int[] simOff(String play, String[] qb, String[] skill) {
        int qbAwr = Integer.parseInt(qb[AWR]), qbSpd = Integer.parseInt(qb[SPD]);
        int sklSpd = Integer.parseInt(skill[SPD]), sklCat = Integer.parseInt(skill[CAT]),
                sklPwr = Integer.parseInt(skill[PWR]);
        if (play.contains("Deep") && RNG.nextInt(100) < 12)
            return new int[] { 0, 0, 1 };
        if (play.contains("Short") && RNG.nextInt(100) < 6)
            return new int[] { 0, 0, 1 };
        int toChance = play.contains("Deep") ? 8 : play.contains("Short") ? 4 : 3;
        if (RNG.nextInt(100) < toChance)
            return new int[] { 0, 1, 0 };
        int gain;
        if (play.contains("Short"))
            gain = 4 + RNG.nextInt(9) + (qbAwr + sklCat) / 26;
        else if (play.contains("Deep"))
            gain = 10 + RNG.nextInt(26) + (sklSpd + sklCat) / 22;
        else if (play.contains("Inside"))
            gain = RNG.nextInt(9) + (sklPwr + sklSpd) / 24;
        else
            gain = RNG.nextInt(14) + (sklSpd * 2) / 24;
        return new int[] { Math.max(-1, gain - 2), 0, 0 };
    }

    // returns [gain, turnover, sack, incomplete]
    static int[] simDef(String call, String[] def) {
        int cov = Integer.parseInt(def[COV]), spd = Integer.parseInt(def[SPD]);
        int pwr = Integer.parseInt(def[PWR]), awr = Integer.parseInt(def[AWR]);
        if (RNG.nextInt(100) < (call.contains("Man") ? cov / 15 : call.contains("Zone") ? cov / 18 : 3))
            return new int[] { 0, 1, 0, 0 };
        if (call.contains("Blitz") && RNG.nextInt(100) < 20 + (pwr + spd) / 10)
            return new int[] { 0, 0, 1, 0 };
        int incThresh = call.contains("Man") ? 20 + cov / 10
                : call.contains("Zone") ? 15 + cov / 12 : call.contains("Spy") ? 12 + awr / 14 : 8;
        if (RNG.nextInt(100) < incThresh)
            return new int[] { 0, 0, 0, 1 };
        int base = call.contains("Blitz") ? 8 + RNG.nextInt(14)
                : call.contains("Man") ? 3 + RNG.nextInt(10)
                        : call.contains("Zone") ? 4 + RNG.nextInt(12) : 5 + RNG.nextInt(10);
        return new int[] { Math.max(0, base - (cov + spd) / 25), 0, 0, 0 };
    }

    static String field(int yard) {
        // 51 chars = 0..100, each char = ~2 yards
        StringBuilder sb = new StringBuilder();
        sb.append("EZ|");
        int ballPos = yard / 2;
        for (int i = 0; i < 50; i++) {
            if (i == ballPos)
                sb.append("O"); // ball
            else if (i % 10 == 0)
                sb.append("|");
            else if (i % 5 == 0)
                sb.append(":");
            else
                sb.append(".");
        }
        sb.append("|EZ\n");
        sb.append("0   10   20   30   40   50   60   70   80   90  100");
        return sb.toString();
    }

    @SuppressWarnings("CollectionsToArray")
    static String[][] filterByPos(String... positions) {
        java.util.Set<String> set = new java.util.HashSet<>(java.util.Arrays.asList(positions));
        java.util.List<String[]> out = new java.util.ArrayList<>();
        for (String[] p : PLAYERS)
            if (set.contains(p[2]))
                out.add(p);
        return out.toArray(new String[0][]);
    }

    static int indexOf(String[] arr, String val) {
        for (int i = 0; i < arr.length; i++)
            if (arr[i].equals(val))
                return i;
        return 0;
    }

    static String ord(int n) {
        return n == 1 ? "1st" : n == 2 ? "2nd" : n == 3 ? "3rd" : n + "th";
    }

    static String lastLines(String s, int n) {
        if (s.isEmpty())
            return "— No plays yet —";
        String[] lines = s.split("\n");
        StringBuilder sb = new StringBuilder();
        for (int i = Math.max(0, lines.length - n); i < lines.length; i++)
            if (!lines[i].isEmpty())
                sb.append(lines[i]).append("<br>");
        return sb.length() == 0 ? "—" : sb.toString();
    }

    static String hdr(String t) {
        return "<html><body style='width:380px;background:#0D0D0D;color:#FFF;text-align:center;font-family:Arial;'>" +
                "<div style='background:#A71930;padding:12px;margin-bottom:10px;'>" +
                "<h3 style='color:#FFF;margin:4px;'>🏈 " + t + "</h3></div></body></html>";
    }

    static String result(String heading, String body, boolean win) {
        String bg = win ? "#0D3B0D" : "#3B0D0D";
        String bd = win ? "#5DBB63" : "#FF6B6B";
        return "<html><body style='width:400px;background:#0D0D0D;color:#FFF;font-family:Arial;text-align:center;'>" +
                "<div style='background:" + bg + ";padding:14px;margin-bottom:10px;border:2px solid " + bd
                + ";border-radius:4px;'>" +
                "<h2 style='color:#FFF;margin:4px;'>" + heading + "</h2></div>" +
                "<p style='color:#FFF;white-space:pre-line;font-size:13px;padding:8px;'>" + body + "</p>" +
                "</body></html>";
    }
}
