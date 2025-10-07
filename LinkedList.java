
// holds the Node class as well as a pointer to the head and tail node of the list
public class LinkedList 
{
    private Node head;  
    private Node tail;   

    // Node class which holds the pointer to the next node as well as a value
    private class Node
    {
         Node next;
         String value;

         // Constructor for Node class, assigns string value to value variable
         private Node(String value)
         {
            this.value = value;
         }
    }
    
    // a function linked to the class LinkedList that prints information about the author of the program
    public String About()
    {
        String text = "Author: Amy Rocha\nClass: CSC 130\nAssignment: Manually create a linked list\n";
        text += "Note From Author: For transparency I have a couple things I want to mention: \n\t1) This is my first time learning and using Java\n";
        text += "\t2) I did use AI to help me figure out how to set up Java and how to resolve unfamiliar errors \n\t3) I love keeping things in sets of 3";
        return text;
    }
    


    // adds a node with the input value to the head of the linked list
    public void AddHead(String value)
    {
        Node newNode = new Node(value);

        // case 1: list is empty so assign new node to head as well as tail
        if (head == null)
        {
            head = newNode;
            tail = newNode;
        }

        // case 2: list is not empty so link current head with new node, then assign new node to head
        else
        {
            newNode.next = head;
            head = newNode;
        }
    }



    // adds a node with the input value to the tail of the linked list
    public void AddTail(String value)
    {
        Node newNode = new Node(value);

        // case 1: list is empty so assign new node to both head and tail
        if (tail == null)
        {
            head = newNode;
            tail = newNode;
        }

        // case 2: list is not empty so assign current tail next to new node and assign tail to new node
        else
        {
            tail.next = newNode;
            tail = newNode;
        }
        
    }


    // returns true if the list is empty and false if it is not empty
    public Boolean IsEmpty()
    {
        Boolean empty = true;

        // if list is empty/head is not null then return false
        if (head != null)
        {
            empty = false;
        }

        return empty;
    }



    // Returns the contents of the linked list, from first to last, with each item separated by a NEW LINE not space.
    public String ToList()
    {
        String result = "";
        Node current;
        int number;

        // assign current & number initialization values
        current = this.head;
        number = 1;

        // while the curent node is not null/ while there are more values in the list
        while (current != null)
        {
            // add value with formatting to result from list
            result += number + ".   " + current.value + "\n";

            // advance to next node
            current = current.next;
            number +=1;
        }
        

        return result;
    }

}