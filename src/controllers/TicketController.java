package controllers;

import java.util.List;
import java.util.Map;
import java.util.TreeSet;

import models.TicketSoporte;
public class TicketController {
  public TreeSet<TicketSoporte>filtrarYOrdenarTickets (List<TicketSoporte>tickets, int prioridadMinima){
    TreeSet<TicketSoporte> resultado =new TreeSet<>(t1,t2)-> Integer.compare(t2.getPrioridad,t1.getPrioridad);
    for(TicketSoporte t : tickets){
      if (t.getPrioridad()>= prioridadMinima){
        resultado.add(t);
      }
     }
    return resultado;
  }
  public Map<TicketSoporte>agruparCodigosPorPrioridad(List<TicketSoporte>tickets){
    Map<TicketSoporte> agrupar = new Map<>(v1,v2)-> Integer.compare(v1.getCodigo,v2.getCodigo);
    for(TicketSoporte v : tickets ){
      if(v.getCodigo()>= agruparCodigosPorPrioridad ){
        agrupar.add(v);
      }
    }
  }
}
