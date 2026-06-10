package org.example.service;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.example.HibernateUtil;
import org.example.entity.Client;
import org.example.entity.Planet;
import org.example.entity.Ticket;
import java.util.List;

public class TicketCrudService {

    public void save(Ticket ticket) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                validate(ticket, session);
                session.persist(ticket);
                transaction.commit();
            } catch (Exception e) {
                if (transaction != null) {
                    transaction.rollback();
                }
                throw e;
            }
        }
    }

    public Ticket findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(Ticket.class, id);
        }
    }

    public void update(Ticket ticket) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                validate(ticket, session);
                session.merge(ticket);
                transaction.commit();
            } catch (Exception e) {
                if (transaction != null) {
                    transaction.rollback();
                }
                throw e;
            }
        }
    }

    public void delete(Ticket ticket) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Transaction transaction = session.beginTransaction();
            try {
                Ticket managedTicket = session.get(Ticket.class, ticket.getId());
                if (managedTicket != null) {
                    session.remove(managedTicket);
                }
                transaction.commit();
            } catch (Exception e) {
                if (transaction != null) {
                    transaction.rollback();
                }
                throw e;
            }
        }
    }

    public List<Ticket> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery("from Ticket", Ticket.class).list();
        }
    }

    private void validate(Ticket ticket, Session session) {
        if (ticket == null) {
            throw new IllegalArgumentException("Ticket cannot be null");
        }

        if (ticket.getClient() == null || ticket.getClient().getId() == null) {
            throw new IllegalArgumentException("Client cannot be null");
        }
        if (session.get(Client.class, ticket.getClient().getId()) == null) {
            throw new IllegalArgumentException("Client does not exist");
        }

        if (ticket.getFromPlanet() == null || ticket.getFromPlanet().getId() == null) {
            throw new IllegalArgumentException("From planet cannot be null");
        }
        if (session.get(Planet.class, ticket.getFromPlanet().getId()) == null) {
            throw new IllegalArgumentException("From planet does not exist");
        }

        if (ticket.getToPlanet() == null || ticket.getToPlanet().getId() == null) {
            throw new IllegalArgumentException("To planet cannot be null");
        }
        if (session.get(Planet.class, ticket.getToPlanet().getId()) == null) {
            throw new IllegalArgumentException("To planet does not exist");
        }
    }
}
