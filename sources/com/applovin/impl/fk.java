package com.applovin.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/* JADX INFO: loaded from: classes.dex */
public class fk {
    private static final Comparator h = null;
    private static final Comparator i = null;
    private final int a;
    private final ArrayList b;
    private final b[] c;
    private int d;
    private int e;
    private int f;
    private int g;

    static /* synthetic */ class a {
    }

    private static class b {
        public int a;
        public int b;
        public float c;

        private b() {
        }

        /* synthetic */ b(a r1) {
            this();
        }
    }

    static {
        h = new ex();
        i = new fx();
    }

    public fk(int r1) {
        this.a = r1;
        this.c = new b[5];
        this.b = new ArrayList();
        this.d = -1;
    }

    private static /* synthetic */ int a(b r0, b r1) {
        return r0.a - r1.a;
    }

    private void a() {
        if (this.d == 1) goto L6;
        Collections.sort(this.b, h);
        this.d = 1;
        return;
    }

    private static /* synthetic */ int b(b r0, b r1) {
        return Float.compare(r0.c, r1.c);
    }

    private void b() {
        if (this.d == 0) goto L6;
        Collections.sort(this.b, i);
        this.d = 0;
        return;
    }

    public static /* synthetic */ int c(b r0, b r1) {
        return b(r0, r1);
    }

    public static /* synthetic */ int d(b r0, b r1) {
        return a(r0, r1);
    }

    public float a(float r5) {
        b();
        float r6 = r5 * this.f;
        int r0 = 0;
        int r1 = 0;
    L4:
        if (r0 >= this.b.size()) goto L11;
        b r2 = (b) this.b.get(r0);
        r1 = r1 + r2.b;
        if (r1 >= r6) goto L8;
        r0 = r0 + 1;
        goto L4
    L8:
        return r2.c;
    L11:
        if (this.b.isEmpty() == false) goto L13;
        return Float.NaN;
    L13:
        ArrayList r7 = this.b;
        return ((b) r7.get(r7.size() - 1)).c;
    }

    public void a(int r4, float r5) {
        a();
        int r0 = this.g;
        if (r0 <= 0) goto L5;
        b[] r1 = this.c;
        int r2 = r0 - 1;
        this.g = r2;
        b r3 = r1[r2];
    L6:
        int r6 = this.e;
        this.e = r6 + 1;
        r3.a = r6;
        r3.b = r4;
        r3.c = r5;
        this.b.add(r3);
        int r7 = this.f + r4;
    L7:
        this.f = r7;
    L8:
        int r8 = this.f;
        int r9 = this.a;
        if (r8 <= r9) goto L16;
        int r10 = r8 - r9;
        b r11 = (b) this.b.get(0);
        int r12 = r11.b;
        if (r12 > r10) goto L15;
        this.f -= r12;
        this.b.remove(0);
        int r13 = this.g;
        if (r13 >= 5) goto L8;
        b[] r14 = this.c;
        this.g = r13 + 1;
        r14[r13] = r11;
        goto L8
    L15:
        r11.b = r12 - r10;
        r7 = this.f - r10;
        goto L7
    L16:
        return;
    L5:
        r3 = new b(null);
        goto L6
    }

    public void c() {
        this.b.clear();
        this.d = -1;
        this.e = 0;
        this.f = 0;
    }
}
