package com.applovin.impl;

import android.util.SparseArray;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface ep {

    public static final class a {
        public final String a;
        public final int b;
        public final byte[] c;

        public a(String r1, int r2, byte[] r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    public static final class b {
        public final int a;
        public final String b;
        public final List c;
        public final byte[] d;

        public b(int r1, String r2, List r3, byte[] r4) {
            this.a = r1;
            this.b = r2;
            if (r3 != null) goto L5;
            List r5 = Collections.emptyList();
        L6:
            this.c = r5;
            this.d = r4;
            return;
        L5:
            r5 = Collections.unmodifiableList(r3);
            goto L6
        }
    }

    public interface c {
        SparseArray a();

        ep a(int r1, b r2);
    }

    public static final class d {
        private final String a;
        private final int b;
        private final int c;
        private int d;
        private String e;

        public d(int r2, int r3) {
            this(Integer.MIN_VALUE, r2, r3);
        }

        public d(int r4, int r5, int r6) {
            if (r4 == Integer.MIN_VALUE) goto L5;
            String r7 = r4 + "/";
        L6:
            this.a = r7;
            this.b = r5;
            this.c = r6;
            this.d = Integer.MIN_VALUE;
            this.e = "";
            return;
        L5:
            r7 = "";
            goto L6
        }

        private void d() {
            if (this.d == Integer.MIN_VALUE) goto L6;
            return;
        L6:
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
        }

        public void a() {
            int r0 = this.d;
            if (r0 != Integer.MIN_VALUE) goto L5;
            int r1 = this.b;
        L6:
            this.d = r1;
            this.e = this.a + this.d;
            return;
        L5:
            r1 = r0 + this.c;
            goto L6
        }

        public String b() {
            d();
            return this.e;
        }

        public int c() {
            d();
            return this.d;
        }
    }

    void a();

    void a(io r1, k8 r2, d r3);

    void a(yg r1, int r2);
}
