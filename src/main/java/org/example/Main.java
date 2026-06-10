package org.example;

import org.example.entity.Client;
import org.example.entity.Planet;
import org.example.entity.Ticket;
import org.example.service.ClientCrudService;
import org.example.service.PlanetCrudService;
import org.example.service.TicketCrudService;

public class Main {
    public static void main(String[] args) {
        ClientCrudService clientService = new ClientCrudService();
        PlanetCrudService planetService = new PlanetCrudService();
        TicketCrudService ticketService = new TicketCrudService();

        System.out.println("--- TESTING CLIENT CRUD ---");
        Client tempClient = new Client("Temporary Client");
        clientService.save(tempClient);
        System.out.println("Saved Client: " + tempClient);

        Client fetchedClient = clientService.findById(tempClient.getId());
        System.out.println("Fetched Client: " + fetchedClient);

        fetchedClient.setName("Updated Client Name");
        clientService.update(fetchedClient);
        System.out.println("Updated Client: " + clientService.findById(tempClient.getId()));

        clientService.delete(fetchedClient);
        System.out.println("Deleted Client. Finding ID " + tempClient.getId() + ": " + clientService.findById(tempClient.getId()));

        System.out.println("\n--- TESTING PLANET CRUD ---");
        Planet tempPlanet = new Planet("NEPTUNE", "Neptune");
        planetService.save(tempPlanet);
        System.out.println("Saved Planet: " + tempPlanet);

        Planet fetchedPlanet = planetService.findById(tempPlanet.getId());
        System.out.println("Fetched Planet: " + fetchedPlanet);

        fetchedPlanet.setName("Updated Neptune Name");
        planetService.update(fetchedPlanet);
        System.out.println("Updated Planet: " + planetService.findById(tempPlanet.getId()));

        planetService.delete(fetchedPlanet);
        System.out.println("Deleted Planet. Finding ID " + tempPlanet.getId() + ": " + planetService.findById(tempPlanet.getId()));

        System.out.println("\n--- TESTING TICKET CRUD ---");
        Client clientForTicket = clientService.findById(1L);
        Planet fromPlanet = planetService.findById("EARTH");
        Planet toPlanet = planetService.findById("MARS");

        Ticket ticket = new Ticket(clientForTicket, fromPlanet, toPlanet);
        ticketService.save(ticket);
        System.out.println("Saved Ticket: " + ticket);

        Ticket fetchedTicket = ticketService.findById(ticket.getId());
        System.out.println("Fetched Ticket: " + fetchedTicket);

        Planet newToPlanet = planetService.findById("JUPITER");
        fetchedTicket.setToPlanet(newToPlanet);
        ticketService.update(fetchedTicket);
        System.out.println("Updated Ticket (destination changed to JUPITER): " + ticketService.findById(ticket.getId()));

        ticketService.delete(fetchedTicket);
        System.out.println("Deleted Ticket. Finding ID " + ticket.getId() + ": " + ticketService.findById(ticket.getId()));

        System.out.println("\n--- TESTING TICKET VALIDATIONS ---");

        try {
            Ticket invalidTicket = new Ticket(null, fromPlanet, toPlanet);
            ticketService.save(invalidTicket);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught validation error (null client): " + e.getMessage());
        }

        try {
            Client nonExistentClient = new Client();
            nonExistentClient.setId(9999L);
            Ticket invalidTicket = new Ticket(nonExistentClient, fromPlanet, toPlanet);
            ticketService.save(invalidTicket);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught validation error (non-existent client): " + e.getMessage());
        }

        try {
            Ticket invalidTicket = new Ticket(clientForTicket, null, toPlanet);
            ticketService.save(invalidTicket);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught validation error (null from planet): " + e.getMessage());
        }

        try {
            Planet nonExistentPlanet = new Planet("PLUTO", "Pluto");
            Ticket invalidTicket = new Ticket(clientForTicket, fromPlanet, nonExistentPlanet);
            ticketService.save(invalidTicket);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught validation error (non-existent to planet): " + e.getMessage());
        }

        System.out.println("\n--- ALL CLIENTS IN DB ---");
        clientService.findAll().forEach(System.out::println);
        System.out.println("\n--- ALL PLANETS IN DB ---");
        planetService.findAll().forEach(System.out::println);
        System.out.println("\n--- ALL TICKETS IN DB ---");
        ticketService.findAll().forEach(System.out::println);

        HibernateUtil.shutdown();
        System.out.println("\n--- FINISHED ---");
    }
}