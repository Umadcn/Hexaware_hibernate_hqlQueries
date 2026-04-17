package com.example.service;

import com.example.dao.BookingDao;
import com.example.entity.Movie;
import com.example.entity.Member;

import java.util.List;

public class BookingService {

    BookingDao dao = new BookingDao();

    public void addMovie(Movie m) {
        dao.addMovie(m);
    }

    public void showAllMovies() {
        List<Movie> list = dao.getAllMovies();

        if (list.isEmpty())
            System.out.println("No movies available");
        else
            list.forEach(System.out::println);
    }

    public void searchMovie(int id) {
        Movie m = dao.getMovieById(id);

        if (m != null)
            System.out.println(m);
        else
            System.out.println("Movie not found");
    }

    public void updateMoviePrice(int id, double price) {
        if (price <= 0) {
            System.out.println("Invalid price");
            return;
        }
        dao.updatePrice(id, price);
    }

    public void deleteMovie(int id) {
        dao.deleteMovie(id);
    }

    public void addMember(Member m) {
        if (m.getTickets() <= 0) {
            System.out.println("Invalid tickets");
            return;
        }
        dao.addMember(m);
    }

    public void showAllMembers() {
        List<Member> list = dao.getAllMembers();

        if (list.isEmpty())
            System.out.println("No members found");
        else
            list.forEach(System.out::println);
    }

    public void searchMember(int id) {
        Member m = dao.getMemberById(id);

        if (m != null)
            System.out.println(m);
        else
            System.out.println("Member not found");
    }

    public void deleteMember(int id) {
        dao.deleteMember(id);
    }


    public void bookTicket(String name, int movieId, int tickets) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Invalid name");
            return;
        }

        dao.bookTicket(name, movieId, tickets);
    }

    public void cancelTicket(int memberId) {
        dao.cancelTicket(memberId);
    }

    public void showBookingDetails(int memberId) {
        dao.showBooking(memberId);
    }

    public void totalAmount(int memberId) {
        double amt = dao.totalAmount(memberId);
        System.out.println("Total Amount: " + amt);
    }
}