package com.xiaomi.push.service;

import android.util.Pair;
import com.xiaomi.push.dc;
import com.xiaomi.push.dd;
import com.xiaomi.push.de;
import com.xiaomi.push.dg;
import com.xiaomi.push.dr;
import com.xiaomi.push.ds;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class au {
    public static int a(at r2, dc r3) {
        int r1 = 1;
        if (av.a[r3.ordinal()] == 1) goto L6;
        r1 = 0;
    L6:
        return r2.a(r3, r1);
    }

    private static List<Pair<Integer, Object>> a(List<dg> r7, boolean r8) {
        if (com.xiaomi.push.k.a(r7) == false) goto L5;
        return null;
    L5:
        ArrayList r0 = new ArrayList();
        Iterator<dg> r9 = r7.iterator();
    L7:
        if (r9.hasNext() == false) goto L29;
        dg r2 = r9.next();
        int r3 = r2.a();
        dd r4 = dd.a(r2.b());
        if (r4 == null) goto L7;
        if (r8 == false) goto L15;
        if (r2.f304a == false) goto L15;
        r0.add(new Pair(Integer.valueOf(r3), null));
    L15:
        int r5 = av.b[r4.ordinal()];
        if (r5 != 1) goto L18;
        Pair r6 = new Pair(Integer.valueOf(r3), Integer.valueOf(r2.c()));
    L28:
        r0.add(r6);
        goto L7
    L18:
        if (r5 != 2) goto L20;
        r6 = new Pair(Integer.valueOf(r3), Long.valueOf(r2.m449a()));
        goto L28
    L20:
        if (r5 != 3) goto L22;
        r6 = new Pair(Integer.valueOf(r3), r2.m450a());
        goto L28
    L22:
        if (r5 == 4) goto L24;
        r6 = null;
        goto L28
    L24:
        r6 = new Pair(Integer.valueOf(r3), Boolean.valueOf(r2.g()));
        goto L28
    L29:
        return r0;
    }

    public static void a(at r1, dr r2) {
        r1.a(a(r2.a(), true));
        r1.b();
    }

    public static void a(at r6, ds r7) {
        ArrayList r0 = new ArrayList();
        ArrayList r1 = new ArrayList();
        Iterator<de> r8 = r7.a().iterator();
    L4:
        if (r8.hasNext() == false) goto L8;
        de r2 = r8.next();
        r0.add(new Pair(r2.m445a(), Integer.valueOf(r2.a())));
        List<Pair<Integer, Object>> r3 = a(r2.f296a, false);
        if (com.xiaomi.push.k.a(r3) == true) goto L4;
        r1.addAll(r3);
        goto L4
    L8:
        r6.a(r0, r1);
        r6.b();
    }
}
