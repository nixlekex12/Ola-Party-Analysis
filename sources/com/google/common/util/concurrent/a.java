package com.google.common.util.concurrent;

import com.google.common.annotations.GwtCompatible;
import com.google.errorprone.annotations.ForOverride;
import java.util.concurrent.Executor;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtCompatible
abstract class a<I, O, F, T> extends g.a<O> implements Runnable {

    @CheckForNull
    m<? extends I> i;

    @CheckForNull
    F j;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$a, reason: collision with other inner class name */
    private static final class C0379a<I, O> extends a<I, O, com.google.common.base.g<? super I, ? extends O>, O> {
        C0379a(m<? extends I> r1, com.google.common.base.g<? super I, ? extends O> r2) {
            super(r1, r2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.common.util.concurrent.a
        @ParametricNullness
        /* bridge */ /* synthetic */ Object G(Object r1, @ParametricNullness Object r2) throws Exception {
            return I((com.google.common.base.g) r1, r2);
        }

        @Override // com.google.common.util.concurrent.a
        void H(@ParametricNullness O r1) {
            B(r1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @ParametricNullness
        O I(com.google.common.base.g<? super I, ? extends O> r1, @ParametricNullness I r2) {
            return r1.apply(r2);
        }
    }

    a(m<? extends I> r1, F r2) {
        this.i = (m) com.google.common.base.o.p(r1);
        this.j = (F) com.google.common.base.o.p(r2);
    }

    static <I, O> m<O> F(m<I> r1, com.google.common.base.g<? super I, ? extends O> r2, Executor r3) {
        com.google.common.base.o.p(r2);
        C0379a r0 = new C0379a(r1, r2);
        r1.addListener(r0, o.b(r3, r0));
        return r0;
    }

    @ParametricNullness
    @ForOverride
    abstract T G(F r1, @ParametricNullness I r2) throws Exception;

    @ForOverride
    abstract void H(@ParametricNullness T r1);

    @Override // com.google.common.util.concurrent.AbstractFuture
    protected final void m() {
        x(this.i);
        this.i = null;
        this.j = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        m<? extends I> r0 = this.i;
        F r1 = this.j;
        boolean r2 = isCancelled();
        boolean r3 = true;
        if (r0 != null) goto L5;
        boolean r5 = true;
    L6:
        boolean r4 = r2 | r5;
        if (r1 == null) goto L11;
        r3 = false;
    L11:
        if ((r4 | r3) == false) goto L13;
        return;
    L13:
        this.i = null;
        if (r0.isCancelled() == false) goto L43;
        D(r0);
        return;
    L43:
        Object r6 = G(r1, h.a(r0));     // Catch: Throwable -> L21
        this.j = null;
        H(r6);
        return;
    L21:
        th = move-exception;
        C(th);     // Catch: Throwable -> L25
        this.j = null;
        return;
    L25:
        th = move-exception;
        this.j = null;
        throw th;
    L28:
        e = move-exception;
        C(e);
        return;
    L37:
        cancel(false);
        return;
    L31:
        e = move-exception;
        C(e);
        return;
    L34:
        e = move-exception;
        C(e.getCause());
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.google.common.util.concurrent.AbstractFuture
    @CheckForNull
    protected String y() {
        m<? extends I> r0 = this.i;
        F r1 = this.j;
        String r2 = super.y();
        if (r0 == null) goto L5;
        String r3 = String.valueOf(r0);
        StringBuilder r4 = new StringBuilder(r3.length() + 16);
        r4.append("inputFuture=[");
        r4.append(r3);
        r4.append("], ");
        String r5 = r4.toString();
    L6:
        if (r1 == null) goto L9;
        String r6 = String.valueOf(r1);
        StringBuilder r7 = new StringBuilder((String.valueOf(r5).length() + 11) + r6.length());
        r7.append(r5);
        r7.append("function=[");
        r7.append(r6);
        r7.append("]");
        return r7.toString();
    L9:
        if (r2 == null) goto L15;
        String r8 = String.valueOf(r5);
        if (r2.length() == 0) goto L14;
        return r8.concat(r2);
    L14:
        return new String(r8);
    L15:
        return null;
    L5:
        r5 = "";
        goto L6
    }
}
