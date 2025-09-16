package atividadesDatas;

public class FinaisDeSemana {
	int diaInicio;
	int diaFim;
	
	public FinaisDeSemana(int diaInicio, int diaFim) {
		this.diaInicio = diaInicio;
		this.diaFim = diaFim;
	}
	
	
	public int getDiaInicio() {
		return diaInicio;
	}
	public void setDiaInicio(int diaInicio) {
		this.diaInicio = diaInicio;
	}
	
	public int getDiaFim() {
		return diaFim;
	}
	public void setDiaFim(int diaFim) {
		this.diaFim = diaFim;
	}
	
	
	public int quantidadeDomingos() {
		return 1;
	}
	
	public int quantidadeSabados() {
		return 1;
	}
	
	
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("");
		return builder.toString();
	}
}
