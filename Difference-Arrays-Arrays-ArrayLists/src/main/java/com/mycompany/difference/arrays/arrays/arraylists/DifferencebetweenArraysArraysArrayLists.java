/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.difference.arrays.arrays.arraylists;

/**
 *
 * @author Dominique
 */
//Import the ArrayList tool to use Array list, this is not required for array
import java.util.ArrayList;
public class DifferencebetweenArraysArraysArrayLists 
{
    public static void main(String[] args) 
    {
        //Array Fixed Size, will stay at 3 forever
        //Create an array of strings and put 3 colors in
        String[] colors = {"red", "blue", "green"};
        //Print to screen the first item in the colors string
        System.out.println(colors[0]);
        
        //ArrayList Flexible Size, cna grow or shrink
        //Create an empty array that will hold string objects
        ArrayList<String> pets = new ArrayList<>();
        //Add the items to the pets list one by one
        pets.add("dog");
        pets.add("cat");
        //Print to screen the first item in the arraylist using the .get method
        System.out.println(pets.get(0));
    }
}
