package com.shpp.p2p.cs.dbelinskyi.assignment3;

import acm.graphics.GOval;
import com.shpp.cs.a.graphics.WindowProgram;



public class MyGraphicsProgram extends WindowProgram {

    public void run(){
        GOval o = new GOval(0,0,100,100);
        add(o);
    }

}