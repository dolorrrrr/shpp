package com.shpp.p2p.cs.dbelinskyi.assignment3;

import com.shpp.cs.a.console.TextProgram;

import java.util.Arrays;

public class Assignment3Part1 extends TextProgram {

    public void run() {
        int []sum = new int[7];
        for (int i = 0; i < 7; i++) {
            sum[i] = readInt("How many munites did you do on day " + (i + 1) + "? ");
        }

    }
}
