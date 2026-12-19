package com.yy.hiyo.user.profile.utils;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class b {
    public static List a(List r3, List r4) {
        ArrayList r0 = new ArrayList();
        Iterator r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        Object r1 = r5.next();
        if (r3.contains(r1) == false) goto L4;
        r0.add(r1);
        goto L4
    L8:
        return r0;
    }
}
