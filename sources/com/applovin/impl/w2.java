package com.applovin.impl;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.applovin.mediation.MaxErrorCodes;
import com.google.android.gms.location.LocationRequest;
import com.inmobi.commons.core.configs.CrashConfig;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class w2 extends y2 {
    private static final int[] A = null;
    private static final int[] B = null;
    private static final int[] C = null;
    private static final int[] D = null;
    private static final int[] E = null;
    private static final boolean[] F = null;
    private static final int[] y = null;
    private static final int[] z = null;
    private final yg g;
    private final int h;
    private final int i;
    private final int j;
    private final long k;
    private final ArrayList l;
    private a m;
    private List n;
    private List o;
    private int p;
    private int q;
    private boolean r;
    private boolean s;
    private byte t;
    private byte u;
    private int v;
    private boolean w;
    private long x;

    private static final class a {
        private final List a;
        private final List b;
        private final StringBuilder c;
        private int d;
        private int e;
        private int f;
        private int g;
        private int h;

        /* JADX INFO: renamed from: com.applovin.impl.w2$a$a, reason: collision with other inner class name */
        private static class C0145a {
            public final int a;
            public final boolean b;
            public int c;

            public C0145a(int r1, boolean r2, int r3) {
                this.a = r1;
                this.b = r2;
                this.c = r3;
            }
        }

        public a(int r2, int r3) {
            this.a = new ArrayList();
            this.b = new ArrayList();
            this.c = new StringBuilder();
            b(r2);
            this.h = r3;
        }

        static /* synthetic */ int a(a r0) {
            return r0.d;
        }

        static /* synthetic */ int a(a r0, int r1) {
            r0.f = r1;
            return r1;
        }

        private static void a(SpannableStringBuilder r2, int r3, int r4) {
            r2.setSpan(new StyleSpan(2), r3, r4, 33);
        }

        private static void a(SpannableStringBuilder r1, int r2, int r3, int r4) {
            if (r4 != (-1)) goto L5;
            return;
        L5:
            r1.setSpan(new ForegroundColorSpan(r4), r2, r3, 33);
        }

        static /* synthetic */ int b(a r0, int r1) {
            r0.d = r1;
            return r1;
        }

        private SpannableString b() {
            SpannableStringBuilder r0 = new SpannableStringBuilder(this.c);
            int r1 = r0.length();
            int r4 = 0;
            int r5 = -1;
            int r6 = -1;
            int r7 = 0;
            int r8 = -1;
            boolean r9 = false;
            int r10 = -1;
        L4:
            if (r4 >= this.a.size()) goto L35;
            C0145a r11 = (C0145a) this.a.get(r4);
            boolean r12 = r11.b;
            int r13 = r11.a;
            if (r13 != 8) goto L8;
        L15:
            int r14 = r11.c;
            r4 = r4 + 1;
            if (r4 >= this.a.size()) goto L18;
            int r15 = ((C0145a) this.a.get(r4)).c;
        L19:
            if (r14 == r15) goto L4;
            if (r5 == (-1)) goto L24;
            if (r12 == true) goto L24;
            b(r0, r5, r14);
            r5 = -1;
        L27:
            if (r6 == (-1)) goto L30;
            if (r9 == true) goto L30;
            a(r0, r6, r14);
            r6 = -1;
        L33:
            if (r10 == r8) goto L4;
            a(r0, r7, r14, r8);
            r8 = r10;
            r7 = r14;
        L30:
            if (r6 != (-1)) goto L33;
            if (r9 == false) goto L33;
            r6 = r14;
        L24:
            if (r5 != (-1)) goto L27;
            if (r12 == false) goto L27;
            r5 = r14;
            goto L27
        L18:
            r15 = r1;
            goto L19
        L8:
            if (r13 != 7) goto L10;
            boolean r16 = true;
        L11:
            if (r13 == 7) goto L14;
            r10 = w2.k()[r13];
        L14:
            r9 = r16;
            goto L15
        L10:
            r16 = false;
            goto L11
        L35:
            if (r5 == (-1)) goto L38;
            if (r5 == r1) goto L38;
            b(r0, r5, r1);
        L38:
            if (r6 == (-1)) goto L41;
            if (r6 == r1) goto L41;
            a(r0, r6, r1);
        L41:
            if (r7 == r1) goto L44;
            a(r0, r7, r1, r8);
        L44:
            return new SpannableString(r0);
        }

        private static void b(SpannableStringBuilder r2, int r3, int r4) {
            r2.setSpan(new UnderlineSpan(), r3, r4, 33);
        }

        static /* synthetic */ int c(a r0, int r1) {
            r0.e = r1;
            return r1;
        }

        public z4 a(int r9) {
            int r0 = this.e + this.f;
            int r1 = 32 - r0;
            SpannableStringBuilder r2 = new SpannableStringBuilder();
            int r4 = 0;
        L4:
            if (r4 >= this.b.size()) goto L6;
            r2.append(yp.a((CharSequence) this.b.get(r4), r1));
            r2.append('\n');
            r4 = r4 + 1;
            goto L4
        L6:
            r2.append(yp.a(b(), r1));
            if (r2.length() != 0) goto L10;
            return null;
        L10:
            int r3 = r1 - r2.length();
            int r5 = r0 - r3;
            if (r9 == Integer.MIN_VALUE) goto L14;
        L24:
            if (r9 != 1) goto L26;
            float r6 = 0.5f;
        L31:
            int r7 = this.d;
            if (r7 <= 7) goto L35;
            r7 = r7 - 17;
        L38:
            return new z4.b().a(r2).b(Layout.Alignment.ALIGN_NORMAL).a(r7, 1).b(r6).b(r9).a();
        L35:
            if (this.g != 1) goto L38;
            r7 = r7 - (this.h - 1);
            goto L38
        L26:
            if (r9 != 2) goto L29;
            r0 = 32 - r3;
        L29:
            r6 = ((r0 / 32.0f) * 0.8f) + 0.1f;
            goto L31
        L14:
            if (this.g != 2) goto L20;
            if (Math.abs(r5) < 3) goto L18;
            if (r3 >= 0) goto L20;
        L18:
            r9 = 1;
        L20:
            if (this.g != 2) goto L23;
            if (r5 <= 0) goto L23;
            r9 = 2;
        L23:
            r9 = 0;
            goto L24
        }

        public void a() {
            int r0 = this.c.length();
            if (r0 <= 0) goto L9;
            this.c.delete(r0 - 1, r0);
            int r1 = this.a.size() - 1;
        L5:
            if (r1 < 0) goto L12;
            C0145a r2 = (C0145a) this.a.get(r1);
            int r3 = r2.c;
            if (r3 != r0) goto L13;
            r2.c = r3 - 1;
            r1 = r1 - 1;
            goto L5
        L13:
            return;
        L12:
            return;
        }

        public void a(char r3) {
            if (this.c.length() >= 32) goto L6;
            this.c.append(r3);
            return;
        }

        public void a(int r4, boolean r5) {
            this.a.add(new C0145a(r4, r5, this.c.length()));
        }

        public void b(int r2) {
            this.g = r2;
            this.a.clear();
            this.b.clear();
            this.c.setLength(0);
            this.d = 15;
            this.e = 0;
            this.f = 0;
        }

        public void c(int r1) {
            this.g = r1;
        }

        public boolean c() {
            if (this.a.isEmpty() == true) goto L5;
        L9:
            return false;
        L5:
            if (this.b.isEmpty() == false) goto L9;
            if (this.c.length() != 0) goto L9;
            return true;
        }

        public void d() {
            this.b.add(b());
            this.c.setLength(0);
            this.a.clear();
            int r0 = Math.min(this.h, this.d);
        L4:
            if (this.b.size() < r0) goto L6;
            this.b.remove(0);
            goto L4
        }

        public void d(int r1) {
            this.h = r1;
        }
    }

    static {
        y = new int[]{11, 1, 3, 12, 14, 5, 7, 9};
        z = new int[]{0, 4, 8, 12, 16, 20, 24, 28};
        A = new int[]{-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
        B = new int[]{32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, 250, 97, 98, 99, 100, 101, LocationRequest.PRIORITY_BALANCED_POWER_ACCURACY, 103, LocationRequest.PRIORITY_LOW_POWER, LocationRequest.PRIORITY_NO_POWER, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, 209, 241, 9632};
        C = new int[]{174, 176, 189, 191, 8482, 162, 163, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
        D = new int[]{193, 201, 211, 218, 220, 252, 8216, 161, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, 192, 194, 199, CrashConfig.DEFAULT_MAX_NO_OF_LINES, 202, 203, 235, 206, 207, 239, 212, 217, 249, 219, 171, 187};
        E = new int[]{195, 227, 205, MaxErrorCodes.NO_FILL, 236, 210, 242, 213, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, 214, 246, 223, 165, 164, 9474, 197, 229, 216, 248, 9484, 9488, 9492, 9496};
        F = new boolean[]{false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    }

    public w2(String r8, int r9, long r10) {
        this.g = new yg();
        this.l = new ArrayList();
        this.m = new a(0, 4);
        this.v = 0;
        if (r10 <= 0) goto L5;
        long r11 = r10 * 1000;
    L6:
        this.k = r11;
        if ("application/x-mp4-cea-608".equals(r8) == false) goto L9;
        int r12 = 2;
    L10:
        this.h = r12;
        if (r9 == 1) goto L20;
        if (r9 == 2) goto L19;
        if (r9 == 3) goto L17;
        if (r9 == 4) goto L16;
        kc.d("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
        goto L20
    L16:
        this.j = 1;
    L18:
        this.i = 1;
    L22:
        a(0);
        m();
        this.w = true;
        this.x = -9223372036854775807L;
        return;
    L17:
        this.j = 0;
        goto L18
    L19:
        this.j = 1;
    L21:
        this.i = 0;
    L20:
        this.j = 0;
        goto L21
    L9:
        r12 = 3;
        goto L10
    L5:
        r11 = -9223372036854775807L;
        goto L6
    }

    private static char a(byte r1) {
        return (char) B[(r1 & 127) - 32];
    }

    private static char a(byte r0, byte r1) {
        if ((r0 & 1) != 0) goto L7;
        return c(r1);
    L7:
        return d(r1);
    }

    private void a(int r3) {
        int r0 = this.p;
        if (r0 != r3) goto L5;
        return;
    L5:
        this.p = r3;
        if (r3 != 3) goto L12;
        int r1 = 0;
    L9:
        if (r1 >= this.l.size()) goto L11;
        ((a) this.l.get(r1)).c(r3);
        r1 = r1 + 1;
        goto L9
    L11:
        return;
    L12:
        m();
        if (r0 != 3) goto L15;
    L17:
        this.n = Collections.emptyList();
        return;
    L15:
        if (r3 == 1) goto L17;
        if (r3 == 0) goto L17;
    }

    private boolean a(boolean r3, byte r4, byte r5) {
        if (r3 == true) goto L5;
    L15:
        this.s = false;
    L16:
        return false;
    L5:
        if (i(r4) == false) goto L15;
        if (this.s == true) goto L9;
    L14:
        this.s = true;
        this.t = r4;
        this.u = r5;
        goto L16
    L9:
        if (this.t != r4) goto L14;
        if (this.u != r5) goto L14;
        this.s = false;
        return true;
    }

    private static int b(byte r0) {
        return (r0 >> 3) & 1;
    }

    private void b(byte r5, byte r6) {
        int r7 = y[r5 & 7];
        if ((r6 & 32) == 0) goto L6;
        r7 = r7 + 1;
    L6:
        if (r7 != a.a(this.m)) goto L8;
    L13:
        boolean r0 = false;
        if ((r6 & 16) != 16) goto L16;
        boolean r8 = true;
    L18:
        if ((r6 & 1) != 1) goto L20;
        r0 = true;
    L20:
        int r9 = (r6 >> 1) & 7;
        a r1 = this.m;
        if (r8 == false) goto L23;
        int r2 = 8;
    L24:
        r1.a(r2, r0);
        if (r8 == false) goto L28;
        a.c(this.m, z[r9]);
        return;
    L28:
        return;
    L23:
        r2 = r9;
        goto L24
    L16:
        r8 = false;
        goto L18
    L8:
        if (this.p != 1) goto L10;
    L12:
        a.b(this.m, r7);
        goto L13
    L10:
        if (this.m.c() == true) goto L12;
        a r3 = new a(this.p, this.q);
        this.m = r3;
        this.l.add(r3);
        goto L12
    }

    private void b(int r2) {
        this.q = r2;
        this.m.d(r2);
    }

    private static char c(byte r1) {
        int[] r0 = D;
        return (char) r0[r1 & 31];
    }

    private static boolean c(byte r1, byte r2) {
        if ((r1 & 246) == 18) goto L5;
    L7:
        return false;
    L5:
        if ((r2 & 224) != 32) goto L7;
        return true;
    }

    private static char d(byte r1) {
        int[] r0 = E;
        return (char) r0[r1 & 31];
    }

    private static boolean d(byte r1, byte r2) {
        if ((r1 & 247) == 17) goto L5;
    L7:
        return false;
    L5:
        if ((r2 & 240) != 32) goto L7;
        return true;
    }

    private static char e(byte r1) {
        int[] r0 = C;
        return (char) r0[r1 & 15];
    }

    private static boolean e(byte r1, byte r2) {
        if ((r1 & 246) == 20) goto L5;
    L7:
        return false;
    L5:
        if ((r2 & 240) != 32) goto L7;
        return true;
    }

    private void f(byte r3) {
        this.m.a(' ');
        if ((r3 & 1) != 1) goto L5;
        boolean r0 = true;
    L6:
        a r1 = this.m;
        r1.a((r3 >> 1) & 7, r0);
        return;
    L5:
        r0 = false;
        goto L6
    }

    private static boolean f(byte r1, byte r2) {
        if ((r1 & 240) == 16) goto L5;
    L7:
        return false;
    L5:
        if ((r2 & 192) != 64) goto L7;
        return true;
    }

    private void g(byte r5) {
        if (r5 != 32) goto L5;
        a(2);
        return;
    L5:
        if (r5 != 41) goto L7;
        a(3);
        return;
    L7:
        switch(r5) {
            case 37: goto L15;
            case 38: goto L13;
            case 39: goto L11;
            default: goto L8;
        };
    L8:
        int r0 = this.p;
        if (r0 != 0) goto L18;
        return;
    L18:
        if (r5 == 33) goto L31;
        switch(r5) {
            case 44: goto L27;
            case 45: goto L23;
            case 46: goto L22;
            case 47: goto L21;
            default: goto L42;
        };
    L21:
        this.n = l();
    L22:
        m();
        return;
    L23:
        if (r0 == 1) goto L25;
        return;
    L25:
        if (this.m.c() == true) goto L39;
        this.m.d();
        return;
    L39:
        return;
    L27:
        this.n = Collections.emptyList();
        int r6 = this.p;
        if (r6 == 1) goto L22;
        if (r6 == 3) goto L22;
        return;
    L42:
        return;
    L31:
        this.m.a();
        return;
    L11:
        a(1);
        b(4);
        return;
    L13:
        a(1);
        b(3);
        return;
    L15:
        a(1);
        b(2);
    }

    private static boolean g(byte r1, byte r2) {
        if ((r1 & 247) == 17) goto L5;
    L7:
        return false;
    L5:
        if ((r2 & 240) != 48) goto L7;
        return true;
    }

    private static boolean h(byte r0) {
        if ((r0 & 224) != 0) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean h(byte r1, byte r2) {
        if ((r1 & 247) == 23) goto L5;
    L9:
        return false;
    L5:
        if (r2 < 33) goto L9;
        if (r2 > 35) goto L9;
        return true;
    }

    private void i(byte r3, byte r4) {
        if (k(r3) == false) goto L6;
    L4:
        this.w = false;
        return;
    L6:
        if (j(r3) == true) goto L8;
        return;
    L8:
        if (r4 != 32) goto L10;
    L14:
        this.w = true;
        return;
    L10:
        if (r4 == 47) goto L14;
        switch(r4) {
            case 37: goto L14;
            case 38: goto L14;
            case 39: goto L14;
            default: goto L12;
        };
    L12:
        switch(r4) {
            case 41: goto L14;
            case 42: goto L4;
            case 43: goto L4;
            default: goto L18;
        };
    }

    private static boolean i(byte r1) {
        if ((r1 & 240) != 16) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean j(byte r1) {
        if ((r1 & 247) != 20) goto L5;
        return true;
    L5:
        return false;
    }

    private static boolean k(byte r2) {
        if (1 <= r2) goto L5;
    L7:
        return false;
    L5:
        if (r2 > 15) goto L7;
        return true;
    }

    static /* synthetic */ int[] k() {
        return A;
    }

    private List l() {
        int r0 = this.l.size();
        ArrayList r1 = new ArrayList(r0);
        int r2 = 0;
        int r3 = 2;
        int r4 = 0;
    L3:
        if (r4 >= r0) goto L8;
        z4 r5 = ((a) this.l.get(r4)).a(Integer.MIN_VALUE);
        r1.add(r5);
        if (r5 == null) goto L7;
        r3 = Math.min(r3, r5.j);
    L7:
        r4 = r4 + 1;
        goto L3
    L8:
        ArrayList r6 = new ArrayList(r0);
    L9:
        if (r2 >= r0) goto L17;
        z4 r7 = (z4) r1.get(r2);
        if (r7 == null) goto L16;
        if (r7.j == r3) goto L15;
        r7 = (z4) a1.a(((a) this.l.get(r2)).a(r3));
    L15:
        r6.add(r7);
    L16:
        r2 = r2 + 1;
        goto L9
    L17:
        return r6;
    }

    private boolean l(byte r2) {
        if (h(r2) == false) goto L6;
        this.v = b(r2);
    L6:
        if (this.v != this.j) goto L8;
        return true;
    L8:
        return false;
    }

    private void m() {
        this.m.b(this.p);
        this.l.clear();
        this.l.add(this.m);
    }

    private boolean n() {
        if (this.k != (-9223372036854775807L)) goto L5;
        return false;
    L5:
        if (this.x != (-9223372036854775807L)) goto L8;
        return false;
    L8:
        if ((i() - this.x) < this.k) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // com.applovin.impl.y2, com.applovin.impl.k5
    public void a() {
    }

    @Override // com.applovin.impl.y2, com.applovin.impl.ll
    public /* bridge */ /* synthetic */ void a(long r1) {
        super.a(r1);
    }

    @Override // com.applovin.impl.y2
    protected void a(ol r10) {
        ByteBuffer r11 = (ByteBuffer) a1.a(r10.c);
        this.g.a(r11.array(), r11.limit());
        boolean r1 = false;
    L3:
        int r2 = this.g.a();
        int r3 = this.h;
        if (r2 < r3) goto L65;
        if (r3 != 2) goto L8;
        byte r4 = -4;
    L9:
        int r5 = this.g.w();
        int r6 = this.g.w();
        if ((r4 & 2) != 0) goto L3;
        if ((r4 & 1) != this.i) goto L3;
        byte r7 = (byte) (r5 & 127);
        byte r8 = (byte) (r6 & 127);
        if (r7 != 0) goto L19;
        if (r8 == 0) goto L3;
    L19:
        boolean r9 = this.r;
        if ((r4 & 4) != 4) goto L26;
        boolean[] r12 = F;
        if (r12[r5] == false) goto L26;
        if (r12[r6] == false) goto L26;
        boolean r13 = true;
    L27:
        this.r = r13;
        if (a(r13, r7, r8) == true) goto L3;
        if (this.r == false) goto L32;
        i(r7, r8);
        if (this.w == false) goto L3;
        if (l(r7) == false) goto L3;
        if (h(r7) == true) goto L44;
        this.m.a(a(r7));
        if ((r8 & 224) != 0) goto L63;
    L34:
        r1 = true;
        goto L3
    L63:
        a r14 = this.m;
        char r15 = a(r8);
    L64:
        r14.a(r15);
        goto L34
    L44:
        if (g(r7, r8) == false) goto L47;
        r14 = this.m;
        r15 = e(r8);
        goto L64
    L47:
        if (c(r7, r8) == false) goto L50;
        this.m.a();
        r14 = this.m;
        r15 = a(r7, r8);
        goto L64
    L50:
        if (d(r7, r8) == false) goto L53;
        f(r8);
        goto L34
    L53:
        if (f(r7, r8) == false) goto L56;
        b(r7, r8);
        goto L34
    L56:
        if (h(r7, r8) == false) goto L59;
        a.a(this.m, r8 - 32);
        goto L34
    L59:
        if (e(r7, r8) == false) goto L34;
        g(r8);
        goto L34
    L32:
        if (r9 == false) goto L3;
        m();
    L26:
        r13 = false;
        goto L27
    L8:
        r4 = (byte) this.g.w();
        goto L9
    L65:
        if (r1 == false) goto L92;
        int r16 = this.p;
        if (r16 != 1) goto L69;
    L70:
        this.n = l();
        this.x = i();
        return;
    L69:
        if (r16 == 3) goto L70;
        return;
    }

    @Override // com.applovin.impl.y2, com.applovin.impl.k5
    public void b() {
        super.b();
        this.n = null;
        this.o = null;
        a(0);
        b(4);
        m();
        this.r = false;
        this.s = false;
        this.t = 0;
        this.u = 0;
        this.v = 0;
        this.w = true;
        this.x = -9223372036854775807L;
    }

    @Override // com.applovin.impl.y2
    public /* bridge */ /* synthetic */ void b(ol r1) {
        super.b(r1);
    }

    @Override // com.applovin.impl.y2, com.applovin.impl.k5
    public /* bridge */ /* synthetic */ Object c() {
        return g();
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
    public pl g() {
        pl r0 = super.g();
        if (r0 == null) goto L6;
        return r0;
    L6:
        if (n() == false) goto L11;
        pl r1 = h();
        if (r1 == null) goto L13;
        this.n = Collections.emptyList();
        this.x = -9223372036854775807L;
        kl r4 = e();
        r1.a(i(), r4, Long.MAX_VALUE);
        return r1;
    L13:
        return null;
    L11:
        return null;
    }

    @Override // com.applovin.impl.y2
    protected boolean j() {
        if (this.n == this.o) goto L5;
        return true;
    L5:
        return false;
    }
}
