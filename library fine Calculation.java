// J77-10588-2024
// TULETO HILLARY KISHAPUI

import java.util.Scanner;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class libraryfineCalculation {
        public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter book ID: ");
        String bookID = input.nextLine();

        System.out.print("Enter due date (YYYY-MM-DD): ");
        String dueDateStr = input.nextLine();

        System.out.print("Enter return date (YYYY-MM-DD): ");
        String returnDateStr = input.nextLine();

        LocalDate dueDate = LocalDate.parse(dueDateStr);
        LocalDate returnDate = LocalDate.parse(returnDateStr);

        long daysOverdue = ChronoUnit.DAYS.between(dueDate, returnDate);
        if (daysOverdue < 0) {
            daysOverdue = 0;
        }

        int fineRate;
        if (daysOverdue <= 7) {
            fineRate = 20;
        } else if (daysOverdue <= 14) {
            fineRate = 50;
        } else {
            fineRate = 100;
        }

        long fineAmount = daysOverdue * fineRate;

        System.out.println("\n--- Library Fine Details ---");
        System.out.println("Book ID      : " + bookID);
        System.out.println("Due Date     : " + dueDate);
        System.out.println("Return Date  : " + returnDate);
        System.out.println("Days Overdue : " + daysOverdue);
        System.out.println("Fine Rate    : Ksh. " + fineRate);
        System.out.println("Fine Amount  : Ksh. " + fineAmount);

        input.close();
    }
}

