package androidx.constraintlayout.solver;

import java.util.Arrays;
import java.util.Comparator;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes.dex */
public class h extends androidx.constraintlayout.solver.b {
    private int g;
    private SolverVariable[] h;
    private SolverVariable[] i;
    private int j;
    b k;
    c l;

    class a implements Comparator<SolverVariable> {
        final /* synthetic */ h a;

        a(h r1) {
            this.a = r1;
        }

        public int a(SolverVariable r1, SolverVariable r2) {
            return r1.c - r2.c;
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(SolverVariable r1, SolverVariable r2) {
            return a(r1, r2);
        }
    }

    class b implements Comparable {
        SolverVariable a;
        h b;
        final /* synthetic */ h c;

        public b(h r1, h r2) {
            this.c = r1;
            this.b = r2;
        }

        public boolean a(SolverVariable r10, float r11) {
            boolean r4 = true;
            int r5 = 0;
            if (this.a.a == false) goto L14;
            int r0 = 0;
        L5:
            if (r0 >= 9) goto L11;
            float[] r6 = this.a.i;
            float r7 = r6[r0] + (r10.i[r0] * r11);
            r6[r0] = r7;
            if (Math.abs(r7) >= 1.0E-4f) goto L9;
            this.a.i[r0] = 0.0f;
        L10:
            r0 = r0 + 1;
            goto L5
        L9:
            r4 = false;
            goto L10
        L11:
            if (r4 == false) goto L13;
            h.E(this.c, this.a);
        L13:
            return false;
        L14:
            if (r5 >= 9) goto L23;
            float r1 = r10.i[r5];
            if (r1 == 0.0f) goto L21;
            float r2 = r1 * r11;
            if (Math.abs(r2) >= 1.0E-4f) goto L20;
            r2 = 0.0f;
        L20:
            this.a.i[r5] = r2;
        L22:
            r5 = r5 + 1;
            goto L14
        L21:
            this.a.i[r5] = 0.0f;
            goto L22
        L23:
            return true;
        }

        public void b(SolverVariable r1) {
            this.a = r1;
        }

        public final boolean c() {
            int r0 = 8;
        L4:
            if (r0 < 0) goto L13;
            float r2 = this.a.i[r0];
            if (r2 > 0.0f) goto L7;
            if (r2 < 0.0f) goto L10;
            r0 = r0 - 1;
            goto L4
        L10:
            return true;
        L7:
            return false;
        L13:
            return false;
        }

        @Override // java.lang.Comparable
        public int compareTo(Object r2) {
            return this.a.c - ((SolverVariable) r2).c;
        }

        public final boolean d(SolverVariable r6) {
            int r0 = 8;
        L4:
            if (r0 < 0) goto L12;
            float r2 = r6.i[r0];
            float r3 = this.a.i[r0];
            if (r3 != r2) goto L9;
            r0 = r0 - 1;
            goto L4
        L9:
            if (r3 >= r2) goto L12;
            return true;
        L12:
            return false;
        }

        public void e() {
            Arrays.fill(this.a.i, 0.0f);
        }

        public String toString() {
            String r1 = "[ ";
            if (this.a == null) goto L9;
            int r0 = 0;
        L6:
            if (r0 >= 9) goto L9;
            r1 = r1 + this.a.i[r0] + " ";
            r0 = r0 + 1;
        L9:
            return r1 + "] " + this.a;
        }
    }

    public h(c r3) {
        super(r3);
        this.g = TJ.FLAG_FORCESSE3;
        this.h = new SolverVariable[TJ.FLAG_FORCESSE3];
        this.i = new SolverVariable[TJ.FLAG_FORCESSE3];
        this.k = new b(this, this);
        this.l = r3;
    }

    static /* synthetic */ void E(h r0, SolverVariable r1) {
        r0.G(r1);
    }

    private final void F(SolverVariable r6) {
        int r0 = this.j + 1;
        SolverVariable[] r2 = this.h;
        if (r0 <= r2.length) goto L5;
        SolverVariable[] r1 = (SolverVariable[]) Arrays.copyOf(r2, r2.length * 2);
        this.h = r1;
        this.i = (SolverVariable[]) Arrays.copyOf(r1, r1.length * 2);
    L5:
        SolverVariable[] r3 = this.h;
        int r4 = this.j;
        r3[r4] = r6;
        int r5 = r4 + 1;
        this.j = r5;
        if (r5 > 1) goto L8;
    L17:
        r6.a = true;
        r6.a(this);
        return;
    L8:
        if (r3[r5 - 1].c <= r6.c) goto L17;
        int r7 = 0;
        int r8 = 0;
    L10:
        int r9 = this.j;
        if (r8 >= r9) goto L13;
        this.i[r8] = this.h[r8];
        r8 = r8 + 1;
        goto L10
    L13:
        Arrays.sort(this.i, 0, r9, new a(this));
    L15:
        if (r7 >= this.j) goto L17;
        this.h[r7] = this.i[r7];
        r7 = r7 + 1;
        goto L15
    }

    private final void G(SolverVariable r6) {
        int r1 = 0;
    L4:
        if (r1 >= this.j) goto L13;
        if (this.h[r1] == r6) goto L7;
        r1 = r1 + 1;
    L7:
        int r2 = this.j;
        if (r1 >= (r2 - 1)) goto L10;
        SolverVariable[] r3 = this.h;
        int r4 = r1 + 1;
        r3[r1] = r3[r4];
        r1 = r4;
        goto L7
    L10:
        this.j = r2 - 1;
        r6.a = false;
        return;
    }

    @Override // androidx.constraintlayout.solver.b
    public void B(d r6, androidx.constraintlayout.solver.b r7, boolean r8) {
        SolverVariable r9 = r7.a;
        if (r9 != null) goto L5;
        return;
    L5:
        androidx.constraintlayout.solver.b.a r10 = r7.e;
        int r0 = r10.i();
        int r1 = 0;
    L6:
        if (r1 >= r0) goto L11;
        SolverVariable r2 = r10.a(r1);
        float r3 = r10.j(r1);
        this.k.b(r2);
        if (this.k.a(r9, r3) == false) goto L10;
        F(r2);
    L10:
        this.b += r7.b * r3;
        r1 = r1 + 1;
        goto L6
    L11:
        G(r9);
    }

    @Override // androidx.constraintlayout.solver.b, androidx.constraintlayout.solver.d.a
    public SolverVariable b(d r5, boolean[] r6) {
        int r0 = 0;
        int r1 = -1;
    L4:
        if (r0 >= this.j) goto L17;
        SolverVariable r2 = this.h[r0];
        if (r6[r2.c] == true) goto L16;
        this.k.b(r2);
        b r3 = this.k;
        if (r1 != (-1)) goto L14;
        if (r3.c() == false) goto L16;
    L15:
        r1 = r0;
        goto L16
    L14:
        if (r3.d(this.h[r1]) == true) goto L15;
    L16:
        r0 = r0 + 1;
        goto L4
    L17:
        if (r1 != (-1)) goto L21;
        return null;
    L21:
        return this.h[r1];
    }

    @Override // androidx.constraintlayout.solver.b, androidx.constraintlayout.solver.d.a
    public void c(SolverVariable r4) {
        this.k.b(r4);
        this.k.e();
        r4.i[r4.e] = 1.0f;
        F(r4);
    }

    @Override // androidx.constraintlayout.solver.b, androidx.constraintlayout.solver.d.a
    public void clear() {
        this.j = 0;
        this.b = 0.0f;
    }

    @Override // androidx.constraintlayout.solver.b, androidx.constraintlayout.solver.d.a
    public boolean isEmpty() {
        if (this.j != 0) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // androidx.constraintlayout.solver.b
    public String toString() {
        String r0 = " goal -> (" + this.b + ") : ";
        int r1 = 0;
    L4:
        if (r1 >= this.j) goto L6;
        this.k.b(this.h[r1]);
        r0 = r0 + this.k + " ";
        r1 = r1 + 1;
        goto L4
    L6:
        return r0;
    }
}
