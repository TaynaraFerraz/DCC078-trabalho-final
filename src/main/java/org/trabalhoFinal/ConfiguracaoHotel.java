package org.trabalhoFinal;

public class ConfiguracaoHotel {

    private ConfiguracaoHotel() {};
    private static ConfiguracaoHotel instance = new ConfiguracaoHotel();
    public static ConfiguracaoHotel getInstance() {
        return instance;
    }

    // informações do hotel, como o nome e os horários de checkin e checkout
    private String nomeHotel;
    private String usuarioLogado;
    private String horarioCheckIn;
    private String horarioCheckOut;

    public String getNomeHotel() {
        return nomeHotel;
    }

    public void setNomeHotel(String nomeHotel) {
        this.nomeHotel = nomeHotel;
    }

    public String getUsuarioLogado() {
        return usuarioLogado;
    }

    public void setUsuarioLogado(String usuarioLogado) {
        this.usuarioLogado = usuarioLogado;
    }

    public String getHorarioCheckIn() {
        return horarioCheckIn;
    }

    public void setHorarioCheckIn(String horarioCheckIn) {
        this.horarioCheckIn = horarioCheckIn;
    }

    public String getHorarioCheckOut() {
        return horarioCheckOut;
    }

    public void setHorarioCheckOut(String horarioCheckOut) {
        this.horarioCheckOut = horarioCheckOut;
    }
}
