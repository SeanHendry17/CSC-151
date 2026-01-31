import javax.swing.JOptionPane;

public class JavaCode_GroupProject_01_HendrySean {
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
                        "✓ Interactive 20-Question Quiz</p>" +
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
                    "Take a Quiz! 🎯",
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
                break;
            }

            // Skip if user didn't change selection
            if (choice.equals("Select an option...")) {
                continue;
            }

            // Handle selection
            if (choice.equals("Team History")) {
                showTeamHistory();
            } else if (choice.equals("Ownership & Front Office")) {
                showOwnershipAndFrontOffice();
            } else if (choice.equals("Business & Partnerships")) {
                showBusinessInfo();
            } else if (choice.equals("Stadium & Branding")) {
                showStadiumAndBranding();
            } else if (choice.equals("Championships & Achievements")) {
                showChampionships();
            } else if (choice.equals("Notable Players")) {
                showNotablePlayers();
            } else if (choice.equals("Current Team Info")) {
                showCurrentTeam();
            } else if (choice.equals("Take a Quiz! 🎯")) {
                takeQuiz();
            } else if (choice.equals("Exit")) {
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
        String business = "BUSINESS & PARTNERSHIPS\n\n" +
                "═══════════════════════════════════════\n" +
                "AMB SPORTS & ENTERTAINMENT\n" +
                "═══════════════════════════════════════\n" +
                "Parent company that operates:\n" +
                "• Atlanta Falcons (NFL)\n" +
                "• Atlanta United FC (MLS)\n" +
                "• Mercedes-Benz Stadium\n" +
                "• PGA TOUR Superstore\n" +
                "• Mountain Sky Guest Ranch\n\n" +
                "═══════════════════════════════════════\n" +
                "MAJOR PARTNERSHIPS & SPONSORS\n" +
                "═══════════════════════════════════════\n" +
                "Stadium Naming Rights:\n" +
                "• Mercedes-Benz (long-term partnership)\n\n" +
                "Jersey Sponsors:\n" +
                "• Worldpay (jersey patch sponsor)\n\n" +
                "Official Partners:\n" +
                "• Coca-Cola (Atlanta-based,\n" +
                "  founding partner)\n" +
                "• The Home Depot\n" +
                "  (Arthur Blank connection)\n" +
                "• Delta Air Lines (Atlanta-based)\n" +
                "• Chick-fil-A (Georgia-based)\n" +
                "• IBM\n" +
                "• Anheuser-Busch\n" +
                "• Pepsi (beverage partner at stadium)\n\n" +
                "═══════════════════════════════════════\n" +
                "INNOVATIVE BUSINESS PRACTICES\n" +
                "═══════════════════════════════════════\n" +
                "• Fan-First Pricing:\n" +
                "  Street-level concession prices\n" +
                "  (Example: $2 hot dogs, $2 sodas)\n" +
                "• Technology Integration:\n" +
                "  Cashless payments, mobile ticketing\n" +
                "• Community Investment:\n" +
                "  Arthur Blank Family Foundation\n" +
                "• Sustainability:\n" +
                "  LEED Platinum certified stadium\n\n" +
                "ECONOMIC IMPACT:\n" +
                "• Mercedes-Benz Stadium hosts\n" +
                "  100+ events annually\n" +
                "• Generates significant revenue for\n" +
                "  Atlanta economy\n" +
                "• Major employer in Atlanta metro area";

        JOptionPane.showMessageDialog(null, business,
                "Business & Partnerships", JOptionPane.INFORMATION_MESSAGE);
    }

    private static void showStadiumAndBranding() {
        String combined = "<html><body style='width: 600px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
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
        if (choice.equals("Quarterbacks (QB)")) {
            showQuarterbacks();
        } else if (choice.equals("Running Backs (RB)")) {
            showRunningBacks();
        } else if (choice.equals("Wide Receivers & Tight Ends")) {
            showReceiversAndTightEnds();
        } else if (choice.equals("Offensive Line")) {
            showOffensiveLine();
        } else if (choice.equals("Defensive Line & Linebackers")) {
            showDefensiveLineLB();
        } else if (choice.equals("Defensive Backs (CB/S)")) {
            showDefensiveBacks();
        } else if (choice.equals("Hall of Fame Overview")) {
            showHallOfFamers();
        }
    }

    private static void showQuarterbacks() {
        String qbs = "<html><body style='width: 600px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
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
        String rbs = "<html><body style='width: 600px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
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
        String wrs = "<html><body style='width: 600px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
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
        String ol = "<html><body style='width: 600px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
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
        String def = "<html><body style='width: 600px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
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
        String dbs = "<html><body style='width: 600px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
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
        String hof = "<html><body style='width: 600px; background-color: #000000; color: #FFFFFF; font-family: Arial, sans-serif;'>"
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
                "════════════════════════════════\n" +
                        "QUIZ COMPLETE!\n" +
                        "════════════════════════════════\n\n" +
                        "Your Score: " + score + " / " + totalQuestions + "\n" +
                        "Percentage: " + String.format("%.1f", percentage) + "%\n" +
                        "Grade: " + grade + "\n\n" +
                        message + "\n\n" +
                        "Rise Up! 🦅",
                "Quiz Results",
                JOptionPane.INFORMATION_MESSAGE);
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