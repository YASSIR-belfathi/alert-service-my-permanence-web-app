package alerte_service.alerte_service.constants;

import java.util.List;

import alerte_service.alerte_service.entity.Engin;

public class Engins {

        public static final List<List<String>> Engins = List.of(
                        List.of("200B", "Dragline"),
                        List.of("ARR-BELAZ", "Arroseuse"),
                        List.of("CAMION des appoints", "Inconnue"),
                        List.of("CAT-994", "Inconnue"),
                        List.of("CH-HITACHI", "Chargeuse"),
                        List.of("D11-710", "D11"),
                        List.of("D11-717", "D11"),
                        List.of("D11-718", "D11"),
                        List.of("D11-719", "D11"),
                        List.of("D11-725", "D11"),
                        List.of("D11-728", "D11"),
                        List.of("D11-731", "D11"),
                        List.of("D11-738", "D11"),
                        List.of("D9-400", "D9"),
                        List.of("D9-403", "D9"),
                        List.of("D9-406", "D9"),
                        List.of("D9-407", "D9"),
                        List.of("D9-408", "D9"),
                        List.of("D9-413", "D9"),
                        List.of("D9-499", "D9"),
                        List.of("KOM 306", "Camions"),
                        List.of("KOM 311", "Camions"),
                        List.of("KOM 313", "Camions"),
                        List.of("KOM 314", "Camions"),
                        List.of("KOM 316", "Camions"),
                        List.of("KOM 318", "Camions"),
                        List.of("KOM 319", "Camions"),
                        List.of("KOM 320", "Camions"),
                        List.of("KOM 321", "Camions"),
                        List.of("KOM 324", "Camions"),
                        List.of("KOM 328", "Camions"),
                        List.of("NIV-90", "Niveleuses"),
                        List.of("P-CAT6040", "Pelle"),
                        List.of("P-HITACHI", "Pelle"),
                        List.of("P-KOM-4", "Pelle"),
                        List.of("PAY-515", "PayDozer"),
                        List.of("PAY-805", "PayDozer"),
                        List.of("POC-CASE", "Inconnu"),
                        List.of("SON-CAT", "Sondeuse"),
                        List.of("SON-SKF 1", "Sondeuse"),
                        List.of("SON-SKF 2", "Sondeuse"));

        public static final List<Engin> EnginDisp = List.of(
                        new Engin("D11", 8),
                        new Engin("D9", 7), new Engin("Chargeuse", 1),
                        new Engin("Camions", 12),
                        new Engin("Dragline", 1), new Engin("Sondeuse", 3),
                        new Engin("Niveleuses", 2));

        public static final List<String> typeEngins = List.of(
                        "D11",
                        "D9",
                        "Dragline",
                        "Camions",
                        "Niveleuses",
                        "Dragline",
                        "Sondeuse");

}
