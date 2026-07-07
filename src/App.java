import java.util.ArrayList;
import java.util.List;

import models.TicketSoporte;

public class App {
    public static void main(String[] args) throws Exception {

        
        List<TicketSoporte> tickets = new ArrayList<>();

        tickets.add(new TicketSoporte("TK-011", "Ana Torres", 5));
        tickets.add(new TicketSoporte("TK-022", "Jose Lopez", 2));
        tickets.add(new TicketSoporte("TK-033", "Nicole Dominguez", 10));
        tickets.add(new TicketSoporte("TK-044", "Paula Rodas", 14));
        tickets.add(new TicketSoporte("TK-055", "Sofia Astudillo", 18));
        tickets.add(new TicketSoporte("TK-066", "Estefania Quito", 22));
        tickets.add(new TicketSoporte("TK-077", "Alejandro Duchi", 23));
        tickets.add(new TicketSoporte("TK-088", "Joshua Jimenez", 25));
        tickets.add(new TicketSoporte("TK-099", "Emily Duchi", 8));

        System.out.println("El codigo de los tickets son:" + tickets);


    }
}
