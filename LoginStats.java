package project2;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Date;
import java.util.NoSuchElementException;
import java.util.Scanner;
/**
 * The main driver
 * This program:
 * reads login/logout records,
 *  stores in recordlist,
 *  processes inactive user queries
 * @author Anderson Niu
 */
public class LoginStats {
    /**
     * Program entry point.
     *
     * @param args expects one argument: the input file name
     */
    public static void main(String[] args) {
//ensure file has name
        if (args.length == 0) {
            System.err.println("Usage Error: the program expects file name as an argument.");
            return;
        }

        RecordList records = new RecordList();

        try {
            File file = new File(args[0]);
            Scanner fileScanner = new Scanner(file);
            //reading the file
            while (fileScanner.hasNext()) {

                int terminalRaw = fileScanner.nextInt();
                long timeValue = fileScanner.nextLong();
                String username = fileScanner.next();

                boolean login = terminalRaw > 0;
                int terminal = Math.abs(terminalRaw);
                //creating record
                Record record = new Record(
                        terminal,
                        login,
                        username,
                        new Date(timeValue)
                );
                //store in list
                records.add(record);
            }

            fileScanner.close();

        } catch (FileNotFoundException e) {
            System.err.println("Error: the file " + args[0] + " cannot be opened.");
            return;
        }

        Scanner input = new Scanner(System.in);
        //interactive query loop, ends when broken, checks valie queries
        while (true) {

            if (!input.hasNextLine()){
                break;
            }
            String line=input.nextLine().trim();
            if (line.isEmpty()){
                System.out.println("This is not a valid query try again");
            }

            if (line.equals("quit")) {
                break;
            }

            String[] parts = line.split("\\s+");
            //valid queries must have 2 parts
            if (parts.length == 2) {

                String command = parts[0];
                String user = parts[1];

                try {

                    if (command.equals("first")) {
                        Session s = records.getFirstSession(user);
                        System.out.println(s);
                    } else if (command.equals("last")) {
                        Session s = records.getLastSession(user);
                        System.out.println(s);
                    } else {
                        System.out.println("This is not a valid query. Try again.");
                    }

                } catch (NoSuchElementException e) {
                    System.out.println("No user matching " + user + " found.");
                } catch (IllegalArgumentException e) {
                    System.out.println("This is not a valid query. Try again.");
                }

            } else {
                System.out.println("This is not a valid query. Try again.");
            }
        }

        input.close();
    }
}