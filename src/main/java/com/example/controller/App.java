package com.example.controller;

import com.example.entity.Movie;
import com.example.entity.Member;
import com.example.service.BookingService;

import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookingService service = new BookingService();

        while (true) {

            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Movie Operations");
            System.out.println("2. Member Operations");
            System.out.println("3. Booking Operations");
            System.out.println("4. Exit");

            int choice = sc.nextInt();

            switch (choice) {

                // 🎬 MOVIE MENU
                case 1:
                    while (true) {
                        System.out.println("\n--- MOVIE MENU ---");
                        System.out.println("1. Add Movie");
                        System.out.println("2. Show Movies");
                        System.out.println("3. Search Movie");
                        System.out.println("4. Update Price");
                        System.out.println("5. Delete Movie");
                        System.out.println("6. Back");

                        int ch = sc.nextInt();

                        switch (ch) {
                            case 1:
                                Movie m = new Movie();
                                System.out.print("Name: ");
                                m.setMovieName(sc.next());
                                System.out.print("Price: ");
                                m.setPrice(sc.nextDouble());
                                System.out.print("Seats: ");
                                m.setSeats(sc.nextInt());
                                service.addMovie(m);
                                break;

                            case 2:
                                service.showAllMovies();
                                break;

                            case 3:
                                System.out.print("Movie ID: ");
                                service.searchMovie(sc.nextInt());
                                break;

                            case 4:
                                System.out.print("Movie ID: ");
                                int id = sc.nextInt();
                                System.out.print("New Price: ");
                                service.updateMoviePrice(id, sc.nextDouble());
                                break;

                            case 5:
                                System.out.print("Movie ID: ");
                                service.deleteMovie(sc.nextInt());
                                break;

                            case 6:
                                break;

                            default:
                                System.out.println("Invalid choice");
                        }
                        if (ch == 6) break;
                    }
                    break;

                // 👤 MEMBER MENU
                case 2:
                    while (true) {
                        System.out.println("\n--- MEMBER MENU ---");
                        System.out.println("1. Add Member");
                        System.out.println("2. Show Members");
                        System.out.println("3. Search Member");
                        System.out.println("4. Delete Member");
                        System.out.println("5. Back");

                        int ch = sc.nextInt();

                        switch (ch) {
                            case 1:
                                Member mem = new Member();
                                System.out.print("Name: ");
                                mem.setMemberName(sc.next());
                                System.out.print("Movie ID: ");
                                mem.setMovieId(sc.nextInt());
                                System.out.print("Tickets: ");
                                mem.setTickets(sc.nextInt());
                                service.addMember(mem);
                                break;

                            case 2:
                                service.showAllMembers();
                                break;

                            case 3:
                                System.out.print("Member ID: ");
                                service.searchMember(sc.nextInt());
                                break;

                            case 4:
                                System.out.print("Member ID: ");
                                service.deleteMember(sc.nextInt());
                                break;

                            case 5:
                                break;

                            default:
                                System.out.println("Invalid choice");
                        }
                        if (ch == 5) break;
                    }
                    break;

                // 🎟 BOOKING MENU
                case 3:
                    while (true) {
                        System.out.println("\n--- BOOKING MENU ---");
                        System.out.println("1. Book Ticket");
                        System.out.println("2. Cancel Ticket");
                        System.out.println("3. Show Booking");
                        System.out.println("4. Total Amount");
                        System.out.println("5. Back");

                        int ch = sc.nextInt();

                        switch (ch) {
                            case 1:
                                System.out.print("Name: ");
                                String name = sc.next();
                                System.out.print("Movie ID: ");
                                int movieId = sc.nextInt();
                                System.out.print("Tickets: ");
                                int tickets = sc.nextInt();
                                service.bookTicket(name, movieId, tickets);
                                break;

                            case 2:
                                System.out.print("Booking ID: ");
                                service.cancelTicket(sc.nextInt());
                                break;

                            case 3:
                                System.out.print("Booking ID: ");
                                service.showBookingDetails(sc.nextInt());
                                break;

                            case 4:
                                System.out.print("Booking ID: ");
                                service.totalAmount(sc.nextInt());
                                break;

                            case 5:
                                break;

                            default:
                                System.out.println("Invalid choice");
                        }
                        if (ch == 5) break;
                    }
                    break;

                case 4:
                    System.out.println("Exiting...");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}