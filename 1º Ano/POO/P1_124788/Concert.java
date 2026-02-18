import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Concert {
    private static int idCounter = 1;
    private int id;
    private double duracao; 
    private String localizacao; 
    private LocalDateTime DataTempo;

     
    public Concert(String localizacao, String DataTempo, double duracao) {
        this.id = idCounter++;
        this.duracao = duracao;
        this.localizacao = localizacao;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        this.DataTempo = LocalDateTime.parse(DataTempo, formatter);
    }

    
    public Concert(int id, double duracao, String localizacao, String DataTempo) {
        this.id = id;
        this.duracao = duracao;
        this.localizacao = localizacao;
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        this.DataTempo = LocalDateTime.parse(DataTempo, formatter);
        if (id >= idCounter) {
            idCounter = id + 1; 
        }
    }


    public int getId() {
        return id;
    }

    public double getDuracao() {
        return duracao;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public LocalDateTime getDataTempo() {
        return DataTempo;
    }

  
    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public void setDataTempo(LocalDateTime DataTempo) {
        this.DataTempo = DataTempo;
    }

    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        return String.format("Concert #%d | Duração: %.2f min | Local: %s | Data e Hora: %s",
                id, duracao, localizacao, DataTempo.format(formatter));
    }
}











