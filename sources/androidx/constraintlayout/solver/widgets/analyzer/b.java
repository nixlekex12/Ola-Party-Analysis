package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import java.util.ArrayList;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class b {
    private final ArrayList<ConstraintWidget> a;
    private a b;
    private androidx.constraintlayout.solver.widgets.d c;

    public static class a {
        public static int k = 0;
        public static int l = 1;
        public static int m = 2;
        public ConstraintWidget.DimensionBehaviour a;
        public ConstraintWidget.DimensionBehaviour b;
        public int c;
        public int d;
        public int e;
        public int f;
        public int g;
        public boolean h;
        public boolean i;
        public int j;

        static {
        }

        public a() {
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.solver.widgets.analyzer.b$b, reason: collision with other inner class name */
    public interface InterfaceC0031b {
        void a();

        void b(ConstraintWidget r1, a r2);
    }

    public b(androidx.constraintlayout.solver.widgets.d r2) {
        this.a = new ArrayList();
        this.b = new a();
        this.c = r2;
    }

    private boolean a(InterfaceC0031b r6, ConstraintWidget r7, int r8) {
        a r0 = this.b;
        r0.a = r7.B();
        a r1 = this.b;
        r1.b = r7.R();
        a r2 = this.b;
        r2.c = r7.U();
        a r3 = this.b;
        r3.d = r7.y();
        a r4 = this.b;
        r4.i = false;
        r4.j = r8;
        ConstraintWidget.DimensionBehaviour r9 = r4.a;
        ConstraintWidget.DimensionBehaviour r5 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r9 != r5) goto L5;
        boolean r10 = true;
    L7:
        if (r4.b != r5) goto L9;
        boolean r11 = true;
    L11:
        if (r10 == true) goto L13;
    L15:
        boolean r12 = false;
    L16:
        if (r11 == true) goto L18;
    L20:
        boolean r13 = false;
    L22:
        if (r12 == true) goto L24;
    L26:
        if (r13 == true) goto L28;
    L30:
        r6.b(r7, r4);
        r7.Y0(this.b.e);
        r7.z0(this.b.f);
        r7.y0(this.b.h);
        r7.o0(this.b.g);
        a r14 = this.b;
        r14.j = a.k;
        return r14.i;
    L28:
        if (r7.r[1] != 4) goto L30;
        r4.b = ConstraintWidget.DimensionBehaviour.FIXED;
        goto L30
    L24:
        if (r7.r[0] != 4) goto L26;
        r4.a = ConstraintWidget.DimensionBehaviour.FIXED;
        goto L26
    L18:
        if (r7.Y <= 0.0f) goto L20;
        r13 = true;
        goto L22
    L13:
        if (r7.Y <= 0.0f) goto L15;
        r12 = true;
        goto L16
    L9:
        r11 = false;
        goto L11
    L5:
        r10 = false;
        goto L7
    }

    private void b(androidx.constraintlayout.solver.widgets.d r13) {
        int r0 = r13.N0.size();
        boolean r1 = r13.H1(64);
        InterfaceC0031b r2 = r13.w1();
        int r4 = 0;
    L3:
        if (r4 >= r0) goto L61;
        ConstraintWidget r5 = r13.N0.get(r4);
        if ((r5 instanceof androidx.constraintlayout.solver.widgets.f) == true) goto L60;
        if ((r5 instanceof androidx.constraintlayout.solver.widgets.a) == true) goto L60;
        if (r5.f0() == true) goto L60;
        if (r1 == false) goto L23;
        k r6 = r5.e;
        if (r6 == null) goto L23;
        m r7 = r5.f;
        if (r7 == null) goto L23;
        if (r6.e.j == false) goto L23;
        if (r7.e.j == true) goto L60;
    L23:
        ConstraintWidget.DimensionBehaviour r8 = r5.v(0);
        boolean r9 = true;
        ConstraintWidget.DimensionBehaviour r10 = r5.v(1);
        ConstraintWidget.DimensionBehaviour r11 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r8 == r11) goto L26;
    L31:
        boolean r12 = false;
    L32:
        if (r12 == false) goto L34;
    L56:
        r9 = r12;
    L57:
        if (r9 == true) goto L60;
        a(r2, r5, a.k);
        goto L60
    L34:
        if (r13.H1(1) == false) goto L56;
        if ((r5 instanceof androidx.constraintlayout.solver.widgets.j) == true) goto L56;
        if (r8 == r11) goto L39;
    L44:
        if (r10 == r11) goto L46;
    L51:
        if (r8 == r11) goto L54;
        if (r10 != r11) goto L56;
    L54:
        if (r5.Y <= 0.0f) goto L56;
    L46:
        if (r5.q != 0) goto L51;
        if (r8 == r11) goto L51;
        if (r5.c0() == true) goto L51;
        r12 = true;
        goto L51
    L39:
        if (r5.p != 0) goto L44;
        if (r10 == r11) goto L44;
        if (r5.c0() == true) goto L44;
        r12 = true;
        goto L44
    L26:
        if (r5.p == 1) goto L31;
        if (r10 != r11) goto L31;
        if (r5.q == 1) goto L31;
        r12 = true;
    L60:
        r4 = r4 + 1;
        goto L3
    L61:
        r2.a();
    }

    private void c(androidx.constraintlayout.solver.widgets.d r3, String r4, int r5, int r6) {
        int r7 = r3.J();
        int r0 = r3.I();
        r3.O0(0);
        r3.N0(0);
        r3.Y0(r5);
        r3.z0(r6);
        r3.O0(r7);
        r3.N0(r0);
        this.c.f1();
    }

    public long d(androidx.constraintlayout.solver.widgets.d r18, int r19, int r20, int r21, int r22, int r23, int r24, int r25, int r26, int r27) {
        InterfaceC0031b r5 = r18.w1();
        int r6 = r18.N0.size();
        int r7 = r18.U();
        int r8 = r18.y();
        boolean r9 = androidx.constraintlayout.solver.widgets.i.b(r19, TJ.FLAG_FORCESSE3);
        if (r9 == false) goto L5;
    L8:
        boolean r2 = true;
    L9:
        if (r2 == false) goto L43;
        int r12 = 0;
    L11:
        if (r12 >= r6) goto L43;
        ConstraintWidget r13 = r18.N0.get(r12);
        ConstraintWidget.DimensionBehaviour r14 = r13.B();
        ConstraintWidget.DimensionBehaviour r15 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r14 != r15) goto L15;
        boolean r16 = true;
    L17:
        if (r13.R() != r15) goto L19;
        boolean r11 = true;
    L20:
        if (r16 == false) goto L25;
        if (r11 == false) goto L25;
        if (r13.w() <= 0.0f) goto L25;
        boolean r17 = true;
    L27:
        if (r13.c0() == false) goto L31;
        if (r17 == false) goto L31;
    L29:
        r2 = false;
    L31:
        if (r13.e0() == false) goto L35;
        if (r17 == true) goto L29;
    L35:
        if ((r13 instanceof androidx.constraintlayout.solver.widgets.j) == true) goto L29;
        if (r13.c0() == true) goto L29;
        if (r13.e0() == true) goto L29;
        r12 = r12 + 1;
    L25:
        r17 = false;
        goto L27
    L19:
        r11 = false;
        goto L20
    L15:
        r16 = false;
    L43:
        if (r2 == false) goto L46;
        boolean r110 = androidx.constraintlayout.solver.d.r;
    L46:
        if (r22 != 1073741824) goto L48;
        if (r24 != 1073741824) goto L48;
    L49:
        boolean r111 = true;
    L51:
        boolean r3 = r2 & r111;
        if (r3 == false) goto L80;
        int r112 = Math.min(r18.H(), r23);
        int r113 = Math.min(r18.G(), r25);
        if (r22 == 1073741824) goto L56;
    L58:
        if (r24 == 1073741824) goto L60;
    L62:
        if (r22 != 1073741824) goto L65;
        if (r24 != 1073741824) goto L65;
        boolean r10 = r18.s1(r9);
        int r114 = 2;
    L72:
        if (r10 == false) goto L81;
        if (r22 != 1073741824) goto L75;
        boolean r115 = true;
    L76:
        if (r24 != 1073741824) goto L78;
        boolean r4 = true;
    L79:
        r18.c1(r115, r4);
        goto L81
    L78:
        r4 = false;
        goto L79
    L75:
        r115 = false;
    L81:
        if (r10 == false) goto L83;
        if (r114 != 2) goto L83;
        return 0;
    L83:
        int r28 = r18.x1();
        if (r6 <= 0) goto L86;
        b(r18);
    L86:
        e(r18);
        int r29 = this.a.size();
        if (r6 <= 0) goto L89;
        c(r18, "First pass", r7, r8);
    L89:
        if (r29 <= 0) goto L185;
        ConstraintWidget.DimensionBehaviour r30 = r18.B();
        ConstraintWidget.DimensionBehaviour r31 = ConstraintWidget.DimensionBehaviour.WRAP_CONTENT;
        if (r30 != r31) goto L93;
        boolean r116 = true;
    L95:
        if (r18.R() != r31) goto L97;
        boolean r32 = true;
    L98:
        int r33 = Math.max(r18.U(), this.c.J());
        int r117 = Math.max(r18.y(), this.c.I());
        int r118 = 0;
        boolean r119 = false;
    L99:
        if (r118 >= r29) goto L121;
        ConstraintWidget r120 = this.a.get(r118);
        if ((r120 instanceof androidx.constraintlayout.solver.widgets.j) == false) goto L120;
        int r121 = r120.U();
        int r34 = r120.y();
        boolean r1 = a(r5, r120, a.l) | r119;
        int r122 = r120.U();
        int r35 = r120.y();
        if (r122 == r121) goto L111;
        r120.Y0(r122);
        if (r116 == true) goto L108;
    L110:
        boolean r123 = true;
    L112:
        if (r35 == r34) goto L119;
        r120.z0(r35);
        if (r32 == true) goto L116;
    L118:
        r123 = true;
        goto L119
    L116:
        if (r120.s() <= r117) goto L118;
        r117 = Math.max(r117, r120.s() + r120.p(ConstraintAnchor.Type.BOTTOM).f());
    L119:
        r119 = r123 | ((androidx.constraintlayout.solver.widgets.j) r120).r1();
        goto L120
    L108:
        if (r120.N() <= r33) goto L110;
        r33 = Math.max(r33, r120.N() + r120.p(ConstraintAnchor.Type.RIGHT).f());
        goto L110
    L111:
        r123 = r1;
    L120:
        r118 = r118 + 1;
        r28 = r28;
        goto L99
    L121:
        int r210 = r28;
        int r36 = 0;
        int r37 = 2;
    L122:
        if (r36 >= r37) goto L173;
        int r124 = 0;
    L124:
        if (r124 >= r29) goto L170;
        ConstraintWidget r125 = this.a.get(r124);
        if ((r125 instanceof androidx.constraintlayout.solver.widgets.g) == false) goto L130;
        if ((r125 instanceof androidx.constraintlayout.solver.widgets.j) == true) goto L130;
    L143:
        boolean r211 = r3;
        int r212 = r29;
    L169:
        r124 = r124 + 1;
        r29 = r212;
        r3 = r211;
    L130:
        if ((r125 instanceof androidx.constraintlayout.solver.widgets.f) == true) goto L143;
        if (r125.T() == 8) goto L143;
        if (r3 == false) goto L142;
        if (r125.e.e.j == false) goto L142;
        if (r125.f.e.j == true) goto L143;
    L142:
        if ((r125 instanceof androidx.constraintlayout.solver.widgets.j) == true) goto L143;
        int r38 = r125.U();
        int r126 = r125.y();
        r211 = r3;
        int r39 = r125.q();
        int r127 = a.l;
        r212 = r29;
        if (r36 != 1) goto L147;
        r127 = a.m;
    L147:
        boolean r40 = a(r5, r125, r127) | r119;
        int r128 = r125.U();
        int r41 = r125.y();
        if (r128 == r38) goto L155;
        r125.Y0(r128);
        if (r116 == true) goto L152;
    L154:
        boolean r42 = true;
    L156:
        if (r41 == r126) goto L164;
        r125.z0(r41);
        if (r32 == true) goto L160;
    L162:
        r42 = true;
        goto L164
    L160:
        if (r125.s() <= r117) goto L162;
        r117 = Math.max(r117, r125.s() + r125.p(ConstraintAnchor.Type.BOTTOM).f());
    L164:
        if (r125.X() == true) goto L166;
    L168:
        r119 = r42;
        goto L169
    L166:
        if (r39 == r125.q()) goto L168;
        r119 = true;
        goto L169
    L152:
        if (r125.N() <= r33) goto L154;
        r33 = Math.max(r33, r125.N() + r125.p(ConstraintAnchor.Type.RIGHT).f());
        goto L154
    L155:
        r42 = r40;
        goto L156
    L170:
        boolean r213 = r3;
        int r214 = r29;
        if (r119 == false) goto L173;
        c(r18, "intermediate pass", r7, r8);
        r36 = r36 + 1;
        r29 = r214;
        r3 = r213;
        r37 = 2;
        r119 = false;
    L173:
        androidx.constraintlayout.solver.widgets.d r43 = r18;
        if (r119 == false) goto L186;
        c(r43, "2nd pass", r7, r8);
        if (r18.U() >= r33) goto L178;
        r43.Y0(r33);
        boolean r129 = true;
    L180:
        if (r18.y() >= r117) goto L182;
        r43.z0(r117);
        boolean r130 = true;
    L183:
        if (r130 == false) goto L186;
        c(r43, "3rd pass", r7, r8);
        goto L186
    L182:
        r130 = r129;
        goto L183
    L178:
        r129 = false;
    L186:
        r43.K1(r210);
        return 0;
    L97:
        r32 = false;
        goto L98
    L93:
        r116 = false;
        goto L95
    L185:
        r210 = r28;
        r43 = r18;
    L65:
        boolean r131 = r18.t1(r9);
        if (r22 != 1073741824) goto L68;
        r131 = r131 & r18.u1(r9, 0);
        r114 = 1;
    L69:
        if (r24 != 1073741824) goto L71;
        r10 = r18.u1(r9, 1) & r131;
        r114 = r114 + 1;
        goto L72
    L71:
        r10 = r131;
        goto L72
    L68:
        r114 = 0;
        goto L69
    L60:
        if (r18.y() == r113) goto L62;
        r18.z0(r113);
        r18.A1();
        goto L62
    L56:
        if (r18.U() == r112) goto L58;
        r18.Y0(r112);
        r18.A1();
        goto L58
    L80:
        r10 = false;
        r114 = 0;
    L48:
        if (r9 == true) goto L49;
        r111 = false;
        goto L51
    L5:
        if (androidx.constraintlayout.solver.widgets.i.b(r19, 64) == true) goto L8;
        r2 = false;
        goto L9
    }

    public void e(androidx.constraintlayout.solver.widgets.d r6) {
        this.a.clear();
        int r0 = r6.N0.size();
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L10;
        ConstraintWidget r2 = r6.N0.get(r1);
        ConstraintWidget.DimensionBehaviour r3 = r2.B();
        ConstraintWidget.DimensionBehaviour r4 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r3 != r4) goto L7;
    L8:
        this.a.add(r2);
    L9:
        r1 = r1 + 1;
        goto L3
    L7:
        if (r2.R() != r4) goto L9;
    L10:
        r6.A1();
    }
}
