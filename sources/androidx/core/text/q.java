package androidx.core.text;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class q {
    public static final p a = null;
    public static final p b = null;
    public static final p c = null;
    public static final p d = null;
    public static final p e = null;
    public static final p f = null;

    private static class a implements c {
        static final a b = null;
        private final boolean a;

        static {
            b = new a(true);
        }

        private a(boolean r1) {
            this.a = r1;
        }

        @Override // androidx.core.text.q.c
        public int a(CharSequence r5, int r6, int r7) {
            int r8 = r7 + r6;
            boolean r1 = false;
        L3:
            if (r6 >= r8) goto L16;
            int r2 = q.a(Character.getDirectionality(r5.charAt(r6)));
            if (r2 == 0) goto L12;
            if (r2 != 1) goto L15;
            if (this.a == false) goto L10;
        L14:
            r1 = true;
            goto L15
        L10:
            return 1;
        L15:
            r6 = r6 + 1;
            goto L3
        L12:
            if (this.a == false) goto L14;
            return 0;
        L16:
            if (r1 == true) goto L18;
            return 2;
        L18:
            return this.a ? 1 : 0;
        }
    }

    private static class b implements c {
        static final b a = null;

        static {
            a = new b();
        }

        private b() {
        }

        @Override // androidx.core.text.q.c
        public int a(CharSequence r3, int r4, int r5) {
            int r6 = r5 + r4;
            int r1 = 2;
        L3:
            if (r4 >= r6) goto L6;
            if (r1 != 2) goto L6;
            r1 = q.b(Character.getDirectionality(r3.charAt(r4)));
            r4 = r4 + 1;
        L6:
            return r1;
        }
    }

    private interface c {
        int a(CharSequence r1, int r2, int r3);
    }

    private static abstract class d implements p {
        private final c a;

        d(c r1) {
            this.a = r1;
        }

        private boolean b(CharSequence r2, int r3, int r4) {
            int r5 = this.a.a(r2, r3, r4);
            if (r5 == 0) goto L9;
            if (r5 != 1) goto L6;
            return false;
        L6:
            return a();
        L9:
            return true;
        }

        protected abstract boolean a();

        @Override // androidx.core.text.p
        public boolean isRtl(CharSequence r2, int r3, int r4) {
            if (r2 == null) goto L14;
            if (r3 < 0) goto L14;
            if (r4 < 0) goto L14;
            if ((r2.length() - r4) < r3) goto L14;
            if (this.a != null) goto L12;
            return a();
        L12:
            return b(r2, r3, r4);
        L14:
            throw new IllegalArgumentException();
        }
    }

    private static class e extends d {
        private final boolean b;

        e(c r1, boolean r2) {
            super(r1);
            this.b = r2;
        }

        @Override // androidx.core.text.q.d
        protected boolean a() {
            return this.b;
        }
    }

    private static class f extends d {
        static final f b = null;

        static {
            b = new f();
        }

        f() {
            super(null);
        }

        @Override // androidx.core.text.q.d
        protected boolean a() {
            if (r.a(Locale.getDefault()) == 1) goto L7;
            return false;
        L7:
            return true;
        }
    }

    static {
        a = new e(null, false);
        b = new e(null, true);
        b r1 = b.a;
        c = new e(r1, false);
        d = new e(r1, true);
        e = new e(a.b, false);
        f = f.b;
    }

    static int a(int r1) {
        if (r1 == 0) goto L10;
        if (r1 != 1) goto L6;
        return 0;
    L6:
        if (r1 == 2) goto L11;
        return 2;
    L11:
        return 0;
    L10:
        return 1;
    }

    static int b(int r2) {
        if (r2 == 0) goto L11;
        if (r2 != 1) goto L6;
        return 0;
    L6:
        if (r2 == 2) goto L12;
        switch(r2) {
            case 14: goto L11;
            case 15: goto L11;
            case 16: goto L13;
            case 17: goto L13;
            default: goto L8;
        };
    L8:
        return 2;
    L13:
        return 0;
    L12:
        return 0;
    L11:
        return 1;
    }
}
