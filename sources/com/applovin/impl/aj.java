package com.applovin.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class aj extends wl {
    private long b;
    private long[] c;
    private long[] d;

    public aj() {
        super(new g7());
        this.b = -9223372036854775807L;
        this.c = new long[0];
        this.d = new long[0];
    }

    private static Object a(yg r1, int r2) {
        if (r2 == 8) goto L30;
        if (r2 == 10) goto L28;
        if (r2 == 11) goto L26;
        if (r2 == 0) goto L24;
        if (r2 == 1) goto L22;
        if (r2 == 2) goto L20;
        if (r2 == 3) goto L18;
        return null;
    L18:
        return f(r1);
    L20:
        return h(r1);
    L22:
        return b(r1);
    L24:
        return d(r1);
    L26:
        return c(r1);
    L28:
        return g(r1);
    L30:
        return e(r1);
    }

    private static Boolean b(yg r1) {
        boolean r0 = true;
        if (r1.w() == 1) goto L7;
        r0 = false;
    L7:
        return Boolean.valueOf(r0);
    }

    private static Date c(yg r3) {
        Date r0 = new Date((long) d(r3).doubleValue());
        r3.g(2);
        return r0;
    }

    private static Double d(yg r2) {
        return Double.valueOf(Double.longBitsToDouble(r2.s()));
    }

    private static HashMap e(yg r5) {
        int r0 = r5.A();
        HashMap r1 = new HashMap(r0);
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        String r3 = h(r5);
        Object r4 = a(r5, i(r5));
        if (r4 == null) goto L7;
        r1.put(r3, r4);
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        return r1;
    }

    private static HashMap f(yg r4) {
        HashMap r0 = new HashMap();
    L3:
        String r1 = h(r4);
        int r2 = i(r4);
        if (r2 == 9) goto L5;
        Object r3 = a(r4, r2);
        if (r3 == null) goto L3;
        r0.put(r1, r3);
        goto L3
    L5:
        return r0;
    }

    private static ArrayList g(yg r4) {
        int r0 = r4.A();
        ArrayList r1 = new ArrayList(r0);
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        Object r3 = a(r4, i(r4));
        if (r3 == null) goto L7;
        r1.add(r3);
    L7:
        r2 = r2 + 1;
        goto L3
    L8:
        return r1;
    }

    private static String h(yg r3) {
        int r0 = r3.C();
        int r1 = r3.d();
        r3.g(r0);
        return new String(r3.c(), r1, r0);
    }

    private static int i(yg r0) {
        return r0.w();
    }

    public long a() {
        return this.b;
    }

    @Override // com.applovin.impl.wl
    protected boolean a(yg r1) {
        return true;
    }

    @Override // com.applovin.impl.wl
    protected boolean b(yg r10, long r11) {
        if (i(r10) == 2) goto L6;
        return false;
    L6:
        if ("onMetaData".equals(h(r10)) == true) goto L9;
        return false;
    L9:
        if (i(r10) == 8) goto L11;
        return false;
    L11:
        HashMap r12 = e(r10);
        Object r13 = r12.get("duration");
        if ((r13 instanceof Double) == false) goto L16;
        double r3 = ((Double) r13).doubleValue();
        if (r3 <= 0.0d) goto L16;
        this.b = (long) (r3 * 1000000.0d);
    L16:
        Object r14 = r12.get("keyframes");
        if ((r14 instanceof Map) == false) goto L30;
        Map r15 = (Map) r14;
        Object r16 = r15.get("filepositions");
        Object r17 = r15.get("times");
        if ((r16 instanceof List) == false) goto L30;
        if ((r17 instanceof List) == false) goto L30;
        List r18 = (List) r16;
        List r19 = (List) r17;
        int r0 = r19.size();
        this.c = new long[r0];
        this.d = new long[r0];
        int r4 = 0;
    L23:
        if (r4 >= r0) goto L30;
        Object r5 = r18.get(r4);
        Object r6 = r19.get(r4);
        if ((r6 instanceof Double) == false) goto L29;
        if ((r5 instanceof Double) == false) goto L29;
        this.c[r4] = (long) (((Double) r6).doubleValue() * 1000000.0d);
        this.d[r4] = ((Double) r5).longValue();
        r4 = r4 + 1;
    L29:
        this.c = new long[0];
        this.d = new long[0];
    L30:
        return false;
    }

    public long[] b() {
        return this.d;
    }

    public long[] c() {
        return this.c;
    }
}
