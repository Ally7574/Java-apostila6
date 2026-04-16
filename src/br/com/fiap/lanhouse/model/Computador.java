package br.com.fiap.lanhouse.model;

public class Computador {

    private String processador;
    private int id;
    private String placaDeVideo;
    private double armazenamento;
    private boolean ssd;
    private int memoriaRam;

    public String getProcessador() {
        return processador;
    }

    public void setProcessador(String processador) {
        this.processador = processador;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPlacaDeVideo() {
        return placaDeVideo;
    }

    public void setPlacaDeVideo(String placaDeVideo) {
        this.placaDeVideo = placaDeVideo;
    }

    public double getArmazenamento() {
        return armazenamento;
    }

    public void setArmazenamento(double armazenamento) {
        this.armazenamento = armazenamento;
    }

    public boolean isSsd() {
        return ssd;
    }

    public void setSsd(boolean ssd) {
        this.ssd = ssd;
    }

    public int getMemoriaRam() {
        return memoriaRam;
    }

    public void setMemoriaRam(int memoriaRam) {
        this.memoriaRam = memoriaRam;
    }

    public Computador(String processador, int id, String placaDeVideo,
                      double armazenamento, boolean Ssd, int memoriaRam) {
        this(processador, id);
        this.placaDeVideo = placaDeVideo;
        this.armazenamento = armazenamento;
        this.ssd = ssd;
        this.memoriaRam = memoriaRam;
    }

    public Computador(String processador, int id) {
        this.processador = processador;
        this.id = id;
    }
}
