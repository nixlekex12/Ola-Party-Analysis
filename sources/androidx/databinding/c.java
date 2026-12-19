package androidx.databinding;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class c<C, T, A> implements Cloneable {
    private List<C> a;
    private long b;
    private long[] c;
    private int d;
    private final a<C, T, A> f;

    public static abstract class a<C, T, A> {
        public a() {
        }

        public abstract void a(C r1, T r2, int r3, A r4);
    }

    public c(a<C, T, A> r3) {
        this.a = new ArrayList();
        this.b = 0;
        this.f = r3;
    }

    private boolean e(int r11) {
        if (r11 < 64) goto L5;
        long[] r7 = this.c;
        if (r7 != null) goto L12;
        return false;
    L12:
        int r8 = (r11 / 64) - 1;
        if (r8 < r7.length) goto L15;
        return false;
    L15:
        long r2 = 1 << (r11 % 64);
        if ((r2 & r7[r8]) != 0) goto L21;
        return false;
    L21:
        return true;
    L5:
        if (((1 << r11) & this.b) != 0) goto L20;
        return false;
    L20:
        return true;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void g(T r8, int r9, A r10, int r11, int r12, long r13) {
        long r0 = 1;
    L3:
        if (r11 >= r12) goto L8;
        if ((r13 & r0) != 0) goto L7;
        this.f.a(this.a.get(r11), r8, r9, r10);
    L7:
        r0 = r0 << 1;
        r11 = r11 + 1;
        goto L3
    }

    private void h(T r11, int r12, A r13) {
        g(r11, r12, r13, 0, Math.min(64, this.a.size()), this.b);
    }

    private void i(T r10, int r11, A r12) {
        int r6 = this.a.size();
        long[] r0 = this.c;
        if (r0 != null) goto L5;
        int r1 = -1;
    L6:
        j(r10, r11, r12, r1);
        g(r10, r11, r12, (r1 + 2) * 64, r6, 0);
        return;
    L5:
        r1 = r0.length - 1;
        goto L6
    }

    private void j(T r10, int r11, A r12, int r13) {
        if (r13 >= 0) goto L4;
        h(r10, r11, r12);
        return;
    L4:
        long r7 = this.c[r13];
        int r5 = (r13 + 1) * 64;
        int r6 = Math.min(this.a.size(), r5 + 64);
        j(r10, r11, r12, r13 - 1);
        g(r10, r11, r12, r5, r6, r7);
    }

    private void l(int r10, long r11) {
        int r0 = (r10 + 64) - 1;
        long r2 = Long.MIN_VALUE;
    L3:
        if (r0 < r10) goto L8;
        if ((r11 & r2) == 0) goto L7;
        this.a.remove(r0);
    L7:
        r2 = r2 >>> 1;
        r0 = r0 - 1;
        goto L3
    }

    private void m(int r9) {
        if (r9 >= 64) goto L5;
        this.b = (1 << r9) | this.b;
        return;
    L5:
        int r3 = (r9 / 64) - 1;
        long[] r4 = this.c;
        if (r4 != null) goto L9;
        this.c = new long[this.a.size() / 64];
    L11:
        long r0 = 1 << (r9 % 64);
        long[] r10 = this.c;
        r10[r3] = r0 | r10[r3];
        return;
    L9:
        if (r4.length > r3) goto L11;
        long[] r5 = new long[this.a.size() / 64];
        long[] r6 = this.c;
        System.arraycopy(r6, 0, r5, 0, r6.length);
        this.c = r5;
        goto L11
    }

    public synchronized void b(C r2) {
        monitor-enter(this);
        if (r2 == null) goto L14;
        int r0 = this.a.lastIndexOf(r2);     // Catch: Throwable -> L11
        if (r0 >= 0) goto L7;
    L8:
        this.a.add(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L7:
        if (e(r0) == false) goto L9;
    L14:
        throw new IllegalArgumentException("callback cannot be null");     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    public synchronized c<C, T, A> c() {
        monitor-enter(this);
        c<C, T, A> r1 = (c) super.clone();     // Catch: Throwable -> L14 CloneNotSupportedException -> L16
        r1.b = 0;     // Catch: CloneNotSupportedException -> L12 Throwable -> L14
        r1.c = null;     // Catch: CloneNotSupportedException -> L12 Throwable -> L14
        int r0 = 0;
        r1.d = 0;     // Catch: CloneNotSupportedException -> L12 Throwable -> L14
        r1.a = new ArrayList();     // Catch: CloneNotSupportedException -> L12 Throwable -> L14
        int r2 = this.a.size();     // Catch: CloneNotSupportedException -> L12 Throwable -> L14
    L7:
        if (r0 >= r2) goto L19;
        if (e(r0) == true) goto L11;
        r1.a.add(this.a.get(r0));     // Catch: CloneNotSupportedException -> L12 Throwable -> L14
    L11:
        r0 = r0 + 1;
    L19:
        monitor-exit(this);
        return r1;
    L12:
        CloneNotSupportedException e = e;
    L18:
        e.printStackTrace();     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        throw th;
    L16:
        e = move-exception;
        r1 = null;
        e = e;
        goto L18
    }

    public /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return c();
    }

    public synchronized void f(T r4, int r5, A r6) {
        monitor-enter(this);
        this.d++;     // Catch: Throwable -> L18
        i(r4, r5, r6);     // Catch: Throwable -> L18
        int r7 = this.d - 1;     // Catch: Throwable -> L18
        this.d = r7;     // Catch: Throwable -> L18
        if (r7 != 0) goto L16;
        long[] r8 = this.c;     // Catch: Throwable -> L18
        if (r8 == null) goto L13;
        int r9 = r8.length - 1;     // Catch: Throwable -> L18
    L8:
        if (r9 < 0) goto L13;
        long r1 = this.c[r9];     // Catch: Throwable -> L18
        if (r1 == 0) goto L12;
        l((r9 + 1) * 64, r1);     // Catch: Throwable -> L18
        this.c[r9] = 0;     // Catch: Throwable -> L18
    L12:
        r9 = r9 - 1;     // Catch: Throwable -> L18
    L13:
        long r0 = this.b;     // Catch: Throwable -> L18
        if (r0 == 0) goto L16;
        l(0, r0);     // Catch: Throwable -> L18
        this.b = 0;     // Catch: Throwable -> L18
    L16:
        monitor-exit(this);
        return;
    L18:
        th = move-exception;
        throw th;
    }

    public synchronized void k(C r2) {
        monitor-enter(this);
    L11:
        th = move-exception;
        throw th;
    L4:
        if (this.d != 0) goto L6;
        this.a.remove(r2);     // Catch: Throwable -> L11
    L9:
        monitor-exit(this);
        return;
    L6:
        int r3 = this.a.lastIndexOf(r2);     // Catch: Throwable -> L11
        if (r3 < 0) goto L9;
        m(r3);     // Catch: Throwable -> L11
        goto L9
    }
}
