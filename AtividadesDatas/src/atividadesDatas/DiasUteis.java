package atividadesDatas;
import java.time.DayOfWeek;
import java.time.LocalDate;

public class DiasUteis {
	LocalDate diaInicio;
	LocalDate diaFim;
	LocalDate[] feriados = {
			LocalDate.of(2025, 9, 20), 
			LocalDate.of(2025, 9, 21), 
			LocalDate.of(2025, 9, 22), 
			LocalDate.of(2025, 9, 23), 
			LocalDate.of(2025, 9, 24), 
			LocalDate.of(2025, 9, 25)};
	
	public DiasUteis(LocalDate diaInicio, LocalDate diaFim) {
		this.diaInicio = diaInicio;
		this.diaFim = diaFim;
	}
	


	public LocalDate getDiaInicio() {
		return diaInicio;
	}
	public void setDiaInicio(LocalDate diaInicio) {
		this.diaInicio = diaInicio;
	}
	
	public LocalDate getDiaFim() {
		return diaFim;
	}
	public void setDiaFim(LocalDate diaFim) {
		this.diaFim = diaFim;
	}
	
	
	public int finaisDeSemana() {
		int contador = 0;
		LocalDate dia = diaInicio;
		while (!dia.isAfter(diaFim)) {
			if (dia.getDayOfWeek() == DayOfWeek.SATURDAY || dia.getDayOfWeek() == DayOfWeek.SUNDAY) {
				contador ++;
			}
			dia = dia.plusDays(1);
		}
		return contador;
	}
	
	public int quantidadeFeriados() {
		int contador = 0;
		LocalDate dia = diaInicio;
		while (!dia.isAfter(diaFim)) {
			for (int i = 0; i < feriados.length; i++) {
				if (dia.getDayOfMonth() == feriados[i].getDayOfMonth()){
					if (dia.getMonth() == feriados[i].getMonth()){
						contador ++;
					}
				}
			}
			dia = dia.plusDays(1);
		}
		return contador;
	}
	
	public int diasUteis() {
		int dias = 0;
		if (diaInicio.getYear() == diaFim.getYear()) {
			dias = diaFim.getDayOfYear() - diaInicio.getDayOfYear();			
		} else {
			dias = (diaFim.getYear() - diaInicio.getYear()) * 365;
			dias = dias + diaFim.getDayOfYear() - diaInicio.getDayOfYear();
		}
		
		dias = dias - quantidadeFeriados() - finaisDeSemana();
		return dias;
	}
	
	
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Sabados e domingos: " + finaisDeSemana() + "\n");
		builder.append("Feriados: " + quantidadeFeriados() + "\n");
		builder.append("Dias uteis: " + diasUteis() + "\n");
		return builder.toString();
	}
}
