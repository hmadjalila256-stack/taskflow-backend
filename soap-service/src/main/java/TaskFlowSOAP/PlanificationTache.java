
package TaskFlowSOAP;

import jakarta.jws.WebService;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.time.format.DateTimeParseException;

@WebService(
        serviceName = "PlanificationTache",
        targetNamespace = "http://taskflow.com/soap"
)
public class PlanificationTache {

    // Vérifier et convertir la date
    private LocalDate convertirDate(String dateEcheance) {

        if (dateEcheance == null || dateEcheance.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La date d'echeance est obligatoire"
            );
        }

        try {
            return LocalDate.parse(dateEcheance.trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException(
                    "Format invalide. Utilisez YYYY-MM-DD"
            );
        }
    }

    // OPERATION 1 : JOURS RESTANTS
    @WebMethod(operationName = "joursRestants")
    public long joursRestants(
            @WebParam(name = "dateEcheance")
            String dateEcheance
    ) {

        LocalDate date = convertirDate(dateEcheance);

        return ChronoUnit.DAYS.between(
                LocalDate.now(),
                date
        );
    }

    // OPERATION 2 : NIVEAU URGENCE
    @WebMethod(operationName = "niveauUrgence")
    public String niveauUrgence(

            @WebParam(name = "priorite")
            String priorite,

            @WebParam(name = "dateEcheance")
            String dateEcheance

    ) {

        if (priorite == null || priorite.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "La priorite est obligatoire"
            );
        }

        LocalDate date = convertirDate(dateEcheance);

        long jours = ChronoUnit.DAYS.between(
                LocalDate.now(),
                date
        );

        if (jours < 0) {
            return "En retard : tâche dépassée";
        }

        if (jours == 0) {
            return "Urgent : échéance aujourd'hui";
        }

        if (priorite.equalsIgnoreCase("HIGH")) {

            if (jours <= 3) {
                return "Urgent : il reste " + jours + " jours";
            }

            return "Priorité élevée : il reste " + jours + " jours";
        }

        if (priorite.equalsIgnoreCase("MEDIUM")) {

            if (jours <= 5) {
                return "Attention : échéance proche";
            }

            return "Priorité moyenne : il reste " + jours + " jours";
        }

        if (priorite.equalsIgnoreCase("LOW")) {
            return "Priorité basse : tâche normale";
        }

        return "Tâche planifiée : il reste " + jours + " jours";
    }
}
