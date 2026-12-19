package androidx.core.text;

import android.text.SpannableStringBuilder;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    static final p d = null;
    private static final String e = null;
    private static final String f = null;
    static final a g = null;
    static final a h = null;
    private final boolean a;
    private final int b;
    private final p c;

    /* JADX INFO: renamed from: androidx.core.text.a$a, reason: collision with other inner class name */
    public static final class C0047a {
        private boolean a;
        private int b;
        private p c;

        public C0047a() {
            c(a.e(Locale.getDefault()));
        }

        private static a b(boolean r0) {
            if (r0 == false) goto L5;
            return a.h;
        L5:
            return a.g;
        }

        private void c(boolean r1) {
            this.a = r1;
            this.c = a.d;
            this.b = 2;
        }

        public a a() {
            if (this.b != 2) goto L9;
            if (this.c != a.d) goto L9;
            return b(this.a);
        L9:
            return new a(this.a, this.b, this.c);
        }
    }

    private static class b {
        private static final byte[] f = null;
        private final CharSequence a;
        private final boolean b;
        private final int c;
        private int d;
        private char e;

        static {
            f = new byte[1792];
            int r1 = 0;
        L3:
            if (r1 >= 1792) goto L5;
            f[r1] = Character.getDirectionality(r1);
            r1 = r1 + 1;
            goto L3
        }

        b(CharSequence r1, boolean r2) {
            this.a = r1;
            this.b = r2;
            this.c = r1.length();
        }

        private static byte c(char r1) {
            if (r1 >= 1792) goto L6;
            return f[r1];
        L6:
            return Character.getDirectionality(r1);
        }

        private byte f() {
            int r0 = this.d;
        L3:
            int r1 = this.d;
            if (r1 <= 0) goto L10;
            CharSequence r3 = this.a;
            int r2 = r1 - 1;
            this.d = r2;
            char r4 = r3.charAt(r2);
            this.e = r4;
            if (r4 == '&') goto L7;
            if (r4 != ';') goto L3;
        L7:
            return 12;
        L10:
            this.d = r0;
            this.e = ';';
            return 13;
        }

        private byte g() {
        L2:
            int r0 = this.d;
            if (r0 >= this.c) goto L7;
            CharSequence r1 = this.a;
            this.d = r0 + 1;
            char r2 = r1.charAt(r0);
            this.e = r2;
            if (r2 != ';') goto L2;
            return 12;
        L7:
            return 12;
        }

        private byte h() {
            int r0 = this.d;
        L3:
            int r1 = this.d;
            if (r1 <= 0) goto L20;
            CharSequence r3 = this.a;
            int r2 = r1 - 1;
            this.d = r2;
            char r4 = r3.charAt(r2);
            this.e = r4;
            if (r4 == '<') goto L7;
            if (r4 == '>') goto L20;
            if (r4 == '\"') goto L15;
            if (r4 != '\'') goto L3;
        L15:
            int r5 = this.d;
            if (r5 <= 0) goto L3;
            CharSequence r6 = this.a;
            int r7 = r5 - 1;
            this.d = r7;
            char r8 = r6.charAt(r7);
            this.e = r8;
            if (r8 == r4) goto L3;
        L7:
            return 12;
        L20:
            this.d = r0;
            this.e = '>';
            return 13;
        }

        private byte i() {
            int r0 = this.d;
        L3:
            int r1 = this.d;
            if (r1 >= this.c) goto L18;
            CharSequence r2 = this.a;
            this.d = r1 + 1;
            char r3 = r2.charAt(r1);
            this.e = r3;
            if (r3 == '>') goto L7;
            if (r3 == '\"') goto L13;
            if (r3 != '\'') goto L3;
        L13:
            int r4 = this.d;
            if (r4 >= this.c) goto L3;
            CharSequence r5 = this.a;
            this.d = r4 + 1;
            char r6 = r5.charAt(r4);
            this.e = r6;
            if (r6 == r3) goto L3;
        L7:
            return 12;
        L18:
            this.d = r0;
            this.e = '<';
            return 13;
        }

        byte a() {
            char r0 = this.a.charAt(this.d - 1);
            this.e = r0;
            if (Character.isLowSurrogate(r0) == false) goto L6;
            int r1 = Character.codePointBefore(this.a, this.d);
            this.d -= Character.charCount(r1);
            return Character.getDirectionality(r1);
        L6:
            this.d--;
            byte r2 = c(this.e);
            if (this.b == false) goto L15;
            char r3 = this.e;
            if (r3 != '>') goto L12;
            return h();
        L12:
            if (r3 == ';') goto L14;
            return r2;
        L14:
            return f();
        L15:
            return r2;
        }

        byte b() {
            char r0 = this.a.charAt(this.d);
            this.e = r0;
            if (Character.isHighSurrogate(r0) == false) goto L6;
            int r1 = Character.codePointAt(this.a, this.d);
            this.d += Character.charCount(r1);
            return Character.getDirectionality(r1);
        L6:
            this.d++;
            byte r2 = c(this.e);
            if (this.b == false) goto L15;
            char r3 = this.e;
            if (r3 != '<') goto L12;
            return i();
        L12:
            if (r3 == '&') goto L14;
            return r2;
        L14:
            return g();
        L15:
            return r2;
        }

        int d() {
            this.d = 0;
            int r3 = 0;
            int r4 = 0;
            int r5 = 0;
        L4:
            if (this.d >= this.c) goto L23;
            if (r3 != 0) goto L23;
            byte r6 = b();
            if (r6 == 0) goto L20;
            if (r6 == 1) goto L18;
            if (r6 == 2) goto L18;
            if (r6 == 9) goto L4;
            switch(r6) {
                case 14: goto L17;
                case 15: goto L17;
                case 16: goto L16;
                case 17: goto L16;
                case 18: goto L15;
                default: goto L22;
            };
        L16:
            r5 = r5 + 1;
            r4 = 1;
            goto L4
        L17:
            r5 = r5 + 1;
            r4 = -1;
        L22:
            r3 = r5;
            goto L4
        L15:
            r5 = r5 - 1;
            r4 = 0;
        L18:
            if (r5 != 0) goto L22;
            return 1;
        L20:
            if (r5 != 0) goto L22;
            return -1;
        L23:
            if (r3 != 0) goto L25;
            return 0;
        L25:
            if (r4 == 0) goto L28;
            return r4;
        L28:
            if (this.d <= 0) goto L38;
            switch(a()) {
                case 14: goto L35;
                case 15: goto L35;
                case 16: goto L33;
                case 17: goto L33;
                case 18: goto L32;
                default: goto L28;
            };
        L32:
            r5 = r5 + 1;
            goto L28
        L33:
            if (r3 == r5) goto L34;
        L37:
            r5 = r5 - 1;
            goto L28
        L34:
            return 1;
        L35:
            if (r3 != r5) goto L37;
            return -1;
        L38:
            return 0;
        }

        int e() {
            this.d = this.c;
            int r1 = 0;
            int r2 = 0;
        L4:
            if (this.d <= 0) goto L30;
            byte r3 = a();
            if (r3 != 0) goto L8;
            if (r1 == 0) goto L27;
            if (r2 != 0) goto L4;
        L29:
            r2 = r1;
            goto L4
        L27:
            return -1;
        L8:
            if (r3 == 1) goto L22;
            if (r3 == 2) goto L22;
            if (r3 == 9) goto L4;
            switch(r3) {
                case 14: goto L19;
                case 15: goto L19;
                case 16: goto L17;
                case 17: goto L17;
                case 18: goto L16;
                default: goto L14;
            };
        L16:
            r1 = r1 + 1;
            goto L4
        L17:
            if (r2 == r1) goto L18;
        L21:
            r1 = r1 - 1;
            goto L4
        L18:
            return 1;
        L19:
            if (r2 != r1) goto L21;
            return -1;
        L14:
            if (r2 != 0) goto L4;
        L22:
            if (r1 == 0) goto L23;
            if (r2 != 0) goto L4;
        L23:
            return 1;
        L30:
            return 0;
        }
    }

    static {
        p r0 = q.c;
        d = r0;
        e = Character.toString(8206);
        f = Character.toString(8207);
        g = new a(false, 2, r0);
        h = new a(true, 2, r0);
    }

    a(boolean r1, int r2, p r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    private static int a(CharSequence r2) {
        return new b(r2, false).d();
    }

    private static int b(CharSequence r2) {
        return new b(r2, false).e();
    }

    public static a c() {
        return new C0047a().a();
    }

    static boolean e(Locale r1) {
        if (r.a(r1) == 1) goto L7;
        return false;
    L7:
        return true;
    }

    private String f(CharSequence r3, p r4) {
        boolean r5 = r4.isRtl(r3, 0, r3.length());
        if (this.a == true) goto L10;
        if (r5 == true) goto L8;
        if (b(r3) != 1) goto L10;
    L8:
        return e;
    L10:
        if (this.a == false) goto L16;
        if (r5 == false) goto L15;
        if (b(r3) == (-1)) goto L15;
        return "";
    L15:
        return f;
    L16:
        return "";
    }

    private String g(CharSequence r3, p r4) {
        boolean r5 = r4.isRtl(r3, 0, r3.length());
        if (this.a == true) goto L10;
        if (r5 == true) goto L8;
        if (a(r3) != 1) goto L10;
    L8:
        return e;
    L10:
        if (this.a == false) goto L16;
        if (r5 == false) goto L15;
        if (a(r3) == (-1)) goto L15;
        return "";
    L15:
        return f;
    L16:
        return "";
    }

    public boolean d() {
        if ((this.b & 2) == 0) goto L5;
        return true;
    L5:
        return false;
    }

    public CharSequence h(CharSequence r3) {
        return i(r3, this.c, true);
    }

    public CharSequence i(CharSequence r3, p r4, boolean r5) {
        if (r3 != null) goto L5;
        return null;
    L5:
        boolean r6 = r4.isRtl(r3, 0, r3.length());
        SpannableStringBuilder r0 = new SpannableStringBuilder();
        if (d() == false) goto L13;
        if (r5 == false) goto L13;
        if (r6 == false) goto L10;
        p r1 = q.b;
    L11:
        r0.append(g(r3, r1));
        goto L13
    L10:
        r1 = q.a;
    L13:
        if (r6 == this.a) goto L18;
        if (r6 == false) goto L16;
        char r2 = 8235;
    L17:
        r0.append(r2);
        r0.append(r3);
        r0.append(8236);
    L19:
        if (r5 == false) goto L24;
        if (r6 == false) goto L22;
        p r7 = q.b;
    L23:
        r0.append(f(r3, r7));
        goto L24
    L22:
        r7 = q.a;
    L24:
        return r0;
    L16:
        r2 = 8234;
        goto L17
    L18:
        r0.append(r3);
        goto L19
    }

    public String j(String r3) {
        return k(r3, this.c, true);
    }

    public String k(String r1, p r2, boolean r3) {
        if (r1 != null) goto L6;
        return null;
    L6:
        return i(r1, r2, r3).toString();
    }
}
