public class WaterBillCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number units consumed");
        int unitsConsumed = sc.nextInt();
        system.out.println("true or false")
        boolean hasSubsidy = sc.nextBoolean();

        if (unitsConsumed <= 0) {
            System.out.println("Invalid Input");
            return;
        }

        int remainingUnits = unitsConsumed;
        double total = 0;

        // First 50 units – ₹3 per unit
        if (remainingUnits > 50) {
            total += 50 * 3;
            remainingUnits -= 50;
        } else {
            total += remainingUnits * 3;
            remainingUnits = 0;
        }

        // Next 100 units – ₹5 per unit
        if (remainingUnits > 0) {
            if (remainingUnits > 100) {
                total += 100 * 5;
                remainingUnits -= 100;
            } else {
                total += remainingUnits * 5;
                remainingUnits = 0;
            }
        }

        // Above 150 units – ₹8 per unit
        if (remainingUnits > 0) {
            total += remainingUnits * 8;
        }

        // Apply 15% subsidy
        if (hasSubsidy) {
            total = total - (total * 0.15);
        }

        // Add ₹200 maintenance if bill > 3000
        if (total > 3000) {
            total += 200;
        }

        System.out.println("Final Bill: " + (int) total);
    }
}