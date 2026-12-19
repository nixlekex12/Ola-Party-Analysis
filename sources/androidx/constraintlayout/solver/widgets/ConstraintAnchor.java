package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.n;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintAnchor {
    private HashSet<ConstraintAnchor> a;
    private int b;
    private boolean c;
    public final ConstraintWidget d;
    public final Type e;
    public ConstraintAnchor f;
    public int g;
    int h;
    SolverVariable i;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type BASELINE = null;
        public static final Type BOTTOM = null;
        public static final Type CENTER = null;
        public static final Type CENTER_X = null;
        public static final Type CENTER_Y = null;
        public static final Type LEFT = null;
        public static final Type NONE = null;
        public static final Type RIGHT = null;
        public static final Type TOP = null;

        static {
            Type r0 = new Type("NONE", 0);
            NONE = r0;
            Type r1 = new Type("LEFT", 1);
            LEFT = r1;
            Type r3 = new Type("TOP", 2);
            TOP = r3;
            Type r5 = new Type("RIGHT", 3);
            RIGHT = r5;
            Type r7 = new Type("BOTTOM", 4);
            BOTTOM = r7;
            Type r9 = new Type("BASELINE", 5);
            BASELINE = r9;
            Type r11 = new Type("CENTER", 6);
            CENTER = r11;
            Type r13 = new Type("CENTER_X", 7);
            CENTER_X = r13;
            Type r15 = new Type("CENTER_Y", 8);
            CENTER_Y = r15;
            $VALUES = new Type[]{r0, r1, r3, r5, r7, r9, r11, r13, r15};
        }

        private Type(String r1, int r2) {
            super(r1, r2);
        }

        public static Type valueOf(String r1) {
            return (Type) Enum.valueOf(Type.class, r1);
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }
    }

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[Type.values().length];
            a = r0;
            r0[Type.CENTER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L13
        L24:
            a[Type.LEFT.ordinal()] = 2;     // Catch: NoSuchFieldError -> L14
        L28:
            a[Type.RIGHT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L15
        L38:
            a[Type.TOP.ordinal()] = 4;     // Catch: NoSuchFieldError -> L16
        L26:
            a[Type.BOTTOM.ordinal()] = 5;     // Catch: NoSuchFieldError -> L17
        L30:
            a[Type.BASELINE.ordinal()] = 6;     // Catch: NoSuchFieldError -> L18
        L32:
            a[Type.CENTER_X.ordinal()] = 7;     // Catch: NoSuchFieldError -> L19
        L34:
            a[Type.CENTER_Y.ordinal()] = 8;     // Catch: NoSuchFieldError -> L20
        L22:
            a[Type.NONE.ordinal()] = 9;     // Catch: NoSuchFieldError -> L21
            return;
        }
    }

    public ConstraintAnchor(ConstraintWidget r2, Type r3) {
        this.h = -1;
        this.d = r2;
        this.e = r3;
    }

    public boolean a(ConstraintAnchor r3, int r4) {
        return b(r3, r4, -1, false);
    }

    public boolean b(ConstraintAnchor r3, int r4, int r5, boolean r6) {
        if (r3 != null) goto L7;
        q();
        return true;
    L7:
        if (r6 == false) goto L9;
    L11:
        this.f = r3;
        if (r3.a != null) goto L14;
        r3.a = new HashSet();
    L14:
        HashSet<ConstraintAnchor> r7 = this.f.a;
        if (r7 == null) goto L17;
        r7.add(this);
    L17:
        if (r4 <= 0) goto L19;
        this.g = r4;
    L20:
        this.h = r5;
        return true;
    L19:
        this.g = 0;
        goto L20
    L9:
        if (p(r3) == true) goto L11;
        return false;
    }

    public void c(int r3, ArrayList<n> r4, n r5) {
        HashSet<ConstraintAnchor> r0 = this.a;
        if (r0 == null) goto L8;
        Iterator<ConstraintAnchor> r1 = r0.iterator();
    L6:
        if (r1.hasNext() == false) goto L10;
        androidx.constraintlayout.solver.widgets.analyzer.h.a(r1.next().d, r3, r4, r5);
        goto L6
    L10:
        return;
    }

    public HashSet<ConstraintAnchor> d() {
        return this.a;
    }

    public int e() {
        if (this.c == true) goto L7;
        return 0;
    L7:
        return this.b;
    }

    public int f() {
        if (this.d.T() != 8) goto L7;
        return 0;
    L7:
        if (this.h <= (-1)) goto L15;
        ConstraintAnchor r0 = this.f;
        if (r0 == null) goto L15;
        if (r0.d.T() != 8) goto L15;
        return this.h;
    L15:
        return this.g;
    }

    public final ConstraintAnchor g() {
        switch(a.a[this.e.ordinal()]) {
            case 1: goto L14;
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L9;
            case 5: goto L7;
            case 6: goto L14;
            case 7: goto L14;
            case 8: goto L14;
            case 9: goto L14;
            default: goto L5;
        };
    L14:
        return null;
    L5:
        throw new AssertionError(this.e.name());
    L7:
        return this.d.K;
    L9:
        return this.d.M;
    L11:
        return this.d.f808J;
    L13:
        return this.d.L;
    }

    public ConstraintWidget h() {
        return this.d;
    }

    public SolverVariable i() {
        return this.i;
    }

    public ConstraintAnchor j() {
        return this.f;
    }

    public Type k() {
        return this.e;
    }

    public boolean l() {
        HashSet<ConstraintAnchor> r0 = this.a;
        if (r0 != null) goto L5;
        return false;
    L5:
        Iterator<ConstraintAnchor> r1 = r0.iterator();
    L7:
        if (r1.hasNext() == false) goto L12;
        if (r1.next().g().o() == false) goto L7;
        return true;
    L12:
        return false;
    }

    public boolean m() {
        HashSet<ConstraintAnchor> r0 = this.a;
        if (r0 != null) goto L6;
        return false;
    L6:
        if (r0.size() <= 0) goto L9;
        return true;
    L9:
        return false;
    }

    public boolean n() {
        return this.c;
    }

    public boolean o() {
        if (this.f == null) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean p(ConstraintAnchor r6) {
        boolean r0 = false;
        if (r6 != null) goto L5;
        return false;
    L5:
        Type r1 = r6.k();
        Type r2 = this.e;
        if (r1 != r2) goto L16;
        if (r2 == Type.BASELINE) goto L10;
    L14:
        return true;
    L10:
        if (r6.h().X() == true) goto L12;
    L13:
        return false;
    L12:
        if (h().X() == true) goto L14;
    L16:
        switch(a.a[r2.ordinal()]) {
            case 1: goto L51;
            case 2: goto L36;
            case 3: goto L36;
            case 4: goto L21;
            case 5: goto L21;
            case 6: goto L19;
            case 7: goto L19;
            case 8: goto L19;
            case 9: goto L19;
            default: goto L18;
        };
    L19:
        return false;
    L18:
        throw new AssertionError(this.e.name());
    L21:
        if (r1 != Type.TOP) goto L23;
    L26:
        boolean r3 = true;
    L28:
        if ((r6.h() instanceof f) == false) goto L58;
        if (r3 == false) goto L31;
    L32:
        r0 = true;
    L34:
        return r0;
    L31:
        if (r1 != Type.CENTER_Y) goto L34;
    L58:
        return r3;
    L23:
        if (r1 == Type.BOTTOM) goto L26;
        r3 = false;
        goto L28
    L36:
        if (r1 != Type.LEFT) goto L38;
    L41:
        boolean r4 = true;
    L43:
        if ((r6.h() instanceof f) == false) goto L59;
        if (r4 == false) goto L46;
    L47:
        r0 = true;
    L49:
        return r0;
    L46:
        if (r1 != Type.CENTER_X) goto L49;
    L59:
        return r4;
    L38:
        if (r1 == Type.RIGHT) goto L41;
        r4 = false;
        goto L43
    L51:
        if (r1 != Type.BASELINE) goto L53;
        return false;
    L53:
        if (r1 != Type.CENTER_X) goto L55;
        return false;
    L55:
        if (r1 == Type.CENTER_Y) goto L62;
        return true;
    L62:
        return false;
    }

    public void q() {
        ConstraintAnchor r0 = this.f;
        if (r0 == null) goto L9;
        HashSet<ConstraintAnchor> r1 = r0.a;
        if (r1 == null) goto L9;
        r1.remove(this);
        if (this.f.a.size() != 0) goto L9;
        this.f.a = null;
    L9:
        this.a = null;
        this.f = null;
        this.g = 0;
        this.h = -1;
        this.c = false;
        this.b = 0;
    }

    public void r() {
        this.c = false;
        this.b = 0;
    }

    public void s(androidx.constraintlayout.solver.c r3) {
        SolverVariable r4 = this.i;
        if (r4 != null) goto L5;
        this.i = new SolverVariable(SolverVariable.Type.UNRESTRICTED, null);
        return;
    L5:
        r4.d();
    }

    public void t(int r1) {
        this.b = r1;
        this.c = true;
    }

    public String toString() {
        return this.d.u() + ":" + this.e.toString();
    }

    public void u(int r2) {
        if (o() == false) goto L6;
        this.h = r2;
        return;
    }
}
