package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.solver.widgets.analyzer.WidgetRun;
import androidx.constraintlayout.solver.widgets.analyzer.m;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintWidget {
    public static float M0 = 0.5f;
    int A;
    boolean A0;
    float B;
    int B0;
    private int[] C;
    int C0;
    private float D;
    boolean D0;
    private boolean E;
    boolean E0;
    private boolean F;
    public float[] F0;
    private boolean G;
    protected ConstraintWidget[] G0;
    private int H;
    protected ConstraintWidget[] H0;
    private int I;
    ConstraintWidget I0;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public ConstraintAnchor f808J;
    ConstraintWidget J0;
    public ConstraintAnchor K;
    public int K0;
    public ConstraintAnchor L;
    public int L0;
    public ConstraintAnchor M;
    public ConstraintAnchor N;
    ConstraintAnchor O;
    ConstraintAnchor P;
    public ConstraintAnchor Q;
    public ConstraintAnchor[] R;
    protected ArrayList<ConstraintAnchor> S;
    private boolean[] T;
    public DimensionBehaviour[] U;
    public ConstraintWidget V;
    int W;
    int X;
    public float Y;
    protected int Z;
    public boolean a;
    protected int a0;
    public WidgetRun[] b;
    protected int b0;
    public androidx.constraintlayout.solver.widgets.analyzer.c c;
    int c0;
    public androidx.constraintlayout.solver.widgets.analyzer.c d;
    int d0;
    public androidx.constraintlayout.solver.widgets.analyzer.k e;
    protected int e0;
    public m f;
    protected int f0;
    public boolean[] g;
    int g0;
    boolean h;
    protected int h0;
    private boolean i;
    protected int i0;
    private boolean j;
    float j0;
    private boolean k;
    float k0;
    private boolean l;
    private Object l0;
    private boolean m;
    private int m0;
    public int n;
    private int n0;
    public int o;
    private String o0;
    public int p;
    private String p0;
    public int q;
    int q0;
    public int[] r;
    int r0;
    public int s;
    int s0;
    public int t;
    int t0;
    public float u;
    boolean u0;
    public int v;
    boolean v0;
    public int w;
    boolean w0;
    public float x;
    boolean x0;
    public boolean y;
    boolean y0;
    public boolean z;
    boolean z0;

    public static final enum DimensionBehaviour extends Enum<DimensionBehaviour> {
        private static final /* synthetic */ DimensionBehaviour[] $VALUES = null;
        public static final DimensionBehaviour FIXED = null;
        public static final DimensionBehaviour MATCH_CONSTRAINT = null;
        public static final DimensionBehaviour MATCH_PARENT = null;
        public static final DimensionBehaviour WRAP_CONTENT = null;

        static {
            DimensionBehaviour r0 = new DimensionBehaviour("FIXED", 0);
            FIXED = r0;
            DimensionBehaviour r1 = new DimensionBehaviour("WRAP_CONTENT", 1);
            WRAP_CONTENT = r1;
            DimensionBehaviour r3 = new DimensionBehaviour("MATCH_CONSTRAINT", 2);
            MATCH_CONSTRAINT = r3;
            DimensionBehaviour r5 = new DimensionBehaviour("MATCH_PARENT", 3);
            MATCH_PARENT = r5;
            $VALUES = new DimensionBehaviour[]{r0, r1, r3, r5};
        }

        private DimensionBehaviour(String r1, int r2) {
            super(r1, r2);
        }

        public static DimensionBehaviour valueOf(String r1) {
            return (DimensionBehaviour) Enum.valueOf(DimensionBehaviour.class, r1);
        }

        public static DimensionBehaviour[] values() {
            return (DimensionBehaviour[]) $VALUES.clone();
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;
        static final /* synthetic */ int[] b = null;

        static {
            int[] r0 = new int[DimensionBehaviour.values().length];
            b = r0;
            r0[DimensionBehaviour.FIXED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L21
        L36:
            b[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L22
        L46:
            b[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L23
        L58:
            b[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;     // Catch: NoSuchFieldError -> L24
        L10:
            int[] r4 = new int[ConstraintAnchor.Type.values().length];
            a = r4;
            r4[ConstraintAnchor.Type.LEFT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L25
        L38:
            a[ConstraintAnchor.Type.TOP.ordinal()] = 2;     // Catch: NoSuchFieldError -> L26
        L44:
            a[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L27
        L52:
            a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;     // Catch: NoSuchFieldError -> L28
        L34:
            a[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;     // Catch: NoSuchFieldError -> L29
        L42:
            a[ConstraintAnchor.Type.CENTER.ordinal()] = 6;     // Catch: NoSuchFieldError -> L30
        L56:
            a[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;     // Catch: NoSuchFieldError -> L31
        L40:
            a[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;     // Catch: NoSuchFieldError -> L32
        L48:
            a[ConstraintAnchor.Type.NONE.ordinal()] = 9;     // Catch: NoSuchFieldError -> L33
            return;
        }
    }

    static {
    }

    public ConstraintWidget() {
        this.b = new WidgetRun[2];
        this.g = new boolean[]{true, true};
        this.i = true;
        this.k = true;
        this.n = -1;
        this.o = -1;
        this.r = new int[2];
        this.u = 1.0f;
        this.x = 1.0f;
        this.A = -1;
        this.B = 1.0f;
        this.C = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.f808J = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.K = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.L = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.M = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.N = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.O = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.P = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor r3 = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.Q = r3;
        this.R = new ConstraintAnchor[]{this.f808J, this.L, this.K, this.M, this.N, r3};
        this.S = new ArrayList();
        this.T = new boolean[2];
        DimensionBehaviour r4 = DimensionBehaviour.FIXED;
        this.U = new DimensionBehaviour[]{r4, r4};
        this.V = null;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0;
        this.f0 = 0;
        this.g0 = 0;
        float r5 = M0;
        this.j0 = r5;
        this.k0 = r5;
        this.m0 = 0;
        this.n0 = 0;
        this.o0 = null;
        this.p0 = null;
        this.A0 = false;
        this.B0 = 0;
        this.C0 = 0;
        this.F0 = new float[]{-1.0f, -1.0f};
        this.G0 = new ConstraintWidget[]{null, null};
        this.H0 = new ConstraintWidget[]{null, null};
        this.I0 = null;
        this.J0 = null;
        this.K0 = -1;
        this.L0 = -1;
        d();
    }

    private boolean b0(int r5) {
        int r6 = r5 * 2;
        ConstraintAnchor[] r0 = this.R;
        ConstraintAnchor r1 = r0[r6];
        ConstraintAnchor r2 = r1.f;
        if (r2 != null) goto L5;
    L11:
        return false;
    L5:
        if (r2.f == r1) goto L11;
        ConstraintAnchor r7 = r0[r6 + 1];
        ConstraintAnchor r3 = r7.f;
        if (r3 == null) goto L11;
        if (r3.f != r7) goto L11;
        return true;
    }

    private void d() {
        this.S.add(this.f808J);
        this.S.add(this.K);
        this.S.add(this.L);
        this.S.add(this.M);
        this.S.add(this.O);
        this.S.add(this.P);
        this.S.add(this.Q);
        this.S.add(this.N);
    }

    private void i(androidx.constraintlayout.solver.d r32, boolean r33, boolean r34, boolean r35, boolean r36, SolverVariable r37, SolverVariable r38, DimensionBehaviour r39, boolean r40, ConstraintAnchor r41, ConstraintAnchor r42, int r43, int r44, int r45, int r46, float r47, boolean r48, boolean r49, boolean r50, boolean r51, boolean r52, int r53, int r54, int r55, int r56, float r57, boolean r58) {
        SolverVariable r9 = r32.q(r41);
        SolverVariable r8 = r32.q(r42);
        SolverVariable r7 = r32.q(r41.j());
        SolverVariable r6 = r32.q(r42.j());
        androidx.constraintlayout.solver.d.x();
        boolean r16 = r41.o();
        boolean r17 = r42.o();
        boolean r18 = this.Q.o();
        if (r17 == false) goto L5;
        int r5 = (r16 ? 1 : 0) + 1;
    L6:
        if (r18 == false) goto L8;
        r5 = r5 + 1;
    L8:
        if (r48 == false) goto L10;
        int r19 = 3;
    L11:
        int r12 = a.b[r39.ordinal()];
        if (r12 != 1) goto L14;
    L19:
        int r13 = r19;
    L20:
        boolean r110 = false;
    L25:
        if (this.n0 != 8) goto L27;
        int r2 = 0;
        r110 = false;
    L28:
        if (r58 == false) goto L36;
        if (r16 == true) goto L33;
        if (r17 == true) goto L33;
        if (r18 == true) goto L33;
        r32.f(r9, r43);
    L33:
        if (r16 == false) goto L36;
        if (r17 == true) goto L36;
        int r10 = 8;
        r32.e(r9, r7, r41.f(), 8);
    L37:
        if (r110 == true) goto L50;
        if (r40 == false) goto L45;
        r32.e(r8, r9, 0, 3);
        if (r45 <= 0) goto L43;
        r32.h(r8, r9, r45, 8);
    L43:
        if (r46 >= Integer.MAX_VALUE) goto L46;
        r32.j(r8, r9, r46, 8);
    L46:
        int r24 = r55;
        int r1 = r56;
    L47:
        boolean r25 = r110;
    L48:
        int r23 = r5;
    L100:
        if (r58 == false) goto L322;
        if (r50 == false) goto L103;
        int r3 = 0;
        char r11 = 2;
        char r30 = 1;
    L323:
        if (r23 >= r11) goto L355;
        if (r34 == false) goto L356;
        if (r36 == false) goto L357;
        r32.h(r9, r37, r3, 8);
        if (r33 == false) goto L329;
    L332:
        char r4 = 1;
    L333:
        if (r33 == true) goto L344;
        ConstraintAnchor r14 = this.N.f;
        if (r14 == null) goto L344;
        ConstraintWidget r15 = r14.d;
        if (r15.Y == 0.0f) goto L343;
        DimensionBehaviour[] r20 = r15.U;
        DimensionBehaviour r21 = r20[r3];
        DimensionBehaviour r22 = DimensionBehaviour.MATCH_CONSTRAINT;
        if (r21 != r22) goto L343;
        if (r20[r30] != r22) goto L343;
    L345:
        if (r30 == 0) goto L358;
        r32.h(r38, r8, r3, 8);
        return;
    L358:
        return;
    L343:
        r30 = 0;
    L344:
        r30 = r4;
        goto L345
    L329:
        if (this.N.f == null) goto L332;
        r4 = 0;
        goto L333
    L357:
        return;
    L356:
        return;
    L355:
        return;
    L103:
        if (r16 == true) goto L107;
        if (r17 == true) goto L107;
        if (r18 == true) goto L107;
    L301:
        SolverVariable r26 = r8;
        int r27 = 0;
        boolean r111 = r34;
    L302:
        if (r111 == false) goto L352;
        if (r36 == true) goto L305;
        return;
    L305:
        if (r42.f == null) goto L308;
        r27 = r42.f();
    L308:
        if (r6 != r38) goto L310;
        return;
    L310:
        if (this.j == true) goto L312;
    L320:
        r32.h(r38, r26, r27, 5);
        return;
    L312:
        if (r26.g == false) goto L320;
        ConstraintWidget r28 = this.V;
        if (r28 == null) goto L320;
        d r29 = (d) r28;
        if (r33 == false) goto L318;
        r29.l1(r42);
        return;
    L318:
        r29.q1(r42);
        return;
    L352:
        return;
    L107:
        if (r16 == false) goto L110;
        if (r17 == false) goto L301;
    L110:
        if (r16 == true) goto L126;
        if (r17 == false) goto L126;
        r32.e(r8, r6, -r42.f(), 8);
        if (r34 == false) goto L301;
        if (this.j == true) goto L117;
    L124:
        r32.h(r9, r37, 0, 5);
        goto L301
    L117:
        if (r9.g == false) goto L124;
        ConstraintWidget r31 = this.V;
        if (r31 == null) goto L124;
        d r59 = (d) r31;
        if (r33 == false) goto L123;
        r59.m1(r41);
        goto L301
    L123:
        r59.r1(r41);
    L126:
        if (r16 == false) goto L301;
        if (r17 == false) goto L301;
        ConstraintWidget r60 = r41.f.d;
        ConstraintWidget r61 = r42.f.d;
        ConstraintWidget r62 = L();
        int r112 = 6;
        if (r25 == false) goto L193;
        if (r13 != 0) goto L151;
        if (r1 != 0) goto L140;
        if (r24 != 0) goto L140;
        if (r7.g == true) goto L136;
    L139:
        boolean r63 = false;
        boolean r64 = true;
        boolean r210 = false;
        int r211 = 8;
        int r212 = 8;
    L142:
        if ((r60 instanceof androidx.constraintlayout.solver.widgets.a) == false) goto L144;
    L147:
        int r213 = 6;
        int r214 = 4;
    L148:
        boolean r113 = r63;
        boolean r114 = r64;
    L149:
        r38 = r38;
    L210:
        if (r210 == false) goto L214;
        if (r7 != r6) goto L214;
        if (r60 == r62) goto L214;
        r210 = false;
        boolean r215 = false;
    L215:
        if (r113 == false) goto L224;
        if (r25 == true) goto L222;
        if (r49 == true) goto L222;
        if (r51 == true) goto L222;
        if (r7 != r37) goto L222;
        if (r6 != r38) goto L222;
        r111 = false;
        r213 = 8;
        r211 = 8;
        r215 = false;
    L223:
        SolverVariable r310 = r8;
        SolverVariable r65 = r7;
        SolverVariable r66 = r6;
        ConstraintWidget r216 = r62;
        r32.c(r9, r65, r41.f(), r47, r66, r310, r42.f(), r213);
    L225:
        boolean r67 = r215;
        if (this.n0 == 8) goto L228;
    L230:
        if (r210 == false) goto L241;
        if (r111 == false) goto L239;
        if (r7 == r6) goto L239;
        if (r25 == true) goto L239;
        if ((r60 instanceof androidx.constraintlayout.solver.widgets.a) == false) goto L237;
    L238:
        int r68 = 6;
    L240:
        r32.h(r9, r7, r41.f(), r68);
        r26 = r310;
        r32.j(r26, r6, -r42.f(), r68);
        r211 = r68;
    L242:
        if (r111 == false) goto L249;
        if (r52 == false) goto L249;
        if ((r60 instanceof androidx.constraintlayout.solver.widgets.a) == true) goto L249;
        if ((r61 instanceof androidx.constraintlayout.solver.widgets.a) == true) goto L249;
        int r69 = 6;
        r67 = true;
        int r70 = 6;
    L250:
        if (r67 == false) goto L283;
        if (r114 == false) goto L273;
        if (r51 == false) goto L254;
        if (r35 == false) goto L273;
    L254:
        ConstraintWidget r71 = r216;
        if (r60 == r71) goto L260;
        if (r61 == r71) goto L260;
        r112 = r69;
    L260:
        if ((r60 instanceof f) == false) goto L262;
    L263:
        r112 = 5;
    L265:
        if ((r60 instanceof androidx.constraintlayout.solver.widgets.a) == false) goto L267;
    L268:
        r112 = 5;
    L269:
        if (r51 == false) goto L271;
        int r72 = 5;
    L272:
        r69 = Math.max(r72, r69);
    L274:
        if (r111 == false) goto L281;
        r69 = Math.min(r70, r69);
        if (r48 == false) goto L281;
        if (r51 == true) goto L281;
        if (r60 == r71) goto L280;
        if (r61 != r71) goto L281;
    L280:
        int r73 = 4;
    L282:
        r32.e(r9, r7, r41.f(), r73);
        r32.e(r26, r6, -r42.f(), r73);
    L281:
        r73 = r69;
        goto L282
    L271:
        r72 = r112;
        goto L272
    L267:
        if ((r61 instanceof androidx.constraintlayout.solver.widgets.a) == false) goto L269;
    L262:
        if ((r61 instanceof f) == false) goto L265;
    L273:
        r71 = r216;
    L283:
        if (r111 == true) goto L285;
    L290:
        if (r111 == false) goto L300;
        if (r25 == false) goto L300;
        if (r45 != 0) goto L300;
        if (r24 != 0) goto L300;
        if (r25 == true) goto L296;
    L298:
        r27 = 0;
        int r74 = 5;
    L299:
        r32.h(r26, r9, r27, r74);
        goto L302
    L296:
        if (r13 != 3) goto L298;
        r74 = 8;
        r27 = 0;
    L300:
        r27 = 0;
        goto L302
    L285:
        if (r37 != r7) goto L287;
        int r75 = r41.f();
    L288:
        if (r7 == r37) goto L290;
        r32.h(r9, r37, r75, 5);
        goto L290
    L287:
        r75 = 0;
    L249:
        r69 = r214;
        r70 = r211;
        goto L250
    L237:
        if ((r61 instanceof androidx.constraintlayout.solver.widgets.a) == true) goto L238;
    L239:
        r68 = r211;
        goto L240
    L241:
        r26 = r310;
        goto L242
    L228:
        if (r42.m() == true) goto L230;
        return;
    L222:
        r111 = r34;
        goto L223
    L224:
        r310 = r8;
        r216 = r62;
        r111 = r34;
    L214:
        r215 = true;
        goto L215
    L144:
        if ((r61 instanceof androidx.constraintlayout.solver.widgets.a) == true) goto L147;
        r214 = r212;
        r213 = 6;
        goto L148
    L136:
        if (r6.g == false) goto L139;
        r32.e(r9, r7, r41.f(), 8);
        r32.e(r8, r6, -r42.f(), 8);
        return;
    L140:
        r63 = true;
        r64 = false;
        r210 = true;
        r211 = 5;
        r212 = 5;
        goto L142
    L151:
        if (r13 != 1) goto L155;
        r113 = true;
        r114 = false;
        r210 = true;
        r213 = 6;
        r214 = 4;
    L153:
        r211 = 8;
        goto L210
    L155:
        if (r13 == 3) goto L157;
        r38 = r38;
        r113 = false;
        r114 = false;
        r210 = false;
    L208:
        r213 = 6;
        r214 = 4;
    L209:
        r211 = 5;
        goto L210
    L157:
        if (this.A != (-1)) goto L165;
        r113 = true;
        r114 = true;
        r210 = true;
        if (r51 == false) goto L163;
        if (r34 == false) goto L162;
        r213 = 5;
    L164:
        r214 = 5;
        goto L153
    L162:
        r213 = 4;
        goto L164
    L163:
        r213 = 8;
        goto L164
    L165:
        if (r48 == false) goto L179;
        if (r54 == 2) goto L173;
        if (r54 == 1) goto L173;
        boolean r76 = false;
    L174:
        if (r76 == true) goto L176;
        int r77 = 8;
        int r78 = 5;
    L177:
        r211 = r77;
        r214 = r78;
        r113 = true;
        r114 = true;
        r210 = true;
        r213 = 6;
        goto L149
    L176:
        r77 = 5;
        r78 = 4;
    L173:
        r76 = true;
        goto L174
    L179:
        if (r1 <= 0) goto L181;
        r38 = r38;
        r113 = true;
        r114 = true;
        r210 = true;
        r213 = 6;
        r214 = 5;
        goto L209
    L181:
        if (r1 != 0) goto L190;
        if (r24 != 0) goto L190;
        if (r51 == true) goto L185;
        r38 = r38;
        r113 = true;
        r114 = true;
        r210 = true;
        r213 = 6;
        r214 = 8;
        goto L209
    L185:
        if (r60 == r62) goto L188;
        if (r61 == r62) goto L188;
        int r79 = 4;
    L189:
        r38 = r38;
        r211 = r79;
        r113 = true;
        r114 = true;
        r210 = true;
        r213 = 6;
        r214 = 4;
    L188:
        r79 = 5;
    L190:
        r113 = true;
        r114 = true;
    L207:
        r210 = true;
        goto L208
    L193:
        if (r7.g == true) goto L195;
    L206:
        r113 = true;
        r114 = false;
        goto L207
    L195:
        if (r6.g == false) goto L206;
        SolverVariable r510 = r7;
        SolverVariable r511 = r6;
        SolverVariable r512 = r8;
        r32.c(r9, r510, r41.f(), r47, r511, r512, r42.f(), 8);
        if (r34 == false) goto L348;
        if (r36 == true) goto L200;
        return;
    L200:
        if (r42.f == null) goto L202;
        int r80 = r42.f();
    L203:
        if (r6 == r38) goto L350;
        r32.h(r38, r8, r80, 5);
        return;
    L350:
        return;
    L202:
        r80 = 0;
        goto L203
    L348:
        return;
    L322:
        r3 = 0;
        r11 = 2;
        r30 = 1;
        goto L323
    L45:
        r32.e(r8, r9, r2, r10);
        goto L46
    L50:
        if (r5 == 2) goto L60;
        if (r48 == true) goto L60;
        if (r13 == 1) goto L55;
        if (r13 != 0) goto L60;
    L55:
        int r81 = Math.max(r55, r2);
        if (r56 <= 0) goto L58;
        r81 = Math.min(r56, r81);
    L58:
        r32.e(r8, r9, r81, 8);
        r24 = r55;
        r1 = r56;
        r7 = r7;
        r8 = r8;
        r25 = false;
    L60:
        if (r55 != (-2)) goto L62;
        int r115 = r2;
    L63:
        if (r56 != (-2)) goto L65;
        r1 = r2;
    L66:
        if (r2 > 0) goto L68;
    L70:
        if (r115 <= 0) goto L72;
        r32.h(r8, r9, r115, 8);
        r2 = Math.max(r2, r115);
    L72:
        if (r1 <= 0) goto L82;
        if (r34 == true) goto L75;
    L77:
        boolean r82 = true;
    L78:
        if (r82 == false) goto L80;
        int r83 = 8;
        r32.j(r8, r9, r1, 8);
    L81:
        r2 = Math.min(r2, r1);
    L84:
        if (r13 != 1) goto L90;
        if (r34 == false) goto L87;
        r32.e(r8, r9, r2, r83);
    L88:
        r24 = r115;
        goto L47
    L87:
        r32.e(r8, r9, r2, 5);
        r32.j(r8, r9, r2, r83);
        goto L88
    L90:
        if (r13 != 2) goto L99;
        ConstraintAnchor.Type r84 = r41.k();
        ConstraintAnchor.Type r85 = ConstraintAnchor.Type.TOP;
        if (r84 != r85) goto L94;
    L97:
        SolverVariable r86 = r32.q(this.V.p(r85));
        ConstraintWidget r87 = this.V;
        ConstraintAnchor.Type r88 = ConstraintAnchor.Type.BOTTOM;
    L98:
        SolverVariable r89 = r32.q(r87.p(r88));
        SolverVariable r116 = r86;
        androidx.constraintlayout.solver.b r90 = r32.r();
        int r410 = r115;
        r6 = r6;
        r7 = r7;
        r23 = r5 == true ? 1 : 0;
        r8 = r8;
        r32.d(r90.k(r8, r9, r89, r116, r57));
        r36 = r36;
        r24 = r410;
        r25 = false;
        goto L100
    L94:
        if (r41.k() == ConstraintAnchor.Type.BOTTOM) goto L97;
        r86 = r32.q(this.V.p(ConstraintAnchor.Type.LEFT));
        r87 = this.V;
        r88 = ConstraintAnchor.Type.RIGHT;
        goto L98
    L99:
        r7 = r7;
        r8 = r8;
        int r411 = r115;
        r6 = r6;
        r23 = r5;
        r24 = r411;
        r25 = r110;
        r36 = true;
        goto L100
    L80:
        r83 = 8;
        goto L81
    L75:
        if (r13 != 1) goto L77;
        r82 = false;
        goto L78
    L82:
        r83 = 8;
        goto L84
    L68:
        if (r13 == 1) goto L70;
        r2 = 0;
        goto L70
    L65:
        r1 = r56;
        goto L66
    L62:
        r115 = r55;
    L36:
        r10 = 8;
        goto L37
    L27:
        r2 = r44;
        goto L28
    L14:
        if (r12 == 2) goto L19;
        if (r12 == 3) goto L19;
        if (r12 != 4) goto L19;
        r13 = r19;
        if (r13 == 4) goto L20;
        r110 = true;
        goto L25
    L10:
        r19 = r53;
        goto L11
    L5:
        r5 = r16 ? 1 : 0;
        goto L6
    }

    public int A() {
        return this.B0;
    }

    public void A0(float r1) {
        this.j0 = r1;
    }

    public DimensionBehaviour B() {
        return this.U[0];
    }

    public void B0(int r1) {
        this.B0 = r1;
    }

    public int C() {
        ConstraintAnchor r0 = this.f808J;
        int r1 = 0;
        if (r0 == null) goto L5;
        r1 = 0 + r0.g;
    L5:
        ConstraintAnchor r2 = this.L;
        if (r2 != null) goto L8;
        return r1;
    L8:
        return r1 + r2.g;
    }

    public void C0(int r1, int r2) {
        this.a0 = r1;
        int r3 = r2 - r1;
        this.W = r3;
        int r4 = this.h0;
        if (r3 >= r4) goto L6;
        this.W = r4;
        return;
    }

    public int D() {
        return this.H;
    }

    public void D0(DimensionBehaviour r3) {
        this.U[0] = r3;
    }

    public int E() {
        return this.I;
    }

    public void E0(int r1, int r2, int r3, float r4) {
        this.p = r1;
        this.s = r2;
        if (r3 != Integer.MAX_VALUE) goto L5;
        r3 = 0;
    L5:
        this.t = r3;
        this.u = r4;
        if (r4 > 0.0f) goto L8;
        return;
    L8:
        if (r4 >= 1.0f) goto L13;
        if (r1 != 0) goto L14;
        this.p = 2;
        return;
    L14:
        return;
    }

    public int F(int r2) {
        if (r2 != 0) goto L6;
        return U();
    L6:
        if (r2 == 1) goto L8;
        return 0;
    L8:
        return y();
    }

    public void F0(float r3) {
        this.F0[0] = r3;
    }

    public int G() {
        return this.C[1];
    }

    protected void G0(int r2, boolean r3) {
        this.T[r2] = r3;
    }

    public int H() {
        return this.C[0];
    }

    public void H0(boolean r1) {
        this.F = r1;
    }

    public int I() {
        return this.i0;
    }

    public void I0(boolean r1) {
        this.G = r1;
    }

    public int J() {
        return this.h0;
    }

    public void J0(int r1, int r2) {
        this.H = r1;
        this.I = r2;
        M0(false);
    }

    public ConstraintWidget K(int r3) {
        if (r3 != 0) goto L10;
        ConstraintAnchor r4 = this.L;
        ConstraintAnchor r0 = r4.f;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.f == r4) goto L8;
        return null;
    L8:
        return r0.d;
    L10:
        if (r3 != 1) goto L20;
        ConstraintAnchor r5 = this.M;
        ConstraintAnchor r1 = r5.f;
        if (r1 != null) goto L14;
        return null;
    L14:
        if (r1.f == r5) goto L16;
        return null;
    L16:
        return r1.d;
    L20:
        return null;
    }

    public void K0(int r3) {
        this.C[1] = r3;
    }

    public ConstraintWidget L() {
        return this.V;
    }

    public void L0(int r3) {
        this.C[0] = r3;
    }

    public ConstraintWidget M(int r3) {
        if (r3 != 0) goto L10;
        ConstraintAnchor r4 = this.f808J;
        ConstraintAnchor r0 = r4.f;
        if (r0 != null) goto L6;
        return null;
    L6:
        if (r0.f == r4) goto L8;
        return null;
    L8:
        return r0.d;
    L10:
        if (r3 != 1) goto L20;
        ConstraintAnchor r5 = this.K;
        ConstraintAnchor r1 = r5.f;
        if (r1 != null) goto L14;
        return null;
    L14:
        if (r1.f == r5) goto L16;
        return null;
    L16:
        return r1.d;
    L20:
        return null;
    }

    public void M0(boolean r1) {
        this.i = r1;
    }

    public int N() {
        return V() + this.W;
    }

    public void N0(int r1) {
        if (r1 >= 0) goto L4;
        r1 = 0;
    L4:
        this.i0 = r1;
    }

    public WidgetRun O(int r2) {
        if (r2 != 0) goto L6;
        return this.e;
    L6:
        if (r2 == 1) goto L8;
        return null;
    L8:
        return this.f;
    }

    public void O0(int r1) {
        if (r1 >= 0) goto L4;
        r1 = 0;
    L4:
        this.h0 = r1;
    }

    public float P() {
        return this.k0;
    }

    public void P0(int r1, int r2) {
        this.a0 = r1;
        this.b0 = r2;
    }

    public int Q() {
        return this.C0;
    }

    public void Q0(ConstraintWidget r1) {
        this.V = r1;
    }

    public DimensionBehaviour R() {
        return this.U[1];
    }

    public void R0(float r1) {
        this.k0 = r1;
    }

    public int S() {
        int r1 = 0;
        if (this.f808J == null) goto L6;
        r1 = 0 + this.K.g;
    L6:
        if (this.L != null) goto L8;
        return r1;
    L8:
        return r1 + this.M.g;
    }

    public void S0(int r1) {
        this.C0 = r1;
    }

    public int T() {
        return this.n0;
    }

    public void T0(int r1, int r2) {
        this.b0 = r1;
        int r3 = r2 - r1;
        this.X = r3;
        int r4 = this.i0;
        if (r3 >= r4) goto L6;
        this.X = r4;
        return;
    }

    public int U() {
        if (this.n0 != 8) goto L7;
        return 0;
    L7:
        return this.W;
    }

    public void U0(DimensionBehaviour r3) {
        this.U[1] = r3;
    }

    public int V() {
        ConstraintWidget r0 = this.V;
        if (r0 == null) goto L9;
        if ((r0 instanceof d) == false) goto L9;
        return ((d) r0).T0 + this.a0;
    L9:
        return this.a0;
    }

    public void V0(int r1, int r2, int r3, float r4) {
        this.q = r1;
        this.v = r2;
        if (r3 != Integer.MAX_VALUE) goto L5;
        r3 = 0;
    L5:
        this.w = r3;
        this.x = r4;
        if (r4 > 0.0f) goto L8;
        return;
    L8:
        if (r4 >= 1.0f) goto L13;
        if (r1 != 0) goto L14;
        this.q = 2;
        return;
    L14:
        return;
    }

    public int W() {
        ConstraintWidget r0 = this.V;
        if (r0 == null) goto L9;
        if ((r0 instanceof d) == false) goto L9;
        return ((d) r0).U0 + this.b0;
    L9:
        return this.b0;
    }

    public void W0(float r3) {
        this.F0[1] = r3;
    }

    public boolean X() {
        return this.E;
    }

    public void X0(int r1) {
        this.n0 = r1;
    }

    public boolean Y(int r5) {
        if (r5 != 0) goto L18;
        if (this.f808J.f == null) goto L7;
        int r6 = 1;
    L9:
        if (this.L.f == null) goto L11;
        int r3 = 1;
    L13:
        if ((r6 + r3) < 2) goto L34;
        return false;
    L34:
        return true;
    L11:
        r3 = 0;
        goto L13
    L7:
        r6 = 0;
        goto L9
    L18:
        if (this.K.f == null) goto L20;
        int r7 = 1;
    L22:
        if (this.M.f == null) goto L24;
        int r4 = 1;
    L25:
        int r8 = r7 + r4;
        if (this.N.f == null) goto L28;
        int r9 = 1;
    L30:
        if ((r8 + r9) < 2) goto L35;
        return false;
    L35:
        return true;
    L28:
        r9 = 0;
        goto L30
    L24:
        r4 = 0;
        goto L25
    L20:
        r7 = 0;
        goto L22
    }

    public void Y0(int r2) {
        this.W = r2;
        int r0 = this.h0;
        if (r2 >= r0) goto L6;
        this.W = r0;
        return;
    }

    public boolean Z() {
        int r0 = this.S.size();
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L9;
        if (this.S.get(r2).m() == true) goto L6;
        r2 = r2 + 1;
        goto L3
    L6:
        return true;
    L9:
        return false;
    }

    public void Z0(int r1) {
        this.a0 = r1;
    }

    public void a0(ConstraintAnchor.Type r1, ConstraintWidget r2, ConstraintAnchor.Type r3, int r4, int r5) {
        p(r1).b(r2.p(r3), r4, r5, true);
    }

    public void a1(int r1) {
        this.b0 = r1;
    }

    public void b1(boolean r4, boolean r5, boolean r6, boolean r7) {
        if (this.A != (-1)) goto L13;
        if (r6 == false) goto L7;
        if (r7 == true) goto L7;
        this.A = 0;
    L7:
        if (r6 == true) goto L13;
        if (r7 == false) goto L13;
        this.A = 1;
        if (this.Z != (-1)) goto L13;
        this.B = 1.0f / this.B;
    L13:
        if (this.A != 0) goto L20;
        if (this.K.o() == true) goto L17;
    L18:
        this.A = 1;
    L27:
        if (this.A != (-1)) goto L47;
        if (this.K.o() == false) goto L37;
        if (this.M.o() == false) goto L37;
        if (this.f808J.o() == false) goto L37;
        if (this.L.o() == true) goto L47;
    L37:
        if (this.K.o() == false) goto L42;
        if (this.M.o() == false) goto L42;
        this.A = 0;
    L42:
        if (this.f808J.o() == false) goto L47;
        if (this.L.o() == false) goto L47;
        this.B = 1.0f / this.B;
        this.A = 1;
    L47:
        if (this.A != (-1)) goto L58;
        int r8 = this.s;
        if (r8 > 0) goto L51;
    L53:
        if (r8 == 0) goto L55;
        return;
    L55:
        if (this.v <= 0) goto L61;
        this.B = 1.0f / this.B;
        this.A = 1;
        return;
    L61:
        return;
    L51:
        if (this.v != 0) goto L53;
        this.A = 0;
        return;
    L58:
        return;
    L17:
        if (this.M.o() == false) goto L18;
    L20:
        if (this.A != 1) goto L27;
        if (this.f808J.o() == true) goto L24;
    L25:
        this.A = 0;
        goto L27
    L24:
        if (this.L.o() == true) goto L27;
        goto L25
    }

    public boolean c0() {
        ConstraintAnchor r0 = this.f808J;
        ConstraintAnchor r1 = r0.f;
        if (r1 != null) goto L5;
    L6:
        ConstraintAnchor r2 = this.L;
        ConstraintAnchor r3 = r2.f;
        if (r3 != null) goto L9;
        return false;
    L9:
        if (r3.f != r2) goto L15;
        return true;
    L15:
        return false;
    L5:
        if (r1.f != r0) goto L6;
        return true;
    }

    public void c1(boolean r8, boolean r9) {
        boolean r10 = r8 & this.e.k();
        boolean r11 = r9 & this.f.k();
        androidx.constraintlayout.solver.widgets.analyzer.k r0 = this.e;
        int r1 = r0.h.g;
        m r2 = this.f;
        int r3 = r2.h.g;
        int r4 = r0.i.g;
        int r5 = r2.i.g;
        int r6 = r5 - r3;
        if ((r4 - r1) < 0) goto L15;
        if (r6 < 0) goto L15;
        if (r1 == Integer.MIN_VALUE) goto L15;
        if (r1 == Integer.MAX_VALUE) goto L15;
        if (r3 == Integer.MIN_VALUE) goto L15;
        if (r3 == Integer.MAX_VALUE) goto L15;
        if (r4 == Integer.MIN_VALUE) goto L15;
        if (r4 == Integer.MAX_VALUE) goto L15;
        if (r5 == Integer.MIN_VALUE) goto L15;
        if (r5 == Integer.MAX_VALUE) goto L15;
    L16:
        int r7 = r4 - r1;
        int r12 = r5 - r3;
        if (r10 == false) goto L19;
        this.a0 = r1;
    L19:
        if (r11 == false) goto L22;
        this.b0 = r3;
    L22:
        if (this.n0 != 8) goto L25;
        this.W = 0;
        this.X = 0;
        return;
    L25:
        if (r10 == true) goto L27;
    L34:
        if (r11 == true) goto L36;
        return;
    L36:
        if (this.U[1] != DimensionBehaviour.FIXED) goto L40;
        int r13 = this.X;
        if (r12 >= r13) goto L40;
        r12 = r13;
    L40:
        this.X = r12;
        int r14 = this.i0;
        if (r12 >= r14) goto L45;
        this.X = r14;
        return;
    L45:
        return;
    L27:
        if (this.U[0] != DimensionBehaviour.FIXED) goto L31;
        int r15 = this.W;
        if (r7 >= r15) goto L31;
        r7 = r15;
    L31:
        this.W = r7;
        int r16 = this.h0;
        if (r7 >= r16) goto L34;
        this.W = r16;
    L15:
        r4 = 0;
        r1 = 0;
        r5 = 0;
        r3 = 0;
        goto L16
    }

    public boolean d0() {
        return this.F;
    }

    public void d1(androidx.constraintlayout.solver.d r7, boolean r8) {
        int r0 = r7.y(this.f808J);
        int r1 = r7.y(this.K);
        int r2 = r7.y(this.L);
        int r9 = r7.y(this.M);
        if (r8 == false) goto L11;
        androidx.constraintlayout.solver.widgets.analyzer.k r3 = this.e;
        if (r3 == null) goto L11;
        DependencyNode r4 = r3.h;
        if (r4.j == false) goto L11;
        DependencyNode r5 = r3.i;
        if (r5.j == false) goto L11;
        r0 = r4.g;
        r2 = r5.g;
    L11:
        if (r8 == false) goto L19;
        m r10 = this.f;
        if (r10 == null) goto L19;
        DependencyNode r6 = r10.h;
        if (r6.j == false) goto L19;
        DependencyNode r11 = r10.i;
        if (r11.j == false) goto L19;
        r1 = r6.g;
        r9 = r11.g;
    L19:
        int r12 = r9 - r1;
        if ((r2 - r0) < 0) goto L32;
        if (r12 < 0) goto L32;
        if (r0 == Integer.MIN_VALUE) goto L32;
        if (r0 == Integer.MAX_VALUE) goto L32;
        if (r1 == Integer.MIN_VALUE) goto L32;
        if (r1 == Integer.MAX_VALUE) goto L32;
        if (r2 == Integer.MIN_VALUE) goto L32;
        if (r2 == Integer.MAX_VALUE) goto L32;
        if (r9 == Integer.MIN_VALUE) goto L32;
        if (r9 == Integer.MAX_VALUE) goto L32;
    L33:
        x0(r0, r1, r2, r9);
        return;
    L32:
        r9 = 0;
        r0 = 0;
        r1 = 0;
        r2 = 0;
        goto L33
    }

    public void e(d r8, androidx.constraintlayout.solver.d r9, HashSet<ConstraintWidget> r10, int r11, boolean r12) {
        if (r12 == true) goto L4;
    L7:
        if (r11 != 0) goto L20;
        HashSet<ConstraintAnchor> r13 = this.f808J.d();
        if (r13 == null) goto L14;
        Iterator<ConstraintAnchor> r14 = r13.iterator();
    L12:
        if (r14.hasNext() == false) goto L14;
        r14.next().d.e(r8, r9, r10, r11, true);
    L14:
        HashSet<ConstraintAnchor> r15 = this.L.d();
        if (r15 == null) goto L40;
        Iterator<ConstraintAnchor> r16 = r15.iterator();
    L18:
        if (r16.hasNext() == false) goto L52;
        r16.next().d.e(r8, r9, r10, r11, true);
        goto L18
    L52:
        return;
    L40:
        return;
    L20:
        HashSet<ConstraintAnchor> r17 = this.K.d();
        if (r17 == null) goto L26;
        Iterator<ConstraintAnchor> r18 = r17.iterator();
    L24:
        if (r18.hasNext() == false) goto L26;
        r18.next().d.e(r8, r9, r10, r11, true);
    L26:
        HashSet<ConstraintAnchor> r19 = this.M.d();
        if (r19 == null) goto L32;
        Iterator<ConstraintAnchor> r110 = r19.iterator();
    L30:
        if (r110.hasNext() == false) goto L32;
        r110.next().d.e(r8, r9, r10, r11, true);
    L32:
        HashSet<ConstraintAnchor> r111 = this.N.d();
        if (r111 == null) goto L51;
        Iterator<ConstraintAnchor> r112 = r111.iterator();
    L36:
        if (r112.hasNext() == false) goto L53;
        r112.next().d.e(r8, r9, r10, r11, true);     // Catch: Throwable -> L41
    L41:
        th = move-exception;
        throw th;
    L53:
        return;
    L51:
        return;
    L4:
        if (r10.contains(this) == true) goto L6;
        return;
    L6:
        i.a(r8, r9, this);
        r10.remove(this);
        g(r9, r8.H1(64));
        goto L7
    }

    public boolean e0() {
        ConstraintAnchor r0 = this.K;
        ConstraintAnchor r1 = r0.f;
        if (r1 != null) goto L5;
    L6:
        ConstraintAnchor r2 = this.M;
        ConstraintAnchor r3 = r2.f;
        if (r3 != null) goto L9;
        return false;
    L9:
        if (r3.f != r2) goto L15;
        return true;
    L15:
        return false;
    L5:
        if (r1.f != r0) goto L6;
        return true;
    }

    boolean f() {
        if ((this instanceof j) == false) goto L5;
    L8:
        return true;
    L5:
        if ((this instanceof f) == true) goto L8;
        return false;
    }

    public boolean f0() {
        return this.G;
    }

    public void g(androidx.constraintlayout.solver.d r54, boolean r55) {
        SolverVariable r13 = r54.q(this.f808J);
        SolverVariable r12 = r54.q(this.L);
        SolverVariable r11 = r54.q(this.K);
        SolverVariable r10 = r54.q(this.M);
        SolverVariable r9 = r54.q(this.N);
        ConstraintWidget r0 = this.V;
        if (r0 == null) goto L15;
        if (r0 != null) goto L6;
    L8:
        boolean r1 = false;
    L9:
        if (r0 != null) goto L11;
    L13:
        boolean r2 = false;
    L14:
        boolean r6 = r2;
        boolean r5 = r1;
    L17:
        if (this.n0 == 8) goto L19;
    L25:
        boolean r3 = this.l;
        if (r3 == false) goto L28;
    L29:
        if (r3 == false) goto L39;
        r54.f(r13, this.a0);
        r54.f(r12, this.a0 + this.W);
        if (r5 == false) goto L39;
        ConstraintWidget r4 = this.V;
        if (r4 == null) goto L39;
        if (this.k == false) goto L37;
        d r7 = (d) r4;
        r7.r1(this.f808J);
        r7.l1(this.L);
        goto L39
    L37:
        r54.h(r54.q(r4.L), r12, 0, 5);
    L39:
        if (this.m == false) goto L51;
        r54.f(r11, this.b0);
        r54.f(r10, this.b0 + this.X);
        if (this.N.m() == false) goto L43;
        r54.f(r9, this.b0 + this.g0);
    L43:
        if (r6 == false) goto L51;
        ConstraintWidget r8 = this.V;
        if (r8 == null) goto L51;
        if (this.k == false) goto L49;
        d r14 = (d) r8;
        r14.r1(this.K);
        r14.q1(this.M);
        goto L51
    L49:
        r54.h(r54.q(r8.M), r10, 0, 5);
    L51:
        if (this.l == true) goto L53;
    L56:
        boolean r15 = androidx.constraintlayout.solver.d.r;
        if (r55 == false) goto L87;
        androidx.constraintlayout.solver.widgets.analyzer.k r16 = this.e;
        if (r16 == null) goto L87;
        m r17 = this.f;
        if (r17 == null) goto L87;
        DependencyNode r18 = r16.h;
        if (r18.j == false) goto L87;
        if (r16.i.j == false) goto L87;
        if (r17.h.j == false) goto L87;
        if (r17.i.j == false) goto L87;
        r54.f(r13, r18.g);
        r54.f(r12, this.e.i.g);
        r54.f(r11, this.f.h.g);
        r54.f(r10, this.f.i.g);
        r54.f(r9, this.f.k.g);
        if (this.V == null) goto L84;
        if (r5 == true) goto L74;
    L78:
        if (r6 == false) goto L84;
        if (this.g[1] == false) goto L84;
        if (e0() == true) goto L84;
        r54.h(r54.q(this.V.M), r10, 0, 8);
        goto L84
    L74:
        if (this.g[0] == false) goto L78;
        if (c0() == true) goto L78;
        r54.h(r54.q(this.V.L), r12, 0, 8);
    L84:
        this.l = false;
        this.m = false;
        return;
    L87:
        if (this.V != null) goto L89;
        boolean r28 = false;
        boolean r29 = false;
    L118:
        int r19 = this.W;
        int r20 = this.h0;
        if (r19 < r20) goto L122;
        r20 = r19;
    L122:
        int r21 = this.X;
        int r22 = this.i0;
        if (r21 < r22) goto L126;
        r22 = r21;
    L126:
        DimensionBehaviour[] r23 = this.U;
        DimensionBehaviour r24 = r23[0];
        DimensionBehaviour r25 = DimensionBehaviour.MATCH_CONSTRAINT;
        int r26 = r20;
        if (r24 == r25) goto L129;
        boolean r27 = true;
    L130:
        DimensionBehaviour r30 = r23[1];
        int r210 = r22;
        SolverVariable r211 = r9;
        if (r30 == r25) goto L133;
        boolean r31 = true;
    L134:
        int r32 = this.Z;
        this.A = r32;
        SolverVariable r212 = r10;
        float r110 = this.Y;
        this.B = r110;
        SolverVariable r213 = r11;
        int r111 = this.p;
        SolverVariable r33 = r12;
        int r112 = this.q;
        if (r110 > 0.0f) goto L137;
    L168:
        r111 = r111;
        r112 = r112;
        int r34 = r26;
        int r35 = r210;
        boolean r113 = false;
    L169:
        int[] r36 = this.r;
        r36[0] = r111;
        r36[1] = r112;
        this.h = r113;
        if (r113 == false) goto L175;
        int r37 = this.A;
        int r38 = -1;
        if (r37 == 0) goto L174;
        if (r37 == (-1)) goto L174;
    L176:
        boolean r214 = false;
    L177:
        if (r113 == false) goto L182;
        int r39 = this.A;
        if (r39 == 1) goto L181;
        if (r39 != r38) goto L182;
    L181:
        boolean r310 = true;
    L183:
        DimensionBehaviour r40 = this.U[0];
        DimensionBehaviour r114 = DimensionBehaviour.WRAP_CONTENT;
        if (r40 == r114) goto L186;
    L188:
        boolean r41 = false;
    L189:
        if (r41 == false) goto L191;
        int r215 = 0;
    L192:
        boolean r311 = !this.Q.o();
        boolean[] r42 = this.T;
        boolean r312 = r42[0];
        boolean r313 = r42[1];
        if (this.n != 2) goto L195;
    L228:
        SolverVariable r43 = r13;
    L229:
        if (r55 == false) goto L247;
        ConstraintWidget r115 = this;
        m r44 = r115.f;
        if (r44 == null) goto L246;
        DependencyNode r45 = r44.h;
        if (r45.j == false) goto L246;
        if (r44.i.j == false) goto L246;
        r54 = r54;
        r213 = r213;
        r54.f(r213, r45.g);
        r212 = r212;
        r54.f(r212, r115.f.i.g);
        r211 = r211;
        r54.f(r211, r115.f.k.g);
        ConstraintWidget r46 = r115.V;
        if (r46 == null) goto L244;
        if (r28 == true) goto L244;
        if (r6 == false) goto L244;
        char r116 = 1;
        if (r115.g[1] == false) goto L243;
        int r47 = 8;
        int r117 = 0;
        r54.h(r54.q(r46.M), r212, 0, 8);
    L245:
        boolean r48 = false;
    L250:
        if (r115.o != 2) goto L252;
        boolean r49 = false;
    L253:
        if (r49 == false) goto L293;
        if (r115.m == true) goto L293;
        if (r115.U[r116] == r114) goto L259;
    L261:
        boolean r50 = false;
    L262:
        if (r50 == false) goto L264;
        r35 = 0;
    L264:
        ConstraintWidget r51 = r115.V;
        if (r51 == null) goto L267;
        SolverVariable r52 = r54.q(r51.M);
    L268:
        ConstraintWidget r53 = r115.V;
        if (r53 == null) goto L271;
        SolverVariable r56 = r54.q(r53.K);
    L273:
        if (r115.g0 > 0) goto L277;
        if (r115.n0 == r47) goto L277;
    L286:
        boolean r216 = r311;
    L287:
        boolean r57 = r115.g[r116];
        DimensionBehaviour[] r58 = r115.U;
        DimensionBehaviour r59 = r58[r116];
        ConstraintAnchor r60 = r115.K;
        ConstraintAnchor r61 = r115.M;
        int r62 = r115.b0;
        int r63 = r115.i0;
        int r118 = r115.C[r116];
        float r119 = r115.k0;
        if (r58[0] != r25) goto L290;
        boolean r120 = true;
    L291:
        i(r54, false, r6, r5, r57, r56, r52, r59, r50, r60, r61, r62, r35, r63, r118, r119, r310, r120, r28, r29, r313, r112, r111, r115.v, r115.w, r115.x, r216);
        goto L293
    L290:
        r120 = false;
    L277:
        if (r115.N.f == null) goto L283;
        r54.e(r211, r213, q(), r47);
        r54.e(r211, r54.q(r115.N.f), r117, r47);
        if (r6 == 0) goto L281;
        r54.h(r52, r54.q(r115.M), r117, 5);
    L281:
        r216 = false;
        goto L287
    L283:
        if (r115.n0 != r47) goto L285;
        r54.e(r211, r213, r117, r47);
        goto L286
    L285:
        r54.e(r211, r213, q(), r47);
        goto L286
    L271:
        r56 = null;
        goto L273
    L267:
        r52 = null;
        goto L268
    L259:
        if ((r115 instanceof d) == false) goto L261;
        r50 = true;
    L293:
        if (r113 == false) goto L299;
        int r64 = 8;
        ConstraintWidget r65 = this;
        int r66 = r65.A;
        float r67 = r65.B;
        if (r66 != 1) goto L297;
        SolverVariable r68 = r212;
        SolverVariable r69 = r213;
        SolverVariable r70 = r33;
        SolverVariable r71 = r43;
    L298:
        r54.k(r68, r69, r70, r71, r67, r64);
    L301:
        if (r65.Q.o() == false) goto L303;
        r54.b(r65, r65.Q.j().h(), (float) Math.toRadians(r65.D + 90.0f), r65.Q.f());
    L303:
        r65.l = false;
        r65.m = false;
        return;
    L297:
        r64 = 8;
        r68 = r33;
        r69 = r43;
        r70 = r212;
        r71 = r213;
        goto L298
    L299:
        r65 = this;
        goto L301
    L252:
        r49 = r48;
        goto L253
    L243:
        r47 = 8;
        r117 = 0;
    L244:
        r47 = 8;
        r117 = 0;
        r116 = 1;
    L246:
        r47 = 8;
        r117 = 0;
        r116 = 1;
    L248:
        r48 = true;
        goto L250
    L247:
        r47 = 8;
        r117 = 0;
        r116 = 1;
        r115 = this;
        goto L248
    L195:
        if (this.l == true) goto L228;
        if (r55 == false) goto L215;
        androidx.constraintlayout.solver.widgets.analyzer.k r72 = this.e;
        if (r72 == null) goto L215;
        DependencyNode r73 = r72.h;
        if (r73.j == false) goto L215;
        if (r72.i.j == false) goto L215;
        if (r55 == false) goto L228;
        r54.f(r13, r73.g);
        r54.f(r33, this.e.i.g);
        if (this.V == null) goto L213;
        if (r5 == false) goto L213;
        if (this.g[0] == false) goto L213;
        if (c0() == true) goto L213;
        r54.h(r54.q(this.V.L), r33, 0, 8);
    L213:
        r33 = r33;
        r43 = r13;
    L215:
        ConstraintWidget r74 = this.V;
        if (r74 == null) goto L218;
        SolverVariable r121 = r54.q(r74.L);
    L219:
        ConstraintWidget r75 = this.V;
        if (r75 == null) goto L222;
        SolverVariable r314 = r54.q(r75.f808J);
    L223:
        boolean r315 = this.g[0];
        DimensionBehaviour[] r76 = this.U;
        DimensionBehaviour r410 = r76[0];
        ConstraintAnchor r77 = this.f808J;
        ConstraintAnchor r78 = this.L;
        int r122 = this.a0;
        int r79 = this.h0;
        int r411 = this.C[0];
        float r80 = this.j0;
        if (r76[1] != r25) goto L226;
        boolean r412 = true;
    L227:
        r33 = r33;
        r43 = r13;
        i(r54, true, r5, r6, r315, r314, r121, r410, r41, r77, r78, r122, r215, r79, r411, r80, r214, r412, r29, r28, r312, r111, r112, this.s, this.t, this.u, r311);
        goto L229
    L226:
        r412 = false;
        goto L227
    L222:
        r314 = null;
        goto L223
    L218:
        r121 = null;
        goto L219
    L191:
        r215 = r34;
        goto L192
    L186:
        if ((this instanceof d) == false) goto L188;
        r41 = true;
    L182:
        r310 = false;
    L174:
        r214 = true;
        goto L177
    L175:
        r38 = -1;
        goto L176
    L137:
        if (this.n0 == 8) goto L168;
        if (r24 != r25) goto L142;
        if (r111 != 0) goto L142;
        r111 = 3;
    L142:
        if (r30 != r25) goto L145;
        if (r112 != 0) goto L145;
        r112 = 3;
    L145:
        if (r24 != r25) goto L150;
        if (r30 != r25) goto L150;
        if (r111 != 3) goto L150;
        if (r112 != 3) goto L150;
        b1(r5, r6, r27, r31);
    L165:
        r34 = r26;
    L166:
        r35 = r210;
    L167:
        r113 = true;
    L150:
        if (r24 != r25) goto L156;
        if (r111 != 3) goto L156;
        this.A = 0;
        r34 = (int) (r110 * r21);
        if (r30 == r25) goto L166;
        r112 = r112;
        r35 = r210;
        r113 = false;
        r111 = 4;
    L156:
        if (r30 != r25) goto L165;
        if (r112 != 3) goto L165;
        this.A = 1;
        if (r32 != (-1)) goto L161;
        this.B = 1.0f / r110;
    L161:
        r35 = (int) (this.B * r19);
        r111 = r111;
        if (r24 == r25) goto L164;
        r34 = r26;
        r113 = false;
        r112 = 4;
        goto L169
    L164:
        r112 = r112;
        r34 = r26;
        goto L167
    L133:
        r31 = false;
        goto L134
    L129:
        r27 = false;
        goto L130
    L89:
        if (b0(0) == false) goto L91;
        ((d) this.V).i1(this, 0);
        boolean r81 = true;
    L93:
        if (b0(1) == false) goto L95;
        ((d) this.V).i1(this, 1);
        boolean r82 = true;
    L96:
        if (r81 == true) goto L105;
        if (r5 == false) goto L105;
        if (this.n0 == 8) goto L105;
        if (this.f808J.f != null) goto L105;
        if (this.L.f != null) goto L105;
        r54.h(r54.q(this.V.L), r12, 0, 1);
    L105:
        if (r82 == true) goto L116;
        if (r6 == false) goto L116;
        if (this.n0 == 8) goto L116;
        if (this.K.f != null) goto L116;
        if (this.M.f != null) goto L116;
        if (this.N != null) goto L116;
        r54.h(r54.q(this.V.M), r10, 0, 1);
    L116:
        r29 = r81;
        r28 = r82;
        goto L118
    L95:
        r82 = e0();
        goto L96
    L91:
        r81 = c0();
        goto L93
    L53:
        if (this.m == false) goto L56;
        this.l = false;
        this.m = false;
        return;
    L28:
        if (this.m == false) goto L56;
    L19:
        if (Z() == true) goto L25;
        boolean[] r83 = this.T;
        if (r83[0] == true) goto L25;
        if (r83[1] == true) goto L25;
        return;
    L11:
        if (r0.U[1] != DimensionBehaviour.WRAP_CONTENT) goto L13;
        r2 = true;
        goto L14
    L6:
        if (r0.U[0] != DimensionBehaviour.WRAP_CONTENT) goto L8;
        r1 = true;
        goto L9
    L15:
        r5 = false;
        r6 = false;
        goto L17
    }

    public boolean g0() {
        if (this.i == true) goto L5;
    L7:
        return false;
    L5:
        if (this.n0 == 8) goto L7;
        return true;
    }

    public boolean h() {
        if (this.n0 == 8) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean h0() {
        if (this.l == false) goto L5;
    L10:
        return true;
    L5:
        if (this.f808J.n() == true) goto L7;
    L9:
        return false;
    L7:
        if (this.L.n() == false) goto L9;
        goto L9
    }

    public boolean i0() {
        if (this.m == false) goto L5;
    L10:
        return true;
    L5:
        if (this.K.n() == true) goto L7;
    L9:
        return false;
    L7:
        if (this.M.n() == false) goto L9;
        goto L9
    }

    public void j(ConstraintAnchor.Type r9, ConstraintWidget r10, ConstraintAnchor.Type r11, int r12) {
        ConstraintAnchor.Type r0 = ConstraintAnchor.Type.CENTER;
        if (r9 != r0) goto L44;
        ConstraintAnchor.Type r13 = ConstraintAnchor.Type.LEFT;
        if (r11 != r0) goto L31;
        ConstraintAnchor r14 = p(r13);
        ConstraintAnchor.Type r15 = ConstraintAnchor.Type.RIGHT;
        ConstraintAnchor r2 = p(r15);
        ConstraintAnchor.Type r3 = ConstraintAnchor.Type.TOP;
        ConstraintAnchor r4 = p(r3);
        ConstraintAnchor.Type r5 = ConstraintAnchor.Type.BOTTOM;
        ConstraintAnchor r6 = p(r5);
        boolean r7 = true;
        if (r14 != null) goto L9;
    L10:
        if (r2 != null) goto L12;
    L14:
        j(r13, r10, r13, 0);
        j(r15, r10, r15, 0);
        boolean r16 = true;
    L15:
        if (r4 != null) goto L17;
    L18:
        if (r6 != null) goto L20;
    L22:
        j(r3, r10, r3, 0);
        j(r5, r10, r5, 0);
    L23:
        if (r16 == false) goto L26;
        if (r7 == false) goto L26;
        ConstraintAnchor r17 = p(r0);
        ConstraintAnchor r18 = r10.p(r0);
    L51:
        r17.a(r18, 0);
        return;
    L26:
        if (r16 == false) goto L29;
        ConstraintAnchor.Type r19 = ConstraintAnchor.Type.CENTER_X;
    L28:
        p(r19).a(r10.p(r19), 0);
        return;
    L29:
        if (r7 == false) goto L106;
        r19 = ConstraintAnchor.Type.CENTER_Y;
        goto L28
    L106:
        return;
    L20:
        if (r6.o() == false) goto L22;
    L21:
        r7 = false;
        goto L23
    L17:
        if (r4.o() == true) goto L21;
    L12:
        if (r2.o() == false) goto L14;
    L13:
        r16 = false;
        goto L15
    L9:
        if (r14.o() == true) goto L13;
    L31:
        if (r11 != r13) goto L33;
    L40:
        j(r13, r10, r11, 0);
        j(ConstraintAnchor.Type.RIGHT, r10, r11, 0);     // Catch: Throwable -> L101
    L42:
        r17 = p(r0);
    L43:
        r18 = r10.p(r11);
    L101:
        th = move-exception;
        throw th;
    L33:
        if (r11 == ConstraintAnchor.Type.RIGHT) goto L40;
        ConstraintAnchor.Type r20 = ConstraintAnchor.Type.TOP;
        if (r11 != r20) goto L38;
    L39:
        j(r20, r10, r11, 0);
        j(ConstraintAnchor.Type.BOTTOM, r10, r11, 0);
        goto L42
    L38:
        if (r11 == ConstraintAnchor.Type.BOTTOM) goto L39;
        return;
    L44:
        ConstraintAnchor.Type r8 = ConstraintAnchor.Type.CENTER_X;
        if (r9 != r8) goto L52;
        ConstraintAnchor.Type r21 = ConstraintAnchor.Type.LEFT;
        if (r11 != r21) goto L49;
    L50:
        ConstraintAnchor r22 = p(r21);
        r18 = r10.p(r11);
        ConstraintAnchor r110 = p(ConstraintAnchor.Type.RIGHT);
        r22.a(r18, 0);
        r110.a(r18, 0);
        r17 = p(r8);
        goto L51
    L49:
        if (r11 == ConstraintAnchor.Type.RIGHT) goto L50;
    L52:
        ConstraintAnchor.Type r23 = ConstraintAnchor.Type.CENTER_Y;
        if (r9 != r23) goto L59;
        ConstraintAnchor.Type r24 = ConstraintAnchor.Type.TOP;
        if (r11 != r24) goto L57;
    L58:
        ConstraintAnchor r25 = r10.p(r11);
        p(r24).a(r25, 0);
        p(ConstraintAnchor.Type.BOTTOM).a(r25, 0);
        p(r23).a(r25, 0);
        return;
    L57:
        if (r11 == ConstraintAnchor.Type.BOTTOM) goto L58;
    L59:
        if (r9 != r8) goto L62;
        if (r11 != r8) goto L62;
        ConstraintAnchor.Type r26 = ConstraintAnchor.Type.LEFT;
        p(r26).a(r10.p(r26), 0);
        ConstraintAnchor.Type r27 = ConstraintAnchor.Type.RIGHT;
        p(r27).a(r10.p(r27), 0);
        r17 = p(r8);
    L62:
        if (r9 != r23) goto L65;
        if (r11 != r23) goto L65;
        ConstraintAnchor.Type r28 = ConstraintAnchor.Type.TOP;
        p(r28).a(r10.p(r28), 0);
        ConstraintAnchor.Type r29 = ConstraintAnchor.Type.BOTTOM;
        p(r29).a(r10.p(r29), 0);
        r17 = p(r23);
    L65:
        ConstraintAnchor r30 = p(r9);
        ConstraintAnchor r111 = r10.p(r11);
        if (r30.p(r111) == false) goto L110;
        ConstraintAnchor.Type r112 = ConstraintAnchor.Type.BASELINE;
        if (r9 != r112) goto L76;
        ConstraintAnchor r31 = p(ConstraintAnchor.Type.TOP);
        ConstraintAnchor r113 = p(ConstraintAnchor.Type.BOTTOM);
        if (r31 == null) goto L72;
        r31.q();
    L72:
        if (r113 == null) goto L74;
        r113.q();
    L74:
        r12 = 0;
    L99:
        r30.a(r111, r12);
        return;
    L76:
        if (r9 != ConstraintAnchor.Type.TOP) goto L78;
    L90:
        ConstraintAnchor r114 = p(r112);
        if (r114 == null) goto L93;
        r114.q();
    L93:
        ConstraintAnchor r115 = p(r0);
        if (r115.j() == r111) goto L96;
        r115.q();
    L96:
        ConstraintAnchor r32 = p(r9).g();
        ConstraintAnchor r116 = p(r23);
        if (r116.o() == false) goto L99;
    L98:
        r32.q();
        r116.q();
        goto L99
    L78:
        if (r9 == ConstraintAnchor.Type.BOTTOM) goto L90;
        if (r9 != ConstraintAnchor.Type.LEFT) goto L83;
    L84:
        ConstraintAnchor r117 = p(r0);
        if (r117.j() == r111) goto L87;
        r117.q();
    L87:
        r32 = p(r9).g();
        r116 = p(r8);
        if (r116.o() == false) goto L99;
    L83:
        if (r9 != ConstraintAnchor.Type.RIGHT) goto L99;
    }

    public boolean j0() {
        DimensionBehaviour[] r0 = this.U;
        DimensionBehaviour r2 = r0[0];
        DimensionBehaviour r3 = DimensionBehaviour.MATCH_CONSTRAINT;
        if (r2 == r3) goto L5;
        return false;
    L5:
        if (r0[1] != r3) goto L9;
        return true;
    L9:
        return false;
    }

    public void k(ConstraintAnchor r2, ConstraintAnchor r3, int r4) {
        if (r2.h() != this) goto L6;
        j(r2.k(), r3.h(), r3.k(), r4);
        return;
    }

    public void k0() {
        this.f808J.q();
        this.K.q();
        this.L.q();
        this.M.q();
        this.N.q();
        this.O.q();
        this.P.q();
        this.Q.q();
        this.V = null;
        this.D = 0.0f;
        this.W = 0;
        this.X = 0;
        this.Y = 0.0f;
        this.Z = -1;
        this.a0 = 0;
        this.b0 = 0;
        this.e0 = 0;
        this.f0 = 0;
        this.g0 = 0;
        this.h0 = 0;
        this.i0 = 0;
        float r3 = M0;
        this.j0 = r3;
        this.k0 = r3;
        DimensionBehaviour[] r4 = this.U;
        DimensionBehaviour r5 = DimensionBehaviour.FIXED;
        r4[0] = r5;
        r4[1] = r5;
        this.l0 = null;
        this.m0 = 0;
        this.n0 = 0;
        this.p0 = null;
        this.y0 = false;
        this.z0 = false;
        this.B0 = 0;
        this.C0 = 0;
        this.D0 = false;
        this.E0 = false;
        float[] r0 = this.F0;
        r0[0] = -1.0f;
        r0[1] = -1.0f;
        this.n = -1;
        this.o = -1;
        int[] r1 = this.C;
        r1[0] = Integer.MAX_VALUE;
        r1[1] = Integer.MAX_VALUE;
        this.p = 0;
        this.q = 0;
        this.u = 1.0f;
        this.x = 1.0f;
        this.t = Integer.MAX_VALUE;
        this.w = Integer.MAX_VALUE;
        this.s = 0;
        this.v = 0;
        this.h = false;
        this.A = -1;
        this.B = 1.0f;
        this.A0 = false;
        boolean[] r2 = this.g;
        r2[0] = true;
        r2[1] = true;
        this.G = false;
        boolean[] r6 = this.T;
        r6[0] = false;
        r6[1] = false;
        this.i = true;
    }

    public void l(ConstraintWidget r7, float r8, int r9) {
        ConstraintAnchor.Type r3 = ConstraintAnchor.Type.CENTER;
        a0(r3, r7, r3, r9, 0);
        this.D = r8;
    }

    public void l0() {
        ConstraintWidget r0 = L();
        if (r0 != null) goto L5;
    L9:
        int r1 = 0;
        int r2 = this.S.size();
    L10:
        if (r1 >= r2) goto L12;
        this.S.get(r1).q();
        r1 = r1 + 1;
        goto L10
    L12:
        return;
    L5:
        if ((r0 instanceof d) == false) goto L9;
        if (((d) L()).z1() == false) goto L9;
    }

    public void m(ConstraintWidget r7, HashMap<ConstraintWidget, ConstraintWidget> r8) {
        this.n = r7.n;
        this.o = r7.o;
        this.p = r7.p;
        this.q = r7.q;
        int[] r0 = this.r;
        int[] r1 = r7.r;
        r0[0] = r1[0];
        r0[1] = r1[1];
        this.s = r7.s;
        this.t = r7.t;
        this.v = r7.v;
        this.w = r7.w;
        this.x = r7.x;
        this.y = r7.y;
        this.z = r7.z;
        this.A = r7.A;
        this.B = r7.B;
        int[] r2 = r7.C;
        this.C = Arrays.copyOf(r2, r2.length);
        this.D = r7.D;
        this.E = r7.E;
        this.F = r7.F;
        this.f808J.q();
        this.K.q();
        this.L.q();
        this.M.q();
        this.N.q();
        this.O.q();
        this.P.q();
        this.Q.q();
        this.U = (DimensionBehaviour[]) Arrays.copyOf(this.U, 2);
        ConstraintWidget r3 = null;
        if (this.V != null) goto L5;
        ConstraintWidget r4 = null;
    L6:
        this.V = r4;
        this.W = r7.W;
        this.X = r7.X;
        this.Y = r7.Y;
        this.Z = r7.Z;
        this.a0 = r7.a0;
        this.b0 = r7.b0;
        this.c0 = r7.c0;
        this.d0 = r7.d0;
        this.e0 = r7.e0;
        this.f0 = r7.f0;
        this.g0 = r7.g0;
        this.h0 = r7.h0;
        this.i0 = r7.i0;
        this.j0 = r7.j0;
        this.k0 = r7.k0;
        this.l0 = r7.l0;
        this.m0 = r7.m0;
        this.n0 = r7.n0;
        this.o0 = r7.o0;
        this.p0 = r7.p0;
        this.q0 = r7.q0;
        this.r0 = r7.r0;
        this.s0 = r7.s0;
        this.t0 = r7.t0;
        this.u0 = r7.u0;
        this.v0 = r7.v0;
        this.w0 = r7.w0;
        this.x0 = r7.x0;
        this.y0 = r7.y0;
        this.z0 = r7.z0;
        this.B0 = r7.B0;
        this.C0 = r7.C0;
        this.D0 = r7.D0;
        this.E0 = r7.E0;
        float[] r5 = this.F0;
        float[] r6 = r7.F0;
        r5[0] = r6[0];
        r5[1] = r6[1];
        ConstraintWidget[] r9 = this.G0;
        ConstraintWidget[] r10 = r7.G0;
        r9[0] = r10[0];
        r9[1] = r10[1];
        ConstraintWidget[] r11 = this.H0;
        ConstraintWidget[] r12 = r7.H0;
        r11[0] = r12[0];
        r11[1] = r12[1];
        ConstraintWidget r13 = r7.I0;
        if (r13 != null) goto L9;
        ConstraintWidget r14 = null;
    L10:
        this.I0 = r14;
        ConstraintWidget r15 = r7.J0;
        if (r15 == null) goto L14;
        r3 = r8.get(r15);
    L14:
        this.J0 = r3;
        return;
    L9:
        r14 = r8.get(r13);
        goto L10
    L5:
        r4 = r8.get(r7.V);
        goto L6
    }

    public void m0() {
        int r0 = 0;
        this.l = false;
        this.m = false;
        int r1 = this.S.size();
    L3:
        if (r0 >= r1) goto L5;
        this.S.get(r0).r();
        r0 = r0 + 1;
        goto L3
    }

    public void n(androidx.constraintlayout.solver.d r2) {
        r2.q(this.f808J);
        r2.q(this.K);
        r2.q(this.L);
        r2.q(this.M);
        if (this.g0 <= 0) goto L6;
        r2.q(this.N);
        return;
    }

    public void n0(androidx.constraintlayout.solver.c r2) {
        this.f808J.s(r2);
        this.K.s(r2);
        this.L.s(r2);
        this.M.s(r2);
        this.N.s(r2);
        this.Q.s(r2);
        this.O.s(r2);
        this.P.s(r2);
    }

    public void o() {
        if (this.e != null) goto L6;
        this.e = new androidx.constraintlayout.solver.widgets.analyzer.k(this);
    L6:
        if (this.f != null) goto L9;
        this.f = new m(this);
        return;
    }

    public void o0(int r1) {
        this.g0 = r1;
        if (r1 <= 0) goto L5;
        boolean r2 = true;
    L6:
        this.E = r2;
        return;
    L5:
        r2 = false;
        goto L6
    }

    public ConstraintAnchor p(ConstraintAnchor.Type r3) {
        switch(a.a[r3.ordinal()]) {
            case 1: goto L23;
            case 2: goto L21;
            case 3: goto L19;
            case 4: goto L17;
            case 5: goto L15;
            case 6: goto L13;
            case 7: goto L11;
            case 8: goto L9;
            case 9: goto L6;
            default: goto L5;
        };
    L6:
        return null;
    L5:
        throw new AssertionError(r3.name());
    L9:
        return this.P;
    L11:
        return this.O;
    L13:
        return this.Q;
    L15:
        return this.N;
    L17:
        return this.M;
    L19:
        return this.L;
    L21:
        return this.K;
    L23:
        return this.f808J;
    }

    public void p0(Object r1) {
        this.l0 = r1;
    }

    public int q() {
        return this.g0;
    }

    public void q0(String r1) {
        this.o0 = r1;
    }

    public float r(int r2) {
        if (r2 != 0) goto L6;
        return this.j0;
    L6:
        if (r2 == 1) goto L8;
        return -1.0f;
    L8:
        return this.k0;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0085 -> B:40:0x0086). Please report as a decompilation issue!!! */
    public void r0(String r9) {
        int r0 = 0;
        if (r9 != null) goto L5;
    L44:
        this.Y = 0.0f;
        return;
    L5:
        if (r9.length() == 0) goto L44;
        int r1 = -1;
        int r2 = r9.length();
        int r3 = r9.indexOf(44);
        int r4 = 0;
        if (r3 > 0) goto L10;
    L18:
        int r5 = r9.indexOf(58);
        if (r5 >= 0) goto L21;
    L34:
        String r10 = r9.substring(r4);
        if (r10.length() <= 0) goto L39;
        float r11 = Float.parseFloat(r10);     // Catch: NumberFormatException -> L38
    L40:
        r0 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1));
        if (r0 <= 0) goto L48;
        this.Y = r11;
        this.Z = r1;
        return;
    L48:
        return;
    L21:
        if (r5 >= (r2 - 1)) goto L34;
        String r6 = r9.substring(r4, r5);
        String r12 = r9.substring(r5 + 1);
        if (r6.length() <= 0) goto L39;
        if (r12.length() <= 0) goto L39;
        float r7 = Float.parseFloat(r6);     // Catch: NumberFormatException -> L38
        float r13 = Float.parseFloat(r12);     // Catch: NumberFormatException -> L38
        if (r7 <= 0.0f) goto L39;
        if (r13 <= 0.0f) goto L39;
        if (r1 != 1) goto L32;
        r11 = Math.abs(r13 / r7);     // Catch: NumberFormatException -> L38
        goto L40
    L32:
        r11 = Math.abs(r7 / r13);     // Catch: NumberFormatException -> L38
    L39:
        r11 = 0.0f;
        goto L40
    L10:
        if (r3 >= (r2 - 1)) goto L18;
        String r8 = r9.substring(0, r3);
        if (r8.equalsIgnoreCase("W") == false) goto L15;
        r1 = 0;
    L17:
        r4 = r3 + 1;
        goto L18
    L15:
        if (r8.equalsIgnoreCase("H") == false) goto L17;
        r1 = 1;
        goto L17
    }

    public int s() {
        return W() + this.X;
    }

    public void s0(int r4) {
        if (this.E == true) goto L5;
        return;
    L5:
        int r0 = r4 - this.g0;
        int r1 = this.X + r0;
        this.b0 = r0;
        this.K.t(r0);
        this.M.t(r1);
        this.N.t(r4);
        this.m = true;
    }

    public Object t() {
        return this.l0;
    }

    public void t0(int r2, int r3) {
        this.f808J.t(r2);
        this.L.t(r3);
        this.a0 = r2;
        this.W = r3 - r2;
        this.l = true;
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        String r3 = "";
        if (this.p0 == null) goto L5;
        String r1 = "type: " + this.p0 + " ";
    L6:
        r0.append(r1);
        if (this.o0 == null) goto L9;
        r3 = "id: " + this.o0 + " ";
    L9:
        r0.append(r3);
        r0.append("(");
        r0.append(this.a0);
        r0.append(", ");
        r0.append(this.b0);
        r0.append(") - (");
        r0.append(this.W);
        r0.append(" x ");
        r0.append(this.X);
        r0.append(")");
        return r0.toString();
    L5:
        r1 = "";
        goto L6
    }

    public String u() {
        return this.o0;
    }

    public void u0(int r2) {
        this.f808J.t(r2);
        this.a0 = r2;
    }

    public DimensionBehaviour v(int r2) {
        if (r2 != 0) goto L6;
        return B();
    L6:
        if (r2 == 1) goto L8;
        return null;
    L8:
        return R();
    }

    public void v0(int r2) {
        this.K.t(r2);
        this.b0 = r2;
    }

    public float w() {
        return this.Y;
    }

    public void w0(int r2, int r3) {
        this.K.t(r2);
        this.M.t(r3);
        this.b0 = r2;
        this.X = r3 - r2;
        if (this.E == false) goto L5;
        this.N.t(r2 + this.g0);
    L5:
        this.m = true;
    }

    public int x() {
        return this.Z;
    }

    public void x0(int r2, int r3, int r4, int r5) {
        int r6 = r4 - r2;
        int r7 = r5 - r3;
        this.a0 = r2;
        this.b0 = r3;
        if (this.n0 != 8) goto L6;
        this.W = 0;
        this.X = 0;
        return;
    L6:
        DimensionBehaviour[] r8 = this.U;
        DimensionBehaviour r9 = r8[0];
        DimensionBehaviour r0 = DimensionBehaviour.FIXED;
        if (r9 != r0) goto L12;
        int r10 = this.W;
        if (r6 >= r10) goto L12;
        r6 = r10;
    L12:
        if (r8[1] != r0) goto L16;
        int r11 = this.X;
        if (r7 >= r11) goto L16;
        r7 = r11;
    L16:
        this.W = r6;
        this.X = r7;
        int r12 = this.i0;
        if (r7 >= r12) goto L19;
        this.X = r12;
    L19:
        int r13 = this.h0;
        if (r6 >= r13) goto L23;
        this.W = r13;
        return;
    }

    public int y() {
        if (this.n0 != 8) goto L7;
        return 0;
    L7:
        return this.X;
    }

    public void y0(boolean r1) {
        this.E = r1;
    }

    public float z() {
        return this.j0;
    }

    public void z0(int r2) {
        this.X = r2;
        int r0 = this.i0;
        if (r2 >= r0) goto L6;
        this.X = r0;
        return;
    }
}
