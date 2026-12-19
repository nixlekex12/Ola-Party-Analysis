package androidx.constraintlayout.solver;

import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class SolverVariable {
    private static int q = 1;
    public boolean a;
    private String b;
    public int c;
    int d;
    public int e;
    public float f;
    public boolean g;
    float[] h;
    float[] i;
    Type j;
    b[] k;
    int l;
    public int m;
    boolean n;
    int o;
    float p;

    public static final enum Type extends Enum<Type> {
        private static final /* synthetic */ Type[] $VALUES = null;
        public static final Type CONSTANT = null;
        public static final Type ERROR = null;
        public static final Type SLACK = null;
        public static final Type UNKNOWN = null;
        public static final Type UNRESTRICTED = null;

        static {
            Type r0 = new Type("UNRESTRICTED", 0);
            UNRESTRICTED = r0;
            Type r1 = new Type("CONSTANT", 1);
            CONSTANT = r1;
            Type r3 = new Type("SLACK", 2);
            SLACK = r3;
            Type r5 = new Type("ERROR", 3);
            ERROR = r5;
            Type r7 = new Type(GrsBaseInfo.CountryCodeSource.UNKNOWN, 4);
            UNKNOWN = r7;
            $VALUES = new Type[]{r0, r1, r3, r5, r7};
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

    static {
    }

    public SolverVariable(Type r3, String r4) {
        this.c = -1;
        this.d = -1;
        this.h = new float[9];
        this.i = new float[9];
        this.k = new b[16];
        this.o = -1;
        this.j = r3;
    }

    static void b() {
        q++;
    }

    public final void a(b r4) {
        int r0 = 0;
    L3:
        int r1 = this.l;
        if (r0 >= r1) goto L9;
        if (this.k[r0] == r4) goto L7;
        r0 = r0 + 1;
        goto L3
    L7:
        return;
    L9:
        b[] r2 = this.k;
        if (r1 < r2.length) goto L12;
        this.k = (b[]) Arrays.copyOf(r2, r2.length * 2);
    L12:
        b[] r3 = this.k;
        int r5 = this.l;
        r3[r5] = r4;
        this.l = r5 + 1;
    }

    public final void c(b r5) {
        int r0 = this.l;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L12;
        if (this.k[r1] == r5) goto L7;
        r1 = r1 + 1;
    L7:
        if (r1 >= (r0 - 1)) goto L9;
        b[] r6 = this.k;
        int r2 = r1 + 1;
        r6[r1] = r6[r2];
        r1 = r2;
        goto L7
    L9:
        this.l--;
        return;
    }

    public void d() {
        this.b = null;
        this.j = Type.UNKNOWN;
        this.e = 0;
        this.c = -1;
        this.d = -1;
        this.f = 0.0f;
        this.g = false;
        this.n = false;
        this.o = -1;
        this.p = 0.0f;
        int r2 = this.l;
        int r4 = 0;
    L3:
        if (r4 >= r2) goto L5;
        this.k[r4] = null;
        r4 = r4 + 1;
        goto L3
    L5:
        this.l = 0;
        this.m = 0;
        this.a = false;
        Arrays.fill(this.i, 0.0f);
    }

    public void e(d r4, float r5) {
        this.f = r5;
        this.g = true;
        this.n = false;
        this.o = -1;
        this.p = 0.0f;
        int r1 = this.l;
        this.d = -1;
        int r0 = 0;
    L3:
        if (r0 >= r1) goto L5;
        this.k[r0].A(r4, this, false);
        r0 = r0 + 1;
        goto L3
    L5:
        this.l = 0;
    }

    public void f(Type r1, String r2) {
        this.j = r1;
    }

    public final void g(d r5, b r6) {
        int r0 = this.l;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L5;
        this.k[r2].B(r5, r6, false);
        r2 = r2 + 1;
        goto L3
    L5:
        this.l = 0;
    }

    public String toString() {
        if (this.b == null) goto L5;
        StringBuilder r0 = new StringBuilder();
        r0.append("");
        r0.append(this.b);
    L7:
        return r0.toString();
    L5:
        r0 = new StringBuilder();
        r0.append("");
        r0.append(this.c);
        goto L7
    }
}
