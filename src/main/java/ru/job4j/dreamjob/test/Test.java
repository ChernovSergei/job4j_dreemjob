package ru.job4j.dreamjob.test;

import java.util.HashMap;
import java.util.Hashtable;
import java.util.HashSet;
import java.util.Collection;
import java.util.Iterator;
import java.lang.Iterable;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Vector;
import java.util.Stack;
import java.util.TreeSet;
import java.util.Comparator;
import java.util.ListIterator;
import java.util.Set;
import java.util.TreeMap;
import java.util.EnumSet;
import java.util.List;

public class Test {

   public static <T> void printResult(Collection<T> myResult) {
      myResult.forEach(System.out::println);
   }

   public static void main (String [] args) {
      ArrayList<Integer> myList = new ArrayList<>();
      for (int i = 0; i < 14; i++) {
         myList.add(i);
      }
      System.out.println(myList.get(0));
      for (int i = 13; i >= 0; i--) {
         myList.remove(i);
      }
   }
}
