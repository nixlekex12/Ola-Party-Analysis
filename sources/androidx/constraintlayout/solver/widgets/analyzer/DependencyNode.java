package androidx.constraintlayout.solver.widgets.analyzer;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DependencyNode implements d {
    public d a;
    public boolean b;
    public boolean c;
    WidgetRun d;
    Type e;
    int f;
    public int g;
    int h;
    f i;
    public boolean j;
    List<d> k;
    List<DependencyNode> l;

    static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type BASELINE = null;
        public static final Type BOTTOM = null;
        public static final Type HORIZONTAL_DIMENSION = null;
        public static final Type LEFT = null;
        public static final Type RIGHT = null;
        public static final Type TOP = null;
        public static final Type UNKNOWN = null;
        public static final Type VERTICAL_DIMENSION = null;

        static {
            Type r0 = new Type(GrsBaseInfo.CountryCodeSource.UNKNOWN, 0);
            UNKNOWN = r0;
            Type r1 = new Type("HORIZONTAL_DIMENSION", 1);
            HORIZONTAL_DIMENSION = r1;
            Type r3 = new Type("VERTICAL_DIMENSION", 2);
            VERTICAL_DIMENSION = r3;
            Type r5 = new Type("LEFT", 3);
            LEFT = r5;
            Type r7 = new Type("RIGHT", 4);
            RIGHT = r7;
            Type r9 = new Type("TOP", 5);
            TOP = r9;
            Type r11 = new Type("BOTTOM", 6);
            BOTTOM = r11;
            Type r13 = new Type("BASELINE", 7);
            BASELINE = r13;
            $VALUES = new Type[]{r0, r1, r3, r5, r7, r9, r11, r13};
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

    public DependencyNode(WidgetRun r2) {
        this.e = Type.UNKNOWN;
        this.h = 1;
        this.k = new ArrayList();
        this.l = new ArrayList();
        this.d = r2;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.d
    public void a(d r6) {
        Iterator<DependencyNode> r7 = this.l.iterator();
    L4:
        if (r7.hasNext() == false) goto L8;
        if (r7.next().j == true) goto L4;
        return;
    L8:
        this.c = true;
        d r0 = this.a;
        if (r0 == null) goto L12;
        r0.a(this);
    L12:
        if (this.b == false) goto L15;
        this.d.a(this);
        return;
    L15:
        DependencyNode r1 = null;
        int r2 = 0;
        Iterator<DependencyNode> r3 = this.l.iterator();
    L17:
        if (r3.hasNext() == false) goto L22;
        DependencyNode r4 = r3.next();
        if ((r4 instanceof f) == true) goto L17;
        r2 = r2 + 1;
        r1 = r4;
        goto L17
    L22:
        if (r1 == null) goto L33;
        if (r2 != 1) goto L33;
        if (r1.j == false) goto L33;
        f r8 = this.i;
        if (r8 != null) goto L29;
    L32:
        d(r1.g + this.f);
        goto L33
    L29:
        if (r8.j == false) goto L31;
        this.f = this.h * r8.g;
        goto L32
    L31:
        return;
    L33:
        d r9 = this.a;
        if (r9 == null) goto L45;
        r9.a(this);
        return;
    }

    public void b(d r2) {
        this.k.add(r2);
        if (this.j == false) goto L6;
        r2.a(r2);
        return;
    }

    public void c() {
        this.l.clear();
        this.k.clear();
        this.j = false;
        this.g = 0;
        this.c = false;
        this.b = false;
    }

    public void d(int r2) {
        if (this.j == false) goto L5;
        return;
    L5:
        this.j = true;
        this.g = r2;
        Iterator<d> r3 = this.k.iterator();
    L7:
        if (r3.hasNext() == false) goto L9;
        d r0 = r3.next();
        r0.a(r0);
        goto L7
    }

    public String toString() {
        StringBuilder r0 = new StringBuilder();
        r0.append(this.d.b.u());
        r0.append(":");
        r0.append(this.e);
        r0.append("(");
        if (this.j == false) goto L5;
        Object r1 = Integer.valueOf(this.g);
    L6:
        r0.append(r1);
        r0.append(") <t=");
        r0.append(this.l.size());
        r0.append(":d=");
        r0.append(this.k.size());
        r0.append(">");
        return r0.toString();
    L5:
        r1 = "unresolved";
        goto L6
    }
}
