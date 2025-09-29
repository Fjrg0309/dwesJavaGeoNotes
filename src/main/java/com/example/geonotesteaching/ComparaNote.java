package com.example.geonotesteaching;

import java.util.Comparator;

public class ComparaNote implements Comparator<Note> {

    @Override
    public int compare(Note n1, Note n2) {
        return n2.createdAt().compareTo(n1.createdAt());
    }

}
