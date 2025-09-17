package atividadesDatas;
import java.time.LocalDate;
import java.time.DayOfWeek;

public class FinaisDeSemana {
	LocalDate diaInicio;
	LocalDate diaFim;
	
	public FinaisDeSemana(LocalDate diaInicio, LocalDate diaFim) {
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
	
	
	public int quantidadeSabados() {
		int contador = 0;
		LocalDate dia = diaInicio;
		while (!dia.isAfter(diaFim)) {
			if (dia.getDayOfWeek() == DayOfWeek.SATURDAY) {
				contador ++;
			}
			dia = dia.plusDays(1);
		}
		return contador;
	}
	
	public int quantidadeDomingos() {
		int domingos = quantidadeSabados();
		if (diaInicio.getDayOfWeek() == DayOfWeek.SUNDAY) {
			domingos++;
		}
		if (diaFim.getDayOfWeek() == DayOfWeek.SATURDAY) {
			domingos--;
		}
		return domingos;
	}
	
	
	
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Quantidade de sabados: " + quantidadeSabados() + "\n");
		builder.append("Quantidade de domingos: " + quantidadeDomingos() + "\n");
		return builder.toString();
	}
}
