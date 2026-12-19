package com.yy.hiyo.channel.utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class c {
    public static ArrayList a(List r5, List r6) {
        ArrayList r0 = new ArrayList();
        Iterator r1 = r6.iterator();
    L4:
        if (r1.hasNext() == false) goto L8;
        Object r2 = r1.next();
        if (r5.indexOf(r2) != (-1)) goto L4;
        r0.add(r2);
        goto L4
    L8:
        Iterator r7 = r5.iterator();
    L10:
        if (r7.hasNext() == false) goto L16;
        Object r3 = r7.next();
        if (r6.indexOf(r3) != (-1)) goto L10;
        if (r0.contains(r3) == true) goto L10;
        r0.add(r3);
        goto L10
    L16:
        return r0;
    }
}
