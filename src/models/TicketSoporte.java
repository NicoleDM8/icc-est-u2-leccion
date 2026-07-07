package models;

public class TicketSoporte {
  private String codigo;
  private String tecnico;
  private int prioridad;

  public TicketSoporte(String codigo, String tecnico, int prioridad) {
    this.codigo = codigo;
    this.tecnico = tecnico;
    this.prioridad = prioridad;
  }

  public String getCodigo() {
    return codigo;
  }

  public String getTecnico() {
    return tecnico;
  }

  public String getPrioridad() {
    return codigo;
  }
}
