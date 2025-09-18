package atividadesDatas;

import java.time.LocalDate;

public class DiasUteisMain {

	public static void main(String[] args) {
		DiasUteis fdm = new DiasUteis(null, null);
		
		fdm.setDiaInicio(LocalDate.of(2024, 9, 10)); //yyyy, MM, DD
		fdm.setDiaFim(LocalDate.of(2025, 10, 4));	 //yyyy, MM, DD
		
		System.out.print(fdm);

	}

}
