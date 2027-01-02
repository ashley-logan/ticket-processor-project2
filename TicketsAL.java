/*
TicketsAL.java
Author: Ashley Logan
Desc:
  Prompts the user for information about a show, including its ticket price,
  venue size, name, and tickets sold.
  Calculates and prints relevant data about the show including section capacity,
  section fullness, venue fullness, generated revenue, and target ticket sales.
*/

import java.text.NumberFormat;
import java.util.Scanner;

public class TicketsAL {

  public static void main(String args[]) {
    final double DEFAULT_SERVICE_FEE =
        0.05; // default to 5% service fee applies on top of ticket price
    double serviceFee =
        DEFAULT_SERVICE_FEE; // actual service fee initially set to default
    int numTicketsSold; // FROM USER INPUT; number of tickets sold for specified
                        // venue
    String showName;    // FROM USER INPUT; name of show
    int totalSeats;     // FROM USER INPUT; total capacity of the venue
    int totalSections;  // FROM USER INPUT; number of sections in the venue

    // Begin user interaction session 1
    // -------------------------------

    Scanner scan = new Scanner(System.in);
    System.out.println("How many tickets have been sold for tonights show?");
    numTicketsSold = scan.nextInt();
    scan.nextLine(); // clear input stream

    System.out.println("What is the name of the show?");
    showName = scan.nextLine();

    System.out.println("How many seats does the venue have in total?");
    totalSeats = scan.nextInt();
    scan.nextLine(); // clear input stream

    System.out.println("How many seating sections does the venue have?");
    totalSections = scan.nextInt();
    scan.nextLine(); // clear input stream

    System.out.println();

    // -------------------------------
    // End interacitve session 1. Begin output session 1
    // -------------------------------

    // max number of seats all sections can commonly contain
    int normSectionSize = totalSeats / totalSections;
    // number of seats leftover after even seat distribution
    int overflowSize = totalSeats % totalSections;

    // add any remaining seats to one section
    System.out.println((totalSections - 1) + " sections hold " +
                       normSectionSize + " seats each, and one section holds " +
                       (normSectionSize + overflowSize) + " seats.");

    System.out.println(numTicketsSold + " tickets have been sold for " +
                       showName);

    System.out.println(
        "The venue is " + (100 * ((double)numTicketsSold / totalSeats)) +
        "% full with " + (totalSeats - numTicketsSold) + " open seats.");

    // max number of sold tickets that can be seated in all sections
    int normSectionSold = numTicketsSold / totalSections;
    // number of sold seats leftover after even ticket distribution
    int sectionOverflow = numTicketsSold % totalSections;

    // assume remaining tickets are distributed one to each section until none
    // remain
    System.out.println((totalSections - sectionOverflow) + " sections have " +
                       normSectionSold + " tickets sold and " +
                       sectionOverflow + " sections have " +
                       (normSectionSold + 1) + " tickets sold.");

    System.out.println();

    // -------------------------------
    // End output session 1. Begin interactive session 2.
    // -------------------------------

    // FROM USER INPUT; base ticket price for specified show
    double ticketPrice;
    // FROM USER INPUT; target revenue for the specified show
    double revenueGoal;

    System.out.println("How much does each ticket cost, before fees?");
    ticketPrice = scan.nextDouble();
    scan.nextLine(); // clear input stream

    System.out.println("What is the show's revenue goal?");
    revenueGoal = scan.nextDouble();
    scan.nextLine(); // clear input stream

    System.out.print(
        "What is the service fee as a proportion of ticket price? (0.05) ");
    if (scan.hasNextDouble()) {
      serviceFee = scan.nextDouble();
      if ((serviceFee > 1.0) || (serviceFee < 0.0)) {
        serviceFee = DEFAULT_SERVICE_FEE;
      }
    }
    scan.nextLine(); // clear input stream
    System.out.println();
    System.out.println();

    // End user interaction session 2
    // -------------------------------
    // Begin output session 2

    // number of additional ticket sales needed to reach target revenue
    NumberFormat currFmt = NumberFormat.getCurrencyInstance();
    NumberFormat pctFmt = NumberFormat.getPercentInstance();
    int ticketSalesNeeded;
    // ticket price including 5% service fee
    double ticketPriceWithFee = ticketPrice * (1.00 + serviceFee);
    // actual revenue generated from the show, including service fees
    double revenue = (double)numTicketsSold * ticketPriceWithFee;

    System.out.println(showName + " has earned " + currFmt.format(revenue) +
                       " so far, including service fees.");
    System.out.println(
        "This is " + pctFmt.format(revenue / revenueGoal) +
        " of the revenue goal."); // multiple by 100 to display as percent

    ticketSalesNeeded = (int)((revenueGoal - revenue) / ticketPriceWithFee);

    System.out.println(
        ticketSalesNeeded +
        " more tickets must be sold to reach the revenue goal for " +
        showName + " without going over.");
    // -------------------------------
    // End output session 2
  }
}
