package org.apache.commons.lang3.text;

import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
public abstract class b {
    private static final b a = null;
    private static final b b = null;
    private static final b c = null;
    private static final b d = null;
    private static final b e = null;
    private static final b f = null;
    private static final b g = null;
    private static final b h = null;
    private static final b i = null;

    static final class a extends b {
        private final char j;

        a(char r1) {
            this.j = r1;
        }

        @Override // org.apache.commons.lang3.text.b
        public int d(char[] r1, int r2, int r3, int r4) {
            if (this.j != r1[r2]) goto L5;
            return 1;
        L5:
            return 0;
        }
    }

    /* JADX INFO: renamed from: org.apache.commons.lang3.text.b$b, reason: collision with other inner class name */
    static final class C2817b extends b {
        private final char[] j;

        C2817b(char[] r1) {
            char[] r2 = (char[]) r1.clone();
            this.j = r2;
            Arrays.sort(r2);
        }

        @Override // org.apache.commons.lang3.text.b
        public int d(char[] r1, int r2, int r3, int r4) {
            if (Arrays.binarySearch(this.j, r1[r2]) < 0) goto L5;
            return 1;
        L5:
            return 0;
        }
    }

    static final class c extends b {
        c() {
        }

        @Override // org.apache.commons.lang3.text.b
        public int d(char[] r1, int r2, int r3, int r4) {
            return 0;
        }
    }

    static final class d extends b {
        d() {
        }

        @Override // org.apache.commons.lang3.text.b
        public int d(char[] r1, int r2, int r3, int r4) {
            if (r1[r2] > ' ') goto L5;
            return 1;
        L5:
            return 0;
        }
    }

    static {
        a = new a(',');
        b = new a('\t');
        c = new a(' ');
        d = new C2817b(" \t\n\r\f".toCharArray());
        e = new d();
        f = new a('\'');
        g = new a('\"');
        h = new C2817b("'\"".toCharArray());
        i = new c();
    }

    protected b() {
    }

    public static b a() {
        return a;
    }

    public static b b() {
        return g;
    }

    public static b e() {
        return i;
    }

    public static b f() {
        return d;
    }

    public static b g() {
        return b;
    }

    public static b h() {
        return e;
    }

    public int c(char[] r3, int r4) {
        return d(r3, r4, 0, r3.length);
    }

    public abstract int d(char[] r1, int r2, int r3, int r4);
}
