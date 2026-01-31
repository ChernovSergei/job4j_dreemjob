package ru.job4j.dreamjob.test;

import java.util.Iterator;
import java.util.ArrayList;

public class Tree implements Comparable<Tree>{
    Integer height;
    Tree(Integer height) {
        this.height = height;
    }

    @Override
    public int compareTo(Tree o) {
        return height - o.height;
    }
}
