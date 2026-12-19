package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import java.util.concurrent.Executor;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
public final class e {
    private static final Logger c = null;

    @CheckForNull
    @GuardedBy
    private a a;

    @GuardedBy
    private boolean b;

    private static final class a {
        final Runnable a;
        final Executor b;

        @CheckForNull
        a c;

        a(Runnable r1, Executor r2, @CheckForNull a r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }
    }

    static {
        c = Logger.getLogger(e.class.getName());
    }

    public e() {
    }

    private static void c(Runnable r5, Executor r6) {
        r6.execute(r5);     // Catch: RuntimeException -> L4
        return;
    L4:
        e = move-exception;
        Logger r1 = c;
        Level r2 = Level.SEVERE;
        String r7 = String.valueOf(r5);
        String r8 = String.valueOf(r6);
        StringBuilder r4 = new StringBuilder((r7.length() + 57) + r8.length());
        r4.append("RuntimeException while executing runnable ");
        r4.append(r7);
        r4.append(" with executor ");
        r4.append(r8);
        r1.log(r2, r4.toString(), e);
    }

    public void a(Runnable r3, Executor r4) {
        com.google.common.base.o.q(r3, "Runnable was null.");
        com.google.common.base.o.q(r4, "Executor was null.");
        monitor-enter(this);
    L12:
        th = move-exception;
        throw th;
    L5:
        if (this.b == true) goto L9;
        this.a = new a(r3, r4, this.a);     // Catch: Throwable -> L12
        monitor-exit(this);     // Catch: Throwable -> L12
        return;
    L9:
        monitor-exit(this);     // Catch: Throwable -> L12
        c(r3, r4);
    }

    public void b() {
        monitor-enter(this);
    L14:
        th = move-exception;
        throw th;
    L4:
        if (this.b == false) goto L7;
        monitor-exit(this);     // Catch: Throwable -> L14
        return;
    L7:
        this.b = true;     // Catch: Throwable -> L14
        a r0 = this.a;     // Catch: Throwable -> L14
        a r1 = null;
        this.a = null;     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L14
    L9:
        if (r0 == null) goto L11;
        a r2 = r0.c;
        r0.c = r1;
        r1 = r0;
        r0 = r2;
    L11:
        if (r1 == null) goto L13;
        c(r1.a, r1.b);
        r1 = r1.c;
        goto L11
    }
}
