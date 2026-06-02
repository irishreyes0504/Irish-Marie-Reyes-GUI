import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class PayrollValidator {

    // Validate Employee Number (digits only)
    public static boolean isValidEmployeeNumber(String employeeNumber) {
        return employeeNumber.matches("\\d+");
    }

    // Validate Pay Coverage format:
    // May 1, 2026 - May 30, 2026
    public static boolean isValidPayCoverage(String payCoverage) {

        String regex =
                "^[A-Za-z]+\\s\\d{1,2},\\s\\d{4}\\s-\\s[A-Za-z]+\\s\\d{1,2},\\s\\d{4}$";

        if (!payCoverage.matches(regex)) {
            return false;
        }

        try {
            String[] dates = payCoverage.split("\\s-\\s");

            if (dates.length != 2) {
                return false;
            }

            SimpleDateFormat sdf = new SimpleDateFormat("MMMM d, yyyy");
            sdf.setLenient(false);

            Date startDate = sdf.parse(dates[0].trim());
            Date endDate = sdf.parse(dates[1].trim());

            // Start date must not be after end date
            return !startDate.after(endDate);

        } catch (ParseException e) {
            return false;
        }
    }
}