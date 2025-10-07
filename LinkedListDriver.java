// importing exepction libraries and file reader libraries for the driver
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileNotFoundException;
import java.io.IOException;



    // driver that holds code to open the test files as well as create the linked list
public class LinkedListDriver 
{
    public static void main(String[] args) 
    {
        // create two empty lists
        LinkedList list1 = new LinkedList();
        LinkedList list2 = new LinkedList();


        // various pathways to different text files in my computer
        String californiaPath = "C:\\Users\\amyjr\\OneDrive\\Desktop\\Java project 130\\Test Files\\california.txt";
        String halloweenPath = "C:\\Users\\amyjr\\OneDrive\\Desktop\\Java project 130\\Test Files\\halloween calories.txt";
        String potterPath = "C:\\Users\\amyjr\\OneDrive\\Desktop\\Java project 130\\Test Files\\harry potter.txt";
        String pokemonPath = "C:\\Users\\amyjr\\OneDrive\\Desktop\\Java project 130\\Test Files\\pokemon.txt";
        String programmingPath = "C:\\Users\\amyjr\\OneDrive\\Desktop\\Java project 130\\Test Files\\programming.txt";
        String softDrinksPath = "C:\\Users\\amyjr\\OneDrive\\Desktop\\Java project 130\\Test Files\\soft drinks.txt";


        // using buffered reader and file reader to open files
        try(BufferedReader reader = new BufferedReader(new FileReader(halloweenPath)))
        {
            String value;

            // using file reader to read lines to list
            while ((value = reader.readLine()) != null)
            {
                list1.AddTail(value);
                list2.AddHead(value);
            }

        }
        catch(FileNotFoundException e)  // If file is not found catch
        {
            System.out.println("Could not locate file");
        }
        catch(IOException e)    // any other error catch
        {
            System.out.println("Oops! Something went wrong :(");
        }


        // tests forwards list, backwards list, empty list, and one item list
        LinkedList list3 = new LinkedList();
        LinkedList list4 = new LinkedList();

        list4.AddHead("Test");


        // linked list testing in this order (about, is empty, to list)

        System.out.println("testing list 1\n");
        System.out.println(list1.About() + "\n");
        if (list1.IsEmpty())
        {
            System.out.println("List is empty\n");
        }
        else
        {
            System.out.println("List is not empty\n");
        }
        System.out.println(list1.ToList());


        System.out.println("testing list 2\n");
        System.out.println(list2.About() + "\n");
        if (list2.IsEmpty())
        {
            System.out.println("List is empty\n");
        }
        else
        {
            System.out.println("List is not empty\n");
        }
        System.out.println(list2.ToList());

        System.out.println("testing list 3\n");
        System.out.println(list3.About() + "\n");
        if (list3.IsEmpty())
        {
            System.out.println("List is empty\n");
        }
        else
        {
            System.out.println("List is not empty\n");
        }
        System.out.println(list3.ToList());


        System.out.println("testing list 4\n");
        System.out.println(list4.About() + "\n");
        if (list4.IsEmpty())
        {
            System.out.println("List is empty\n");
        }
        else
        {
            System.out.println("List is not empty\n");
        }
        System.out.println(list4.ToList());

    }
}
