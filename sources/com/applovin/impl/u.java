package com.applovin.impl;

import android.net.Uri;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class u implements m2 {
    public static final u h = null;
    private static final a i = null;
    public static final m2.a j = null;
    public final Object a;
    public final int b;
    public final long c;
    public final long d;
    public final int f;
    private final a[] g;

    public static final class a implements m2 {
        public static final m2.a i = null;
        public final long a;
        public final int b;
        public final Uri[] c;
        public final int[] d;
        public final long[] f;
        public final long g;
        public final boolean h;

        static {
            i = new x70();
        }

        public a(long r12) {
            this(r12, -1, new int[0], new Uri[0], new long[0], 0, false);
        }

        private a(long r3, int r5, int[] r6, Uri[] r7, long[] r8, long r9, boolean r11) {
            if (r6.length != r7.length) goto L5;
            boolean r0 = true;
        L6:
            a1.a(r0);
            this.a = r3;
            this.b = r5;
            this.d = r6;
            this.c = r7;
            this.f = r8;
            this.g = r9;
            this.h = r11;
            return;
        L5:
            r0 = false;
            goto L6
        }

        private static a a(Bundle r12) {
            long r3 = r12.getLong(b(0));
            int r5 = r12.getInt(b(1), -1);
            ArrayList r1 = r12.getParcelableArrayList(b(2));
            int[] r2 = r12.getIntArray(b(3));
            long[] r6 = r12.getLongArray(b(4));
            long r9 = r12.getLong(b(5));
            boolean r11 = r12.getBoolean(b(6));
            if (r2 != null) goto L5;
            r2 = new int[0];
        L5:
            int[] r7 = r2;
            if (r1 != null) goto L8;
            Uri[] r4 = new Uri[0];
        L9:
            if (r6 != null) goto L11;
            long[] r8 = new long[0];
        L13:
            return new a(r3, r5, r7, r4, r8, r9, r11);
        L11:
            r8 = r6;
            goto L13
        L8:
            r4 = (Uri[]) r1.toArray(new Uri[0]);
            goto L9
        }

        private static int[] a(int[] r2, int r3) {
            int r0 = r2.length;
            int r4 = Math.max(r3, r0);
            int[] r5 = Arrays.copyOf(r2, r4);
            Arrays.fill(r5, r0, r4, 0);
            return r5;
        }

        private static long[] a(long[] r3, int r4) {
            int r0 = r3.length;
            int r5 = Math.max(r4, r0);
            long[] r6 = Arrays.copyOf(r3, r5);
            Arrays.fill(r6, r0, r5, -9223372036854775807L);
            return r6;
        }

        public static /* synthetic */ a b(Bundle r0) {
            return a(r0);
        }

        private static String b(int r1) {
            return Integer.toString(r1, 36);
        }

        public int a() {
            return a(-1);
        }

        public int a(int r4) {
            int r5 = r4 + 1;
        L3:
            int[] r1 = this.d;
            if (r5 >= r1.length) goto L12;
            if (this.h == true) goto L12;
            int r2 = r1[r5];
            if (r2 == 0) goto L12;
            if (r2 == 1) goto L12;
            r5 = r5 + 1;
        L12:
            return r5;
        }

        public boolean b() {
            if (this.b != (-1)) goto L5;
            return true;
        L5:
            int r2 = 0;
        L7:
            if (r2 >= this.b) goto L14;
            int r3 = this.d[r2];
            if (r3 == 0) goto L13;
            if (r3 == 1) goto L13;
            r2 = r2 + 1;
        L13:
            return true;
        L14:
            return false;
        }

        public a c(int r12) {
            int[] r5 = a(this.d, r12);
            long[] r7 = a(this.f, r12);
            Uri[] r6 = (Uri[]) Arrays.copyOf(this.c, r12);
            return new a(this.a, r12, r5, r6, r7, this.g, this.h);
        }

        public boolean c() {
            if (this.b != (-1)) goto L5;
        L8:
            return true;
        L5:
            if (a() < this.b) goto L8;
            return false;
        }

        public boolean equals(Object r8) {
            if (this != r8) goto L6;
            return true;
        L6:
            if (r8 != null) goto L8;
        L27:
            return false;
        L8:
            if (a.class != r8.getClass()) goto L27;
            a r9 = (a) r8;
            if (this.a == r9.a) goto L13;
        L25:
            return false;
        L13:
            if (this.b != r9.b) goto L25;
            if (Arrays.equals(this.c, r9.c) == false) goto L25;
            if (Arrays.equals(this.d, r9.d) == false) goto L25;
            if (Arrays.equals(this.f, r9.f) == false) goto L25;
            if (this.g != r9.g) goto L25;
            if (this.h != r9.h) goto L25;
            return true;
        }

        public int hashCode() {
            int r0 = this.b * 31;
            long r1 = this.a;
            int r2 = (((((((r0 + ((int) (r1 ^ (r1 >>> 32)))) * 31) + Arrays.hashCode(this.c)) * 31) + Arrays.hashCode(this.d)) * 31) + Arrays.hashCode(this.f)) * 31;
            long r3 = this.g;
            return ((r2 + ((int) (r3 ^ (r3 >>> 32)))) * 31) + (this.h ? 1 : 0);
        }
    }

    static {
        h = new u(null, new a[0], 0, -9223372036854775807L, 0);
        i = new a(0).c(0);
        j = new w70();
    }

    private u(Object r1, a[] r2, long r3, long r5, int r7) {
        this.a = r1;
        this.c = r3;
        this.d = r5;
        this.b = r2.length + r7;
        this.g = r2;
        this.f = r7;
    }

    private static u a(Bundle r11) {
        ArrayList r0 = r11.getParcelableArrayList(b(1));
        int r1 = 0;
        if (r0 != null) goto L5;
        a[] r5 = new a[0];
    L11:
        return new u(null, r5, r11.getLong(b(2), 0), r11.getLong(b(3), -9223372036854775807L), r11.getInt(b(4)));
    L5:
        a[] r2 = new a[r0.size()];
    L7:
        if (r1 >= r0.size()) goto L9;
        r2[r1] = (a) a.i.a((Bundle) r0.get(r1));
        r1 = r1 + 1;
        goto L7
    L9:
        r5 = r2;
        goto L11
    }

    private boolean a(long r7, long r9, int r11) {
        if (r7 != Long.MIN_VALUE) goto L5;
        return false;
    L5:
        long r3 = a(r11).a;
        if (r3 != Long.MIN_VALUE) goto L14;
        if (r9 != (-9223372036854775807L)) goto L10;
    L11:
        return true;
    L10:
        if (r7 < r9) goto L11;
        return false;
    L14:
        if (r7 >= r3) goto L18;
        return true;
    L18:
        return false;
    }

    public static /* synthetic */ u b(Bundle r0) {
        return a(r0);
    }

    private static String b(int r1) {
        return Integer.toString(r1, 36);
    }

    public int a(long r7, long r9) {
        if (r7 != Long.MIN_VALUE) goto L5;
        return -1;
    L5:
        if (r9 != (-9223372036854775807L)) goto L7;
    L9:
        int r10 = this.f;
    L11:
        if (r10 >= this.b) goto L20;
        if (a(r10).a == Long.MIN_VALUE) goto L17;
        if (a(r10).a > r7) goto L17;
    L18:
        r10 = r10 + 1;
    L17:
        if (a(r10).c() == false) goto L18;
    L20:
        if (r10 < this.b) goto L22;
        return -1;
    L22:
        return r10;
    L7:
        if (r7 < r9) goto L9;
        return -1;
    }

    public a a(int r3) {
        int r0 = this.f;
        if (r3 >= r0) goto L6;
        return i;
    L6:
        return this.g[r3 - r0];
    }

    public int b(long r8, long r10) {
        int r0 = this.b - 1;
    L3:
        if (r0 < 0) goto L7;
        if (a(r8, r10, r0) == false) goto L7;
        r0 = r0 - 1;
    L7:
        if (r0 >= 0) goto L9;
    L11:
        return -1;
    L9:
        if (a(r0).b() == false) goto L11;
        return r0;
    }

    public boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if (r8 != null) goto L8;
    L25:
        return false;
    L8:
        if (u.class != r8.getClass()) goto L25;
        u r9 = (u) r8;
        if (yp.a(this.a, r9.a) == true) goto L13;
    L23:
        return false;
    L13:
        if (this.b != r9.b) goto L23;
        if (this.c != r9.c) goto L23;
        if (this.d != r9.d) goto L23;
        if (this.f != r9.f) goto L23;
        if (Arrays.equals(this.g, r9.g) == false) goto L23;
        return true;
    }

    public int hashCode() {
        int r0 = this.b * 31;
        Object r1 = this.a;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return ((((((((r0 + r2) * 31) + ((int) this.c)) * 31) + ((int) this.d)) * 31) + this.f) * 31) + Arrays.hashCode(this.g);
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append("AdPlaybackState(adsId=");
        r0.append(this.a);
        r0.append(", adResumePositionUs=");
        r0.append(this.c);
        r0.append(", adGroups=[");
        int r2 = 0;
    L4:
        if (r2 >= this.g.length) goto L31;
        r0.append("adGroup(timeUs=");
        r0.append(this.g[r2].a);
        r0.append(", ads=[");
        int r3 = 0;
    L7:
        if (r3 >= this.g[r2].d.length) goto L27;
        r0.append("ad(state=");
        int r5 = this.g[r2].d[r3];
        if (r5 == 0) goto L22;
        if (r5 != 1) goto L12;
        char r6 = 'R';
    L23:
        r0.append(r6);
        r0.append(", durationUs=");
        r0.append(this.g[r2].f[r3]);
        r0.append(')');
        if (r3 >= (this.g[r2].d.length - 1)) goto L26;
        r0.append(", ");
    L26:
        r3 = r3 + 1;
        goto L7
    L12:
        if (r5 != 2) goto L14;
        r6 = 'S';
        goto L23
    L14:
        if (r5 != 3) goto L16;
        r6 = 'P';
        goto L23
    L16:
        if (r5 == 4) goto L18;
        r6 = '?';
        goto L23
    L18:
        r6 = '!';
        goto L23
    L22:
        r6 = '_';
        goto L23
    L27:
        r0.append("])");
        if (r2 >= (this.g.length - 1)) goto L30;
        r0.append(", ");
    L30:
        r2 = r2 + 1;
        goto L4
    L31:
        r0.append("])");
        return r0.toString();
    }
}
