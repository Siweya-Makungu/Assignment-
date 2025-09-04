package com.mycompany.series;

import java.util.ArrayList;
import java.util.Scanner;

public class Series {
    private ArrayList<SeriesModel> seriesList = new ArrayList<>();
    private Scanner scanner = new Scanner(System.in);

    // 1. Capture Series
    public void CaptureSeries() {
        System.out.print("Enter the series id: ");
        String id = scanner.nextLine();

        // ✅ Check for duplicate ID
        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.println("A series with this ID already exists. Please use a unique ID.");
                return;
            }
        }

        System.out.print("Enter the series name: ");
        String name = scanner.nextLine();

        String age;
        while (true) {
            System.out.print("Enter the series age restriction (2-18): ");
            age = scanner.nextLine();
            try {
                int ageNum = Integer.parseInt(age);
                if (ageNum >= 2 && ageNum <= 18) {
                    break;
                } else {
                    System.out.println("Invalid! Age restriction must be between 2 and 18.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid! Please enter numbers only.");
            }
        }

        System.out.print("Enter the number of episodes: ");
        String episodes = scanner.nextLine();

        SeriesModel series = new SeriesModel(id, name, age, episodes);
        seriesList.add(series);

        System.out.println("Series processed successfully!!!");
    }

    // 2. Search Series
    public void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = scanner.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.println("Series found:\n" + s);
                return;
            }
        }
        System.out.println("No series data could be found.");
    }

    // 3. Update Series
    public void UpdateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = scanner.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.print("Enter new series name: ");
                s.SeriesName = scanner.nextLine();

                String age;
                while (true) {
                    System.out.print("Enter new series age restriction (2-18): ");
                    age = scanner.nextLine();
                    try {
                        int ageNum = Integer.parseInt(age);
                        if (ageNum >= 2 && ageNum <= 18) {
                            s.SeriesAge = age;
                            break;
                        } else {
                            System.out.println("Invalid! Age restriction must be between 2 and 18.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid! Please enter numbers only.");
                    }
                }

                System.out.print("Enter new number of episodes: ");
                s.SeriesNumberOfEpisodes = scanner.nextLine();

                System.out.println("Series updated successfully!");
                return;
            }
        }
        System.out.println("No series found with that ID.");
    }

    // 4. Delete Series
    public void DeleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = scanner.nextLine();

        for (SeriesModel s : seriesList) {
            if (s.SeriesId.equalsIgnoreCase(id)) {
                System.out.print("Are you sure you want to delete this series? (Y/N): ");
                String confirm = scanner.nextLine();
                if (confirm.equalsIgnoreCase("Y")) {
                    seriesList.remove(s);
                    System.out.println("Series deleted successfully!");
                } else {
                    System.out.println("Delete cancelled.");
                }
                return;
            }
        }
        System.out.println("No series found with that ID.");
    }

    // 5. Report
    public void SeriesReport() {
        System.out.println("\n------ Series Report - 2025 ------");
        if (seriesList.isEmpty()) {
            System.out.println("No series available.");
        } else {
            for (SeriesModel s : seriesList) {
                System.out.println(s);
                System.out.println("--------------------------");
            }
        }
    }

    // 6. Exit
    public void ExitSeriesApplication() {
        System.out.println("Exiting application... Goodbye!");
        System.exit(0);
    }

    // ✅ MAIN METHOD (moved from Main.java)
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Series seriesApp = new Series();

        while (true) {
            System.out.println("\nLatest series - 2025");
            System.out.print("Enter (1) to launch menu or any other key to exit: ");
            String option = scanner.nextLine();

            if (!option.equals("1")) {
                System.out.println("Exiting application...");
                break;
            }

            System.out.println("\nPlease select one of the following menu items:");
            System.out.println("(1) Capture a new series");
            System.out.println("(2) Search for a series");
            System.out.println("(3) Update series age restriction");
            System.out.println("(4) Delete a series");
            System.out.println("(5) Print series report - 2025");
            System.out.println("(6) Exit Application");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    seriesApp.CaptureSeries();
                    break;
                case "2":
                    seriesApp.SearchSeries();
                    break;
                case "3":
                    seriesApp.UpdateSeries();
                    break;
                case "4":
                    seriesApp.DeleteSeries();
                    break;
                case "5":
                    seriesApp.SeriesReport();
                    break;
                case "6":
                    seriesApp.ExitSeriesApplication();
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }
}