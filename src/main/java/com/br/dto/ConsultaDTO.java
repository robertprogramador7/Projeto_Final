package com.br.dto;

public class ConsultaDTO {

    private Long pacienteId;
    private Long psicologoId;
    private String data;

    public Long getPacienteId() { return pacienteId; }
    public void setPacienteId(Long pacienteId) { this.pacienteId = pacienteId; }

    public Long getPsicologoId() { return psicologoId; }
    public void setPsicologoId(Long psicologoId) { this.psicologoId = psicologoId; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }
}
