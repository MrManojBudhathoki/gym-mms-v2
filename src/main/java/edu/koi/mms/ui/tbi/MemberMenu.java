package edu.koi.mms.ui.tbi;

import edu.koi.mms.model.Member;
import edu.koi.mms.service.DomainException;
import edu.koi.mms.service.MemberService;

import java.util.List;
import java.util.Scanner;

public class MemberMenu {
    private final MemberService service;

    public MemberMenu(MemberService service){ this.service = service; }

    public void start(){
        Scanner sc = new Scanner(System.in);
        boolean running = true;
        while (running){
            System.out.println("\n===== Member Management (TBI) =====");
            System.out.println("1. Add Regular");
            System.out.println("2. Add Trainer");
            System.out.println("3. List Members");
            System.out.println("4. Update Base Fee");
            System.out.println("5. Delete Member");
            System.out.println("6. Set Performance (achieved?)");
            System.out.println("7. Search (Linear by Name)");
            System.out.println("8. Sort by Name (Bubble)");
            System.out.println("9. Sort by Fee (Selection)");
            System.out.println("10. Binary Search by ID");
            System.out.println("0. Save & Exit");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();
            try {
                switch (choice){
                    case "1" -> addRegular(sc);
                    case "2" -> addTrainer(sc);
                    case "3" -> list();
                    case "4" -> updateFee(sc);
                    case "5" -> delete(sc);
                    case "6" -> setPerf(sc);
                    case "7" -> searchByName(sc);
                    case "8" -> show(service.sortByNameBubble());
                    case "9" -> show(service.sortByFeeSelection());
                    case "10" -> binaryById(sc);
                    case "0" -> { service.save(); running=false; }
                    default -> System.out.println("Invalid option.");
                }
            } catch (DomainException ex){
                System.out.println("Error: " + ex.getMessage());
            } catch (Exception ex){
                System.out.println("Unexpected error: " + ex.getMessage());
            }
        }
        System.out.println("Bye.");
    }

    private void addRegular(Scanner sc){
        System.out.print("ID: "); String id = sc.nextLine();
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Base fee: "); double fee = Double.parseDouble(sc.nextLine());
        service.addRegular(id, name, email, fee);
        System.out.println("Added regular member.");
    }

    private void addTrainer(Scanner sc){
        System.out.print("ID: "); String id = sc.nextLine();
        System.out.print("Name: "); String name = sc.nextLine();
        System.out.print("Email: "); String email = sc.nextLine();
        System.out.print("Base fee: "); double fee = Double.parseDouble(sc.nextLine());
        System.out.print("Trainer fee: "); double trainer = Double.parseDouble(sc.nextLine());
        service.addTrainer(id, name, email, fee, trainer);
        System.out.println("Added trainer member.");
    }

    private void list(){ show(service.list()); }

    private void show(List<Member> list){
        System.out.println("ID\tTYPE\tNAME\tEMAIL\tFEE\tACHIEVED");
        for (Member m : list){
            String type = (m.getClass().getSimpleName());
            System.out.printf("%s\t%s\t%s\t%s\t%.2f\t%s%n",
                    m.getId(), type, m.getName(), m.getEmail(),
                    m.getFeeDetail().getAmount(), m.getPerformance().isAchievedGoal());
        }
    }

    private void updateFee(Scanner sc){
        System.out.print("ID: "); String id = sc.nextLine();
        System.out.print("New base fee: "); double fee = Double.parseDouble(sc.nextLine());
        service.updateBaseFee(id, fee);
        System.out.println("Updated.");
    }

    private void delete(Scanner sc){
        System.out.print("ID: "); String id = sc.nextLine();
        System.out.println(service.delete(id) ? "Deleted." : "Not found.");
    }

    private void setPerf(Scanner sc){
        System.out.print("ID: "); String id = sc.nextLine();
        System.out.print("Achieved goal? (true/false): ");
        boolean a = Boolean.parseBoolean(sc.nextLine());
        service.setPerformance(id, a);
        System.out.println("Performance updated.");
    }

    private void searchByName(Scanner sc){
        System.out.print("Name contains: "); String s = sc.nextLine();
        show(service.searchByNameLinear(s));
    }

    private void binaryById(Scanner sc){
        System.out.print("Exact ID: "); String id = sc.nextLine();
        var m = service.binarySearchById(id);
        if (m == null) System.out.println("Not found.");
        else show(List.of(m));
    }
}