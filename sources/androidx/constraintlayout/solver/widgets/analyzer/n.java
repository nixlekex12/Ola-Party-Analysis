package androidx.constraintlayout.solver.widgets.analyzer;

import androidx.constraintlayout.solver.widgets.ConstraintAnchor;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import com.yy.appbase.unifyconfig.config.ChangedBindAccount;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class n {
    static int g;
    ArrayList<ConstraintWidget> a;
    int b;
    boolean c;
    int d;
    ArrayList<a> e;
    private int f;

    class a {
        WeakReference<ConstraintWidget> a;
        int b;
        int c;
        int d;
        int e;
        int f;
        int g;
        final /* synthetic */ n h;

        public a(n r1, ConstraintWidget r2, androidx.constraintlayout.solver.d r3, int r4) {
            this.h = r1;
            this.a = new WeakReference(r2);
            this.b = r3.y(r2.f808J);
            this.c = r3.y(r2.K);
            this.d = r3.y(r2.L);
            this.e = r3.y(r2.M);
            this.f = r3.y(r2.N);
            this.g = r4;
        }
    }

    static {
    }

    public n(int r3) {
        this.a = new ArrayList();
        this.c = false;
        this.e = null;
        this.f = -1;
        int r0 = g;
        g = r0 + 1;
        this.b = r0;
        this.d = r3;
    }

    private String e() {
        int r0 = this.d;
        if (r0 != 0) goto L7;
        return "Horizontal";
    L7:
        if (r0 != 1) goto L11;
        return "Vertical";
    L11:
        if (r0 != 2) goto L14;
        return "Both";
    L14:
        return ChangedBindAccount.PayPlatform.UNKNOWN;
    }

    private int j(androidx.constraintlayout.solver.d r5, ArrayList<ConstraintWidget> r6, int r7) {
        int r0 = 0;
        androidx.constraintlayout.solver.widgets.d r1 = (androidx.constraintlayout.solver.widgets.d) r6.get(0).L();
        r5.E();
        r1.g(r5, false);
        int r2 = 0;
    L4:
        if (r2 >= r6.size()) goto L6;
        r6.get(r2).g(r5, false);
        r2 = r2 + 1;
        goto L4
    L6:
        if (r7 != 0) goto L11;
        if (r1.X0 <= 0) goto L11;
        androidx.constraintlayout.solver.widgets.b.b(r1, r5, r6, 0);
    L11:
        if (r7 == 1) goto L13;
    L28:
        r5.A();     // Catch: Exception -> L17
    L19:
        this.e = new ArrayList();
    L21:
        if (r0 >= r6.size()) goto L23;
        a r3 = new a(this, r6.get(r0), r5, r7);
        this.e.add(r3);
        r0 = r0 + 1;
        goto L21
    L23:
        if (r7 != 0) goto L27;
        int r8 = r5.y(r1.f808J);
        ConstraintAnchor r9 = r1.L;
    L25:
        int r10 = r5.y(r9);
        r5.E();
        return r10 - r8;
    L27:
        r8 = r5.y(r1.K);
        r9 = r1.M;
    L17:
        e = move-exception;
        e.printStackTrace();
        goto L19
    L13:
        if (r1.Y0 <= 0) goto L28;
        androidx.constraintlayout.solver.widgets.b.b(r1, r5, r6, 1);
        goto L28
    }

    public boolean a(ConstraintWidget r2) {
        if (this.a.contains(r2) == false) goto L6;
        return false;
    L6:
        this.a.add(r2);
        return true;
    }

    public void b(ArrayList<n> r6) {
        int r0 = this.a.size();
        if (this.f == (-1)) goto L12;
        if (r0 <= 0) goto L12;
        int r1 = 0;
    L7:
        if (r1 >= r6.size()) goto L12;
        n r2 = r6.get(r1);
        if (this.f != r2.b) goto L11;
        g(this.d, r2);
    L11:
        r1 = r1 + 1;
    L12:
        if (r0 != 0) goto L18;
        r6.remove(this);
        return;
    }

    public int c() {
        return this.b;
    }

    public int d() {
        return this.d;
    }

    public int f(androidx.constraintlayout.solver.d r2, int r3) {
        if (this.a.size() != 0) goto L7;
        return 0;
    L7:
        return j(r2, this.a, r3);
    }

    public void g(int r4, n r5) {
        Iterator<ConstraintWidget> r0 = this.a.iterator();
    L4:
        if (r0.hasNext() == false) goto L9;
        ConstraintWidget r1 = r0.next();
        r5.a(r1);
        int r2 = r5.c();
        if (r4 == 0) goto L7;
        r1.L0 = r2;
        goto L4
    L7:
        r1.K0 = r2;
        goto L4
    L9:
        this.f = r5.b;
    }

    public void h(boolean r1) {
        this.c = r1;
    }

    public void i(int r1) {
        this.d = r1;
    }

    public String toString() {
        String r0 = e() + " [" + this.b + "] <";
        Iterator<ConstraintWidget> r1 = this.a.iterator();
    L4:
        if (r1.hasNext() == false) goto L7;
        r0 = r0 + " " + r1.next().u();
        goto L4
    L7:
        return r0 + " >";
    }
}
