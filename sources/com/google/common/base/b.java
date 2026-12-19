package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public abstract class b implements p<Character> {

    private static final class a extends e {
        static final a b = null;

        static {
            b = new a();
        }

        a() {
            super("CharMatcher.ascii()");
        }

        @Override // com.google.common.base.b
        public boolean g(char r2) {
            if (r2 > 127) goto L5;
            return true;
        L5:
            return false;
        }
    }

    /* JADX INFO: renamed from: com.google.common.base.b$b, reason: collision with other inner class name */
    static abstract class AbstractC0362b extends b {
        AbstractC0362b() {
        }

        @Override // com.google.common.base.p
        @Deprecated
        public /* bridge */ /* synthetic */ boolean apply(Character r1) {
            return super.b(r1);
        }
    }

    private static final class c extends AbstractC0362b {
        private final char a;
        private final char b;

        c(char r2, char r3) {
            if (r3 < r2) goto L5;
            boolean r0 = true;
        L6:
            o.d(r0);
            this.a = r2;
            this.b = r3;
            return;
        L5:
            r0 = false;
            goto L6
        }

        @Override // com.google.common.base.b
        public boolean g(char r2) {
            if (this.a <= r2) goto L5;
        L7:
            return false;
        L5:
            if (r2 > this.b) goto L7;
            return true;
        }

        public String toString() {
            String r0 = b.a(this.a);
            String r1 = b.a(this.b);
            StringBuilder r3 = new StringBuilder((String.valueOf(r0).length() + 27) + String.valueOf(r1).length());
            r3.append("CharMatcher.inRange('");
            r3.append(r0);
            r3.append("', '");
            r3.append(r1);
            r3.append("')");
            return r3.toString();
        }
    }

    private static final class d extends AbstractC0362b {
        private final char a;

        d(char r1) {
            this.a = r1;
        }

        @Override // com.google.common.base.b
        public boolean g(char r2) {
            if (r2 != this.a) goto L5;
            return true;
        L5:
            return false;
        }

        public String toString() {
            String r0 = b.a(this.a);
            StringBuilder r2 = new StringBuilder(String.valueOf(r0).length() + 18);
            r2.append("CharMatcher.is('");
            r2.append(r0);
            r2.append("')");
            return r2.toString();
        }
    }

    static abstract class e extends AbstractC0362b {
        private final String a;

        e(String r1) {
            this.a = (String) o.p(r1);
        }

        public final String toString() {
            return this.a;
        }
    }

    protected b() {
    }

    static /* synthetic */ String a(char r0) {
        return i(r0);
    }

    public static b c() {
        return a.b;
    }

    public static b d(char r1, char r2) {
        return new c(r1, r2);
    }

    public static b f(char r1) {
        return new d(r1);
    }

    private static String i(char r6) {
        char[] r0 = {'\\', 'u', 0, 0, 0, 0};
        int r1 = 0;
    L4:
        if (r1 >= 4) goto L7;
        r0[5 - r1] = "0123456789ABCDEF".charAt(r6 & 15);
        r6 = (char) (r6 >> 4);
        r1 = r1 + 1;
        goto L4
    L7:
        return String.copyValueOf(r0);
    }

    @Deprecated
    public boolean b(Character r1) {
        return g(r1.charValue());
    }

    public int e(CharSequence r3, int r4) {
        int r0 = r3.length();
        o.s(r4, r0);
    L3:
        if (r4 >= r0) goto L8;
        if (g(r3.charAt(r4)) == true) goto L6;
        r4 = r4 + 1;
        goto L3
    L6:
        return r4;
    L8:
        return -1;
    }

    public abstract boolean g(char r1);

    public boolean h(CharSequence r4) {
        int r0 = r4.length() - 1;
    L3:
        if (r0 < 0) goto L9;
        if (g(r4.charAt(r0)) == false) goto L6;
        r0 = r0 - 1;
        goto L3
    L6:
        return false;
    L9:
        return true;
    }
}
