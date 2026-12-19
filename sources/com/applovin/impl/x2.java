package com.applovin.impl;

import android.graphics.Color;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import okio.Utf8;

/* JADX INFO: loaded from: classes.dex */
public final class x2 extends y2 {
    private final yg g;
    private final xg h;
    private int i;
    private final boolean j;
    private final int k;
    private final b[] l;
    private b m;
    private List n;
    private List o;
    private c p;
    private int q;

    private static final class a {
        private static final Comparator c = null;
        public final z4 a;
        public final int b;

        static {
            c = new o90();
        }

        public a(CharSequence r2, Layout.Alignment r3, float r4, int r5, int r6, float r7, int r8, float r9, boolean r10, int r11, int r12) {
            z4.b r13 = new z4.b().a(r2).b(r3).a(r4, r5).a(r6).b(r7).b(r8).d(r9);
            if (r10 == false) goto L5;
            r13.d(r11);
        L5:
            this.a = r13.a();
            this.b = r12;
        }

        private static /* synthetic */ int a(a r0, a r1) {
            return Integer.compare(r1.b, r0.b);
        }

        static /* synthetic */ Comparator a() {
            return c;
        }

        public static /* synthetic */ int b(a r0, a r1) {
            return a(r0, r1);
        }
    }

    private static final class b {
        private static final int[] A = null;
        private static final int[] B = null;
        private static final boolean[] C = null;
        private static final int[] D = null;
        private static final int[] E = null;
        private static final int[] F = null;
        private static final int[] G = null;
        public static final int w = 0;
        public static final int x = 0;
        public static final int y = 0;
        private static final int[] z = null;
        private final List a;
        private final SpannableStringBuilder b;
        private boolean c;
        private boolean d;
        private int e;
        private boolean f;
        private int g;
        private int h;
        private int i;
        private int j;
        private boolean k;
        private int l;
        private int m;
        private int n;
        private int o;
        private int p;
        private int q;
        private int r;
        private int s;
        private int t;
        private int u;
        private int v;

        static {
            w = a(2, 2, 2, 0);
            int r2 = a(0, 0, 0, 0);
            x = r2;
            int r4 = a(0, 0, 0, 3);
            y = r4;
            z = new int[]{0, 0, 0, 0, 0, 2, 0};
            A = new int[]{0, 0, 0, 0, 0, 0, 2};
            B = new int[]{3, 3, 3, 3, 3, 3, 1};
            C = new boolean[]{false, false, false, true, true, true, false};
            D = new int[]{r2, r4, r2, r2, r4, r2, r2};
            E = new int[]{0, 1, 2, 3, 4, 3, 4};
            F = new int[]{0, 0, 0, 0, 0, 3, 3};
            G = new int[]{r2, r2, r2, r2, r2, r4, r4};
        }

        public b() {
            this.a = new ArrayList();
            this.b = new SpannableStringBuilder();
            h();
        }

        public static int a(int r1, int r2, int r3) {
            return a(r1, r2, r3, 0);
        }

        public static int a(int r3, int r4, int r5, int r6) {
            int r0 = 0;
            a1.a(r3, 0, 4);
            a1.a(r4, 0, 4);
            a1.a(r5, 0, 4);
            a1.a(r6, 0, 4);
            if (r6 != 2) goto L5;
            int r7 = 127;
        L10:
            if (r3 <= 1) goto L12;
            int r8 = 255;
        L13:
            if (r4 <= 1) goto L15;
            int r9 = 255;
        L16:
            if (r5 <= 1) goto L19;
            r0 = 255;
        L19:
            return Color.argb(r7, r8, r9, r0);
        L15:
            r9 = 0;
            goto L16
        L12:
            r8 = 0;
            goto L13
        L5:
            if (r6 == 3) goto L7;
            r7 = 255;
            goto L10
        L7:
            r7 = 0;
            goto L10
        }

        public void a() {
            int r0 = this.b.length();
            if (r0 <= 0) goto L6;
            this.b.delete(r0 - 1, r0);
            return;
        }

        public void a(char r3) {
            if (r3 != '\n') goto L23;
            this.a.add(c());
            this.b.clear();
            if (this.p == (-1)) goto L8;
            this.p = 0;
        L8:
            if (this.q == (-1)) goto L11;
            this.q = 0;
        L11:
            if (this.r == (-1)) goto L14;
            this.r = 0;
        L14:
            if (this.t == (-1)) goto L17;
            this.t = 0;
        L17:
            if (this.k == false) goto L21;
            if (this.a.size() < this.j) goto L21;
        L22:
            this.a.remove(0);
        L21:
            if (this.a.size() >= 15) goto L22;
            return;
        L23:
            this.b.append(r3);
        }

        public void a(int r1, int r2) {
            if (this.v == r1) goto L5;
            a('\n');
        L5:
            this.v = r1;
        }

        public void a(int r1, int r2, int r3, boolean r4, boolean r5, int r6, int r7) {
            if (this.p == (-1)) goto L6;
            if (r4 == true) goto L9;
            this.b.setSpan(new StyleSpan(2), this.p, this.b.length(), 33);
            this.p = -1;
        L9:
            if (this.q == (-1)) goto L12;
            if (r5 == true) goto L15;
            this.b.setSpan(new UnderlineSpan(), this.q, this.b.length(), 33);
            this.q = -1;
            return;
        L15:
            return;
        L12:
            if (r5 == false) goto L17;
            this.q = this.b.length();
            return;
        L17:
            return;
        L6:
            if (r4 == false) goto L9;
            this.p = this.b.length();
            goto L9
        }

        public void a(int r1, int r2, boolean r3, int r4, int r5, int r6, int r7) {
            this.o = r1;
            this.l = r7;
        }

        public void a(boolean r1) {
            this.d = r1;
        }

        public void a(boolean r11, boolean r12, boolean r13, int r14, boolean r15, int r16, int r17, int r18, int r19, int r20, int r21, int r22) {
            this.c = true;
            this.d = r11;
            this.k = r12;
            this.e = r14;
            this.f = r15;
            this.g = r16;
            this.h = r17;
            this.i = r20;
            int r6 = r18 + 1;
            if (this.j == r6) goto L11;
            this.j = r6;
        L5:
            if (r12 == false) goto L9;
            if (this.a.size() < this.j) goto L9;
        L10:
            this.a.remove(0);
        L9:
            if (this.a.size() >= 15) goto L10;
        L11:
            if (r21 != 0) goto L13;
        L15:
            if (r22 != 0) goto L17;
            return;
        L17:
            if (this.n == r22) goto L24;
            this.n = r22;
            int r1 = r22 - 1;
            a(0, 1, 1, false, false, F[r1], E[r1]);
            b(w, G[r1], x);
            return;
        L24:
            return;
        L13:
            if (this.m == r21) goto L15;
            this.m = r21;
            int r2 = r21 - 1;
            a(D[r2], y, C[r2], 0, A[r2], B[r2], z[r2]);
            goto L15
        }

        public a b() {
            if (f() == false) goto L6;
            return null;
        L6:
            SpannableStringBuilder r2 = new SpannableStringBuilder();
            boolean r0 = false;
            int r1 = 0;
        L8:
            if (r1 >= this.a.size()) goto L10;
            r2.append((CharSequence) this.a.get(r1));
            r2.append('\n');
            r1 = r1 + 1;
            goto L8
        L10:
            r2.append(c());
            int r3 = this.l;
            if (r3 == 0) goto L20;
            if (r3 == 1) goto L19;
            if (r3 == 2) goto L18;
            if (r3 == 3) goto L20;
            throw new IllegalArgumentException("Unexpected justification value: " + this.l);
        L18:
            Layout.Alignment r4 = Layout.Alignment.ALIGN_CENTER;
        L21:
            Layout.Alignment r6 = r4;
            if (this.f == false) goto L24;
            float r5 = this.h / 99.0f;
            float r8 = this.g / 99.0f;
        L25:
            float r10 = (r5 * 0.9f) + 0.05f;
            float r7 = (r8 * 0.9f) + 0.05f;
            int r9 = this.i;
            int r11 = r9 / 3;
            if (r11 != 0) goto L28;
            int r12 = 0;
        L31:
            int r13 = r9 % 3;
            if (r13 != 0) goto L34;
            int r14 = 0;
        L38:
            if (this.o == x) goto L41;
            r0 = true;
        L41:
            return new a(r2, r6, r7, 0, r12, r10, r14, -3.4028235E38f, r0, this.o, this.e);
        L34:
            if (r13 != 1) goto L36;
            r14 = 1;
            goto L38
        L36:
            r14 = 2;
            goto L38
        L28:
            if (r11 != 1) goto L30;
            r12 = 1;
            goto L31
        L30:
            r12 = 2;
            goto L31
        L24:
            r5 = this.h / 209.0f;
            r8 = this.g / 74.0f;
            goto L25
        L19:
            r4 = Layout.Alignment.ALIGN_OPPOSITE;
        L20:
            r4 = Layout.Alignment.ALIGN_NORMAL;
            goto L21
        }

        public void b(int r6, int r7, int r8) {
            if (this.r == (-1)) goto L8;
            if (this.s == r6) goto L8;
            this.b.setSpan(new ForegroundColorSpan(this.s), this.r, this.b.length(), 33);
        L8:
            if (r6 == w) goto L11;
            this.r = this.b.length();
            this.s = r6;
        L11:
            if (this.t == (-1)) goto L16;
            if (this.u == r7) goto L16;
            this.b.setSpan(new BackgroundColorSpan(this.u), this.t, this.b.length(), 33);
        L16:
            if (r7 == x) goto L19;
            this.t = this.b.length();
            this.u = r7;
            return;
        }

        public SpannableString c() {
            SpannableStringBuilder r0 = new SpannableStringBuilder(this.b);
            int r1 = r0.length();
            if (r1 <= 0) goto L17;
            if (this.p == (-1)) goto L8;
            r0.setSpan(new StyleSpan(2), this.p, r1, 33);
        L8:
            if (this.q == (-1)) goto L11;
            r0.setSpan(new UnderlineSpan(), this.q, r1, 33);
        L11:
            if (this.r == (-1)) goto L14;
            r0.setSpan(new ForegroundColorSpan(this.s), this.r, r1, 33);
        L14:
            if (this.t == (-1)) goto L17;
            r0.setSpan(new BackgroundColorSpan(this.u), this.t, r1, 33);
        L17:
            return new SpannableString(r0);
        }

        public void d() {
            this.a.clear();
            this.b.clear();
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.t = -1;
            this.v = 0;
        }

        public boolean e() {
            return this.c;
        }

        public boolean f() {
            if (e() == true) goto L5;
        L10:
            return true;
        L5:
            if (this.a.isEmpty() == true) goto L7;
        L9:
            return false;
        L7:
            if (this.b.length() != 0) goto L9;
            goto L9
        }

        public boolean g() {
            return this.d;
        }

        public void h() {
            d();
            this.c = false;
            this.d = false;
            this.e = 4;
            this.f = false;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.j = 15;
            this.k = true;
            this.l = 0;
            this.m = 0;
            this.n = 0;
            int r0 = x;
            this.o = r0;
            this.s = w;
            this.u = r0;
        }
    }

    private static final class c {
        public final int a;
        public final int b;
        public final byte[] c;
        int d;

        public c(int r1, int r2) {
            this.a = r1;
            this.b = r2;
            this.c = new byte[(r2 * 2) - 1];
            this.d = 0;
        }
    }

    public x2(int r4, List r5) {
        this.g = new yg();
        this.h = new xg();
        this.i = -1;
        boolean r1 = true;
        if (r4 != (-1)) goto L5;
        r4 = 1;
    L5:
        this.k = r4;
        if (r5 != null) goto L8;
    L10:
        r1 = false;
    L11:
        this.j = r1;
        this.l = new b[8];
        int r0 = 0;
    L12:
        if (r0 >= 8) goto L14;
        this.l[r0] = new b();
        r0 = r0 + 1;
        goto L12
    L14:
        this.m = this.l[0];
        return;
    L8:
        if (m3.a(r5) == false) goto L10;
        goto L10
    }

    private void a(int r5) {
        if (r5 != 0) goto L4;
        return;
    L4:
        if (r5 == 3) goto L23;
        int r0 = 8;
        if (r5 == 8) goto L22;
        switch(r5) {
            case 12: goto L15;
            case 13: goto L14;
            case 14: goto L26;
            default: goto L9;
        };
    L14:
        this.m.a('\n');
        return;
    L15:
        r();
        return;
    L26:
        return;
    L9:
        if (r5 < 17) goto L17;
        if (r5 > 23) goto L17;
        kc.d("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + r5);
        xg r6 = this.h;
    L13:
        r6.d(r0);
        return;
    L17:
        if (r5 >= 24) goto L19;
    L21:
        kc.d("Cea708Decoder", "Invalid C0 command: " + r5);
        return;
    L19:
        if (r5 > 31) goto L21;
        kc.d("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + r5);
        r6 = this.h;
        r0 = 16;
        goto L13
    L22:
        this.m.a();
        return;
    L23:
        this.n = l();
    }

    private void b(int r5) {
        int r0 = 16;
        int r2 = 1;
        switch(r5) {
            case 128: goto L54;
            case 129: goto L54;
            case 130: goto L54;
            case 131: goto L54;
            case 132: goto L54;
            case 133: goto L54;
            case 134: goto L54;
            case 135: goto L54;
            case 136: goto L49;
            case 137: goto L43;
            case 138: goto L38;
            case 139: goto L32;
            case 140: goto L27;
            case 141: goto L26;
            case 142: goto L74;
            case 143: goto L25;
            case 144: goto L21;
            case 145: goto L17;
            case 146: goto L13;
            case 147: goto L4;
            case 148: goto L4;
            case 149: goto L4;
            case 150: goto L4;
            case 151: goto L9;
            case 152: goto L5;
            case 153: goto L5;
            case 154: goto L5;
            case 155: goto L5;
            case 156: goto L5;
            case 157: goto L5;
            case 158: goto L5;
            case 159: goto L5;
            default: goto L4;
        };
    L4:
        kc.d("Cea708Decoder", "Invalid C1 command: " + r5);
        return;
    L5:
        int r6 = r5 - 152;
        e(r6);
        if (this.q == r6) goto L76;
        this.q = r6;
        b r7 = this.l[r6];
    L57:
        this.m = r7;
        return;
    L76:
        return;
    L25:
        r();
        return;
    L26:
        this.h.d(8);
        return;
    L27:
        if (r2 > 8) goto L85;
        if (this.h.f() == false) goto L31;
        this.l[8 - r2].h();
    L31:
        r2 = r2 + 1;
        goto L27
    L85:
        return;
    L32:
        int r8 = 1;
    L33:
        if (r8 > 8) goto L86;
        if (this.h.f() == false) goto L37;
        b r1 = this.l[8 - r8];
        r1.a(!r1.g());
    L37:
        r8 = r8 + 1;
        goto L33
    L86:
        return;
    L38:
        if (r2 > 8) goto L87;
        if (this.h.f() == false) goto L42;
        this.l[8 - r2].a(false);
    L42:
        r2 = r2 + 1;
        goto L38
    L87:
        return;
    L43:
        int r9 = 1;
    L44:
        if (r9 > 8) goto L88;
        if (this.h.f() == false) goto L48;
        this.l[8 - r9].a(true);
    L48:
        r9 = r9 + 1;
        goto L44
    L88:
        return;
    L49:
        if (r2 > 8) goto L89;
        if (this.h.f() == false) goto L53;
        this.l[8 - r2].d();
    L53:
        r2 = r2 + 1;
        goto L49
    L89:
        return;
    L54:
        int r10 = r5 - 128;
        if (this.q == r10) goto L84;
        this.q = r10;
        r7 = this.l[r10];
        goto L57
    L84:
        return;
    L74:
        return;
    L9:
        if (this.m.e() == true) goto L11;
        xg r11 = this.h;
        r0 = 32;
    L23:
        r11.d(r0);
        return;
    L11:
        p();
        return;
    L13:
        if (this.m.e() == false) goto L22;
        o();
        return;
    L22:
        r11 = this.h;
        goto L23
    L17:
        if (this.m.e() == true) goto L19;
        r11 = this.h;
        r0 = 24;
        goto L23
    L19:
        n();
        return;
    L21:
        if (this.m.e() == false) goto L22;
        m();
    }

    private void c(int r2) {
        if (r2 > 7) goto L6;
        return;
    L6:
        if (r2 > 15) goto L10;
        xg r3 = this.h;
        int r0 = 8;
    L8:
        r3.d(r0);
        return;
    L10:
        if (r2 > 23) goto L13;
        r3 = this.h;
        r0 = 16;
        goto L8
    L13:
        if (r2 > 31) goto L16;
        r3 = this.h;
        r0 = 24;
        goto L8
    }

    private void d(int r2) {
        if (r2 > 135) goto L7;
        xg r3 = this.h;
        int r0 = 32;
    L5:
        r3.d(r0);
        return;
    L7:
        if (r2 > 143) goto L10;
        r3 = this.h;
        r0 = 40;
        goto L5
    L10:
        if (r2 > 159) goto L14;
        this.h.d(2);
        int r4 = this.h.a(6);
        this.h.d(r4 * 8);
        return;
    }

    private void e(int r15) {
        b r1 = this.l[r15];
        this.h.d(2);
        boolean r2 = this.h.f();
        boolean r3 = this.h.f();
        boolean r4 = this.h.f();
        int r16 = this.h.a(3);
        boolean r6 = this.h.f();
        int r7 = this.h.a(7);
        int r8 = this.h.a(8);
        int r11 = this.h.a(4);
        int r9 = this.h.a(4);
        this.h.d(2);
        int r10 = this.h.a(6);
        this.h.d(2);
        r1.a(r2, r3, r4, r16, r6, r7, r8, r9, r10, r11, this.h.a(3), this.h.a(3));
    }

    private void f(int r2) {
        if (r2 != 127) goto L5;
        this.m.a(9835);
        return;
    L5:
        this.m.a((char) (r2 & 255));
    }

    private void g(int r2) {
        this.m.a((char) (r2 & 255));
    }

    private void h(int r3) {
        char r0 = ' ';
        if (r3 != 32) goto L5;
        b r4 = this.m;
    L51:
        r4.a(r0);
        return;
    L5:
        if (r3 != 33) goto L7;
        r4 = this.m;
        r0 = 160;
        goto L51
    L7:
        if (r3 != 37) goto L9;
        r4 = this.m;
        r0 = 8230;
        goto L51
    L9:
        if (r3 != 42) goto L11;
        r4 = this.m;
        r0 = 352;
        goto L51
    L11:
        if (r3 != 44) goto L13;
        r4 = this.m;
        r0 = 338;
        goto L51
    L13:
        if (r3 != 63) goto L15;
        r4 = this.m;
        r0 = 376;
        goto L51
    L15:
        if (r3 != 57) goto L17;
        r4 = this.m;
        r0 = 8482;
        goto L51
    L17:
        if (r3 != 58) goto L19;
        r4 = this.m;
        r0 = 353;
        goto L51
    L19:
        if (r3 != 60) goto L21;
        r4 = this.m;
        r0 = 339;
        goto L51
    L21:
        if (r3 == 61) goto L41;
        switch(r3) {
            case 48: goto L30;
            case 49: goto L29;
            case 50: goto L28;
            case 51: goto L27;
            case 52: goto L26;
            case 53: goto L25;
            default: goto L23;
        };
    L23:
        switch(r3) {
            case 118: goto L40;
            case 119: goto L39;
            case 120: goto L38;
            case 121: goto L37;
            case 122: goto L36;
            case 123: goto L35;
            case 124: goto L34;
            case 125: goto L33;
            case 126: goto L32;
            case 127: goto L31;
            default: goto L24;
        };
    L24:
        kc.d("Cea708Decoder", "Invalid G2 character: " + r3);
        return;
    L31:
        r4 = this.m;
        r0 = 9484;
        goto L51
    L32:
        r4 = this.m;
        r0 = 9496;
        goto L51
    L33:
        r4 = this.m;
        r0 = 9472;
        goto L51
    L34:
        r4 = this.m;
        r0 = 9492;
        goto L51
    L35:
        r4 = this.m;
        r0 = 9488;
        goto L51
    L36:
        r4 = this.m;
        r0 = 9474;
        goto L51
    L37:
        r4 = this.m;
        r0 = 8542;
        goto L51
    L38:
        r4 = this.m;
        r0 = 8541;
        goto L51
    L39:
        r4 = this.m;
        r0 = 8540;
        goto L51
    L40:
        r4 = this.m;
        r0 = 8539;
        goto L51
    L25:
        r4 = this.m;
        r0 = 8226;
        goto L51
    L26:
        r4 = this.m;
        r0 = 8221;
        goto L51
    L27:
        r4 = this.m;
        r0 = 8220;
        goto L51
    L28:
        r4 = this.m;
        r0 = 8217;
        goto L51
    L29:
        r4 = this.m;
        r0 = 8216;
        goto L51
    L30:
        r4 = this.m;
        r0 = 9608;
        goto L51
    L41:
        r4 = this.m;
        r0 = 8480;
        goto L51
    }

    private void i(int r3) {
        if (r3 != 160) goto L5;
        b r4 = this.m;
        char r0 = 13252;
    L6:
        r4.a(r0);
        return;
    L5:
        kc.d("Cea708Decoder", "Invalid G3 character: " + r3);
        r4 = this.m;
        r0 = '_';
        goto L6
    }

    private void k() {
        if (this.p != null) goto L5;
        return;
    L5:
        q();
        this.p = null;
    }

    private List l() {
        ArrayList r0 = new ArrayList();
        int r1 = 0;
        int r2 = 0;
    L4:
        if (r2 >= 8) goto L13;
        if (this.l[r2].f() == true) goto L12;
        if (this.l[r2].g() == false) goto L12;
        a r3 = this.l[r2].b();
        if (r3 == null) goto L12;
        r0.add(r3);
    L12:
        r2 = r2 + 1;
        goto L4
    L13:
        Collections.sort(r0, a.a());
        ArrayList r4 = new ArrayList(r0.size());
    L15:
        if (r1 >= r0.size()) goto L18;
        r4.add(((a) r0.get(r1)).a);
        r1 = r1 + 1;
        goto L15
    L18:
        return Collections.unmodifiableList(r4);
    }

    private void m() {
        int r3 = this.h.a(4);
        int r4 = this.h.a(2);
        int r5 = this.h.a(2);
        boolean r6 = this.h.f();
        boolean r7 = this.h.f();
        int r8 = this.h.a(3);
        int r9 = this.h.a(3);
        this.m.a(r3, r4, r5, r6, r7, r8, r9);
    }

    private void n() {
        int r0 = this.h.a(2);
        int r1 = b.a(this.h.a(2), this.h.a(2), this.h.a(2), r0);
        int r2 = this.h.a(2);
        int r3 = b.a(this.h.a(2), this.h.a(2), this.h.a(2), r2);
        this.h.d(2);
        int r4 = b.a(this.h.a(2), this.h.a(2), this.h.a(2));
        this.m.b(r1, r3, r4);
    }

    private void o() {
        this.h.d(4);
        int r0 = this.h.a(4);
        this.h.d(2);
        int r1 = this.h.a(6);
        this.m.a(r0, r1);
    }

    private void p() {
        int r0 = this.h.a(2);
        int r6 = b.a(this.h.a(2), this.h.a(2), this.h.a(2), r0);
        int r1 = this.h.a(2);
        int r7 = b.a(this.h.a(2), this.h.a(2), this.h.a(2));
        if (this.h.f() == false) goto L5;
        r1 = r1 | 4;
    L5:
        int r9 = r1;
        boolean r8 = this.h.f();
        int r10 = this.h.a(2);
        int r11 = this.h.a(2);
        int r12 = this.h.a(2);
        this.h.d(8);
        this.m.a(r6, r7, r8, r9, r10, r11, r12);
    }

    private void q() {
        c r0 = this.p;
        if (r0.d == ((r0.b * 2) - 1)) goto L5;
        kc.a("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.p.b * 2) - 1) + ", but current index is " + this.p.d + " (sequence number " + this.p.a + ");");
    L5:
        xg r1 = this.h;
        c r2 = this.p;
        r1.a(r2.c, r2.d);
        int r3 = this.h.a(3);
        int r4 = this.h.a(5);
        if (r3 != 7) goto L10;
        this.h.d(2);
        r3 = this.h.a(6);
        if (r3 >= 7) goto L10;
        kc.d("Cea708Decoder", "Invalid extended service number: " + r3);
    L10:
        if (r4 != 0) goto L15;
        if (r3 == 0) goto L68;
        kc.d("Cea708Decoder", "serviceNumber is non-zero (" + r3 + ") when blockSize is 0");
        return;
    L68:
        return;
    L15:
        if (r3 == this.k) goto L17;
        return;
    L17:
        boolean r5 = false;
    L19:
        if (this.h.b() <= 0) goto L43;
        int r6 = this.h.a(8);
        if (r6 != 16) goto L22;
        r6 = this.h.a(8);
        if (r6 > 31) goto L34;
        c(r6);
        goto L19
    L34:
        if (r6 <= 127) goto L35;
        if (r6 > 159) goto L39;
        d(r6);
        goto L19
    L39:
        if (r6 <= 255) goto L40;
        StringBuilder r7 = new StringBuilder();
        String r8 = "Invalid extended command: ";
    L42:
        r7.append(r8);
        r7.append(r6);
        kc.d("Cea708Decoder", r7.toString());
        goto L19
    L40:
        i(r6);
    L36:
        r5 = true;
        goto L19
    L35:
        h(r6);
        goto L36
    L22:
        if (r6 <= 31) goto L23;
        if (r6 <= 127) goto L25;
        if (r6 <= 159) goto L27;
        if (r6 <= 255) goto L29;
        r7 = new StringBuilder();
        r8 = "Invalid base command: ";
        goto L42
    L29:
        g(r6);
        goto L36
    L27:
        b(r6);
        goto L36
    L25:
        f(r6);
        goto L36
    L23:
        a(r6);
        goto L19
    L43:
        if (r5 == false) goto L69;
        this.n = l();
        return;
    }

    private void r() {
        int r0 = 0;
    L4:
        if (r0 >= 8) goto L6;
        this.l[r0].h();
        r0 = r0 + 1;
        goto L4
    }

    @Override // com.applovin.impl.y2, com.applovin.impl.k5
    public /* bridge */ /* synthetic */ void a() {
        super.a();
    }

    @Override // com.applovin.impl.y2, com.applovin.impl.ll
    public /* bridge */ /* synthetic */ void a(long r1) {
        super.a(r1);
    }

    @Override // com.applovin.impl.y2
    protected void a(ol r9) {
        ByteBuffer r10 = (ByteBuffer) a1.a(r9.c);
        this.g.a(r10.array(), r10.limit());
    L4:
        if (this.g.a() < 3) goto L35;
        int r11 = this.g.w();
        int r1 = r11 & 3;
        boolean r3 = false;
        if ((r11 & 4) != 4) goto L8;
        boolean r12 = true;
    L9:
        byte r5 = (byte) this.g.w();
        byte r6 = (byte) this.g.w();
        if (r1 == 2) goto L13;
        if (r1 != 3) goto L4;
    L13:
        if (r12 == false) goto L4;
        if (r1 == 3) goto L17;
        if (r1 != 2) goto L28;
        r3 = true;
    L28:
        a1.a(r3);
        c r0 = this.p;
        if (r0 != null) goto L31;
        kc.b("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
        goto L4
    L31:
        byte[] r13 = r0.c;
        int r2 = r0.d;
        r13[r2] = r5;
        r0.d = r2 + 2;
        r13[r2 + 1] = r6;
    L32:
        c r14 = this.p;
        if (r14.d != ((r14.b * 2) - 1)) goto L4;
        k();
        goto L4
    L17:
        k();
        int r4 = (r5 & 192) >> 6;
        int r7 = this.i;
        if (r7 != (-1)) goto L20;
    L22:
        this.i = r4;
        int r15 = r5 & Utf8.REPLACEMENT_BYTE;
        if (r15 != 0) goto L25;
        r15 = 64;
    L25:
        c r8 = new c(r4, r15);
        this.p = r8;
        byte[] r16 = r8.c;
        int r17 = r8.d;
        r8.d = r17 + 1;
        r16[r17] = r6;
        goto L32
    L20:
        if (r4 == ((r7 + 1) % 4)) goto L22;
        r();
        kc.d("Cea708Decoder", "Sequence number discontinuity. previous=" + this.i + " current=" + r4);
        goto L22
    L8:
        r12 = false;
        goto L9
    }

    @Override // com.applovin.impl.y2, com.applovin.impl.k5
    public void b() {
        super.b();
        this.n = null;
        this.o = null;
        this.q = 0;
        this.m = this.l[0];
        r();
        this.p = null;
    }

    @Override // com.applovin.impl.y2
    public /* bridge */ /* synthetic */ void b(ol r1) {
        super.b(r1);
    }

    @Override // com.applovin.impl.y2
    protected kl e() {
        List r0 = this.n;
        this.o = r0;
        return new z2((List) a1.a(r0));
    }

    @Override // com.applovin.impl.y2
    public /* bridge */ /* synthetic */ ol f() {
        return super.f();
    }

    @Override // com.applovin.impl.y2
    public /* bridge */ /* synthetic */ pl g() {
        return super.g();
    }

    @Override // com.applovin.impl.y2
    protected boolean j() {
        if (this.n == this.o) goto L5;
        return true;
    L5:
        return false;
    }
}
