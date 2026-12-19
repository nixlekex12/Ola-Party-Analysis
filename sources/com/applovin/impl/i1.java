package com.applovin.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
abstract class i1 {
    public final int a;

    static final class a extends i1 {
        public final long b;
        public final List c;
        public final List d;

        public a(int r1, long r2) {
            super(r1);
            this.b = r2;
            this.c = new ArrayList();
            this.d = new ArrayList();
        }

        public void a(a r2) {
            this.d.add(r2);
        }

        public void a(b r2) {
            this.c.add(r2);
        }

        public a d(int r5) {
            int r0 = this.d.size();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L8;
            a r2 = (a) this.d.get(r1);
            if (r2.a == r5) goto L6;
            r1 = r1 + 1;
            goto L3
        L6:
            return r2;
        L8:
            return null;
        }

        public b e(int r5) {
            int r0 = this.c.size();
            int r1 = 0;
        L3:
            if (r1 >= r0) goto L8;
            b r2 = (b) this.c.get(r1);
            if (r2.a == r5) goto L6;
            r1 = r1 + 1;
            goto L3
        L6:
            return r2;
        L8:
            return null;
        }

        @Override // com.applovin.impl.i1
        public String toString() {
            return i1.a(this.a) + " leaves: " + Arrays.toString(this.c.toArray()) + " containers: " + Arrays.toString(this.d.toArray());
        }
    }

    static final class b extends i1 {
        public final yg b;

        public b(int r1, yg r2) {
            super(r1);
            this.b = r2;
        }
    }

    public i1(int r1) {
        this.a = r1;
    }

    public static String a(int r2) {
        return "" + ((char) ((r2 >> 24) & 255)) + ((char) ((r2 >> 16) & 255)) + ((char) ((r2 >> 8) & 255)) + ((char) (r2 & 255));
    }

    public static int b(int r1) {
        return r1 & 16777215;
    }

    public static int c(int r0) {
        return (r0 >> 24) & 255;
    }

    public String toString() {
        return a(this.a);
    }
}
