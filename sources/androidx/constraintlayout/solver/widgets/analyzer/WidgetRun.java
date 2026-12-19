package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;

/* JADX INFO: loaded from: classes.dex */
public abstract class WidgetRun implements d {
    public int a;
    ConstraintWidget b;
    l c;
    protected ConstraintWidget.DimensionBehaviour d;
    f e;
    public int f;
    boolean g;
    public DependencyNode h;
    public DependencyNode i;
    protected RunType j;

    static final enum RunType extends Enum<RunType> {
        private static final /* synthetic */ RunType[] $VALUES = null;
        public static final RunType CENTER = null;
        public static final RunType END = null;
        public static final RunType NONE = null;
        public static final RunType START = null;

        static {
            RunType r0 = new RunType("NONE", 0);
            NONE = r0;
            RunType r1 = new RunType("START", 1);
            START = r1;
            RunType r3 = new RunType("END", 2);
            END = r3;
            RunType r5 = new RunType("CENTER", 3);
            CENTER = r5;
            $VALUES = new RunType[]{r0, r1, r3, r5};
        }

        private RunType(String r1, int r2) {
            super(r1, r2);
        }

        public static RunType valueOf(String r1) {
            return (RunType) Enum.valueOf(RunType.class, r1);
        }

        public static RunType[] values() {
            return (RunType[]) $VALUES.clone();
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[ConstraintAnchor.Type.values().length];
            a = r0;
            r0[ConstraintAnchor.Type.LEFT.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            a[ConstraintAnchor.Type.RIGHT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            a[ConstraintAnchor.Type.TOP.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            a[ConstraintAnchor.Type.BASELINE.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            a[ConstraintAnchor.Type.BOTTOM.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    public WidgetRun(ConstraintWidget r2) {
        this.e = new f(this);
        this.f = 0;
        this.g = false;
        this.h = new DependencyNode(this);
        this.i = new DependencyNode(this);
        this.j = RunType.NONE;
        this.b = r2;
    }

    private void l(int r8, int r9) {
        int r0 = this.a;
        if (r0 != 0) goto L5;
    L42:
        f r1 = this.e;
        int r10 = g(r9, r8);
    L43:
        r1.d(r10);
        return;
    L5:
        if (r0 != 1) goto L7;
        int r11 = g(this.e.m, r8);
        r1 = this.e;
        r10 = Math.min(r11, r9);
        goto L43
    L7:
        if (r0 != 2) goto L9;
        ConstraintWidget r12 = this.b.L();
        if (r12 == null) goto L47;
        if (r8 != 0) goto L33;
        WidgetRun r13 = r12.e;
    L34:
        f r14 = r13.e;
        if (r14.j == false) goto L48;
        ConstraintWidget r2 = this.b;
        if (r8 != 0) goto L39;
        float r3 = r2.u;
    L40:
        r9 = (int) ((r14.g * r3) + 0.5f);
        goto L42
    L39:
        r3 = r2.x;
        goto L40
    L48:
        return;
    L33:
        r13 = r12.f;
        goto L34
    L47:
        return;
    L9:
        if (r0 != 3) goto L49;
        ConstraintWidget r4 = this.b;
        WidgetRun r5 = r4.e;
        ConstraintWidget.DimensionBehaviour r6 = r5.d;
        ConstraintWidget.DimensionBehaviour r7 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (r6 == r7) goto L14;
    L20:
        if (r8 != 0) goto L23;
        r5 = r4.f;
    L23:
        if (r5.e.j == false) goto L45;
        float r15 = r4.w();
        if (r8 != 1) goto L27;
        int r16 = (int) ((r5.e.g / r15) + 0.5f);
    L28:
        this.e.d(r16);
        return;
    L27:
        r16 = (int) ((r15 * r5.e.g) + 0.5f);
        goto L28
    L45:
        return;
    L14:
        if (r5.a != 3) goto L20;
        m r17 = r4.f;
        if (r17.d != r7) goto L20;
        if (r17.a != 3) goto L20;
        return;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.d
    public void a(d r1) {
    }

    protected final void b(DependencyNode r2, DependencyNode r3, int r4) {
        r2.l.add(r3);
        r2.f = r4;
        r3.k.add(r2);
    }

    protected final void c(DependencyNode r3, DependencyNode r4, int r5, f r6) {
        r3.l.add(r4);
        r3.l.add(this.e);
        r3.h = r5;
        r3.i = r6;
        r4.k.add(r3);
        r6.k.add(r3);
    }

    abstract void d();

    abstract void e();

    abstract void f();

    protected final int g(int r2, int r3) {
        if (r3 != 0) goto L8;
        ConstraintWidget r4 = this.b;
        int r0 = r4.t;
        int r5 = Math.max(r4.s, r2);
        if (r0 <= 0) goto L6;
        r5 = Math.min(r0, r2);
    L6:
        if (r5 != r2) goto L13;
        return r2;
    L13:
        return r5;
    L8:
        ConstraintWidget r6 = this.b;
        int r1 = r6.w;
        r5 = Math.max(r6.v, r2);
        if (r1 <= 0) goto L11;
        r5 = Math.min(r1, r2);
    L11:
        if (r5 != r2) goto L13;
        return r2;
    }

    protected final DependencyNode h(ConstraintAnchor r4) {
        ConstraintAnchor r5 = r4.f;
        if (r5 != null) goto L5;
        return null;
    L5:
        ConstraintWidget r1 = r5.d;
        ConstraintAnchor.Type r6 = r5.e;
        int r7 = a.a[r6.ordinal()];
        if (r7 != 1) goto L8;
        WidgetRun r8 = r1.e;
    L23:
        return r8.h;
    L8:
        if (r7 != 2) goto L10;
        WidgetRun r9 = r1.e;
    L25:
        return r9.i;
    L10:
        if (r7 != 3) goto L12;
        r8 = r1.f;
        goto L23
    L12:
        if (r7 == 4) goto L24;
        if (r7 != 5) goto L26;
        r9 = r1.f;
        goto L25
    L26:
        return null;
    L24:
        return r1.f.k;
    }

    protected final DependencyNode i(ConstraintAnchor r3, int r4) {
        ConstraintAnchor r5 = r3.f;
        if (r5 != null) goto L5;
        return null;
    L5:
        ConstraintWidget r1 = r5.d;
        if (r4 != 0) goto L8;
        WidgetRun r6 = r1.e;
    L9:
        ConstraintAnchor.Type r7 = r5.e;
        int r8 = a.a[r7.ordinal()];
        if (r8 == 1) goto L20;
        if (r8 == 2) goto L21;
        if (r8 == 3) goto L20;
        if (r8 == 5) goto L21;
        return null;
    L21:
        return r6.i;
    L20:
        return r6.h;
    L8:
        r6 = r1.f;
        goto L9
    }

    public long j() {
        f r0 = this.e;
        if (r0.j == true) goto L5;
        return 0;
    L5:
        return r0.g;
    }

    public boolean k() {
        return this.g;
    }

    abstract boolean m();

    protected void n(d r5, ConstraintAnchor r6, ConstraintAnchor r7, int r8) {
        DependencyNode r9 = h(r6);
        DependencyNode r0 = h(r7);
        if (r9.j == true) goto L5;
        return;
    L5:
        if (r0.j == false) goto L29;
        int r1 = r9.g + r6.f();
        int r10 = r0.g - r7.f();
        int r11 = r10 - r1;
        if (this.e.j == false) goto L10;
    L12:
        f r2 = this.e;
        if (r2.j == true) goto L16;
        return;
    L16:
        if (r2.g != r11) goto L20;
        this.h.d(r1);
        DependencyNode r12 = this.i;
    L18:
        r12.d(r10);
        return;
    L20:
        ConstraintWidget r13 = this.b;
        if (r8 != 0) goto L23;
        float r14 = r13.z();
    L25:
        if (r9 != r0) goto L27;
        r1 = r9.g;
        r10 = r0.g;
        r14 = 0.5f;
    L27:
        this.h.d((int) ((r1 + 0.5f) + (((r10 - r1) - this.e.g) * r14)));
        r12 = this.i;
        r10 = this.h.g + this.e.g;
        goto L18
    L23:
        r14 = r13.P();
        goto L25
    L10:
        if (this.d != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) goto L12;
        l(r8, r11);
        goto L12
    }

    protected void o(d r1) {
    }

    protected void p(d r1) {
    }
}
