package com.example.dao;

import com.example.entity.Movie;
import com.example.entity.Member;
import com.example.util.HibernateUtil;

import org.hibernate.*;
import org.hibernate.query.Query;

import java.util.List;

public class BookingDao {

    public void addMovie(Movie m) {
        Session s = HibernateUtil.getFactory().openSession();
        Transaction tx = null;

        try {
            tx = s.beginTransaction();

            if (m.getPrice() <= 0 || m.getSeats() < 0) {
                System.out.println("Invalid movie data");
                return;
            }

            s.save(m);
            tx.commit();
            System.out.println("Movie added");

        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            System.out.println("Error: " + e.getMessage());
        } finally {
            s.close();
        }
    }

    public List<Movie> getAllMovies() {
        Session s = HibernateUtil.getFactory().openSession();
        Query<Movie> q = s.createQuery("from Movie", Movie.class);
        return q.list();
    }

    public Movie getMovieById(int id) {
        Session s = HibernateUtil.getFactory().openSession();
        return s.get(Movie.class, id);
    }

    public void updatePrice(int id, double price) {
        Session s = HibernateUtil.getFactory().openSession();
        Transaction tx = s.beginTransaction();

        Query<Movie> q = s.createQuery("update Movie set price=:p where movieId=:id");
        q.setParameter("p", price);
        q.setParameter("id", id);

        int rows = q.executeUpdate();

        if (rows > 0)
            System.out.println("Updated successfully");
        else
            System.out.println("Movie not found");

        tx.commit();
        s.close();
    }

    public void deleteMovie(int id) {
        Session s = HibernateUtil.getFactory().openSession();
        Transaction tx = s.beginTransaction();

        Movie m = s.get(Movie.class, id);

        if (m != null) {
            s.delete(m);
            System.out.println("Movie deleted");
        } else {
            System.out.println("Movie not found");
        }

        tx.commit();
        s.close();
    }

    public void addMember(Member m) {

    Session s = HibernateUtil.getFactory().openSession();
    Transaction tx = null;

    try {
        tx = s.beginTransaction();

        Movie movie = s.get(Movie.class, m.getMovieId());

        if (movie == null) {
            System.out.println("Movie does not exist! Cannot add member.");
            return;
        }

        s.save(m);
        tx.commit();

        System.out.println("Member added");

    } catch (Exception e) {
        if (tx != null) tx.rollback();
        System.out.println("Error: " + e.getMessage());
    } finally {
        s.close();
    }
}

    public List<Member> getAllMembers() {
        Session s = HibernateUtil.getFactory().openSession();
        Query<Member> q = s.createQuery("from Member", Member.class);
        return q.list();
    }

    public Member getMemberById(int id) {
        Session s = HibernateUtil.getFactory().openSession();
        return s.get(Member.class, id);
    }

    public void deleteMember(int id) {
        Session s = HibernateUtil.getFactory().openSession();
        Transaction tx = s.beginTransaction();

        Member m = s.get(Member.class, id);

        if (m != null) {
            s.delete(m);
            System.out.println("Member deleted");
        } else {
            System.out.println("Member not found");
        }

        tx.commit();
        s.close();
    }

    public void bookTicket(String name, int movieId, int tickets) {

        Session s = HibernateUtil.getFactory().openSession();
        Transaction tx = null;

        try {
            tx = s.beginTransaction();

            if (tickets <= 0) {
                System.out.println("Invalid ticket count");
                return;
            }

            Movie movie = s.get(Movie.class, movieId);

            if (movie == null) {
                System.out.println("Movie not found");
                return;
            }

            if (movie.getSeats() < tickets) {
                System.out.println("Not enough seats");
                return;
            }

            // reduce seats
            movie.setSeats(movie.getSeats() - tickets);

            Member m = new Member();
            m.setMemberName(name);
            m.setMovieId(movieId);
            m.setTickets(tickets);

            s.save(m);

            tx.commit();

            System.out.println("Booking successful. ID: " + m.getMemberId());

        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            System.out.println("Error: " + e.getMessage());
        } finally {
            s.close();
        }
    }

    public void cancelTicket(int memberId) {

        Session s = HibernateUtil.getFactory().openSession();
        Transaction tx = null;

        try {
            tx = s.beginTransaction();

            Member m = s.get(Member.class, memberId);

            if (m == null) {
                System.out.println("Booking not found");
                return;
            }

            Movie movie = s.get(Movie.class, m.getMovieId());

            if (movie != null) {
                movie.setSeats(movie.getSeats() + m.getTickets());
            }

            s.delete(m);

            tx.commit();
            System.out.println("Cancelled successfully");

        } catch (Exception e) {
            if (tx != null)
                tx.rollback();
            System.out.println("Error: " + e.getMessage());
        } finally {
            s.close();
        }
    }

    public void showBooking(int memberId) {
        Member m = getMemberById(memberId);

        if (m != null)
            System.out.println(m);
        else
            System.out.println("Booking not found");
    }

    public double totalAmount(int memberId) {

        Session s = HibernateUtil.getFactory().openSession();

        Query<Double> q = s.createQuery(
                "select m.tickets * mo.price " +
                        "from Member m, Movie mo " +
                        "where m.movieId = mo.movieId and m.memberId=:id",
                Double.class);

        q.setParameter("id", memberId);

        Double result = q.uniqueResult();

        if (result == null) {
            System.out.println("No booking found");
            return 0;
        }

        return result;
    }
}
