package atividadesDatas;
import java.time.LocalDate;

public class FinaisDeSemanaMain {

	public static void main(String[] args) {
		
		FinaisDeSemana fdm = new FinaisDeSemana(null, null);
		
		fdm.setDiaInicio(LocalDate.of(2025, 9, 20)); //yyyy, MM, DD
		fdm.setDiaFim(LocalDate.of(2025, 10, 4));	 //yyyy, MM, DD
		
		System.out.print(fdm);
		
	}

}
