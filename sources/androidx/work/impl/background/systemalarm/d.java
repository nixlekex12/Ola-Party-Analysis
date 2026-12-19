package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.impl.model.p;
import androidx.work.impl.utils.m;
import androidx.work.impl.utils.q;
import androidx.work.j;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class d implements androidx.work.impl.constraints.c, androidx.work.impl.b, q.b {
    private static final String k = null;
    private final Context a;
    private final int b;
    private final String c;
    private final e d;
    private final androidx.work.impl.constraints.d f;
    private final Object g;
    private int h;

    @Nullable
    private PowerManager.WakeLock i;
    private boolean j;

    static {
        k = j.f("DelayMetCommandHandler");
    }

    d(@NonNull Context r1, int r2, @NonNull String r3, @NonNull e r4) {
        this.a = r1;
        this.b = r2;
        this.d = r4;
        this.c = r3;
        this.f = new androidx.work.impl.constraints.d(r1, r4.f(), this);
        this.j = false;
        this.h = 0;
        this.g = new Object();
    }

    private void d() {
        Object r0 = this.g;
        monitor-enter(r0);
        this.f.e();     // Catch: Throwable -> L11
        this.d.h().c(this.c);     // Catch: Throwable -> L11
        PowerManager.WakeLock r1 = this.i;     // Catch: Throwable -> L11
        if (r1 != null) goto L7;
    L9:
        monitor-exit(r0);     // Catch: Throwable -> L11
        return;
    L7:
        if (r1.isHeld() == false) goto L9;
        j.c().a(k, String.format("Releasing wakelock %s for WorkSpec %s", new Object[]{this.i, this.c}), new Throwable[0]);     // Catch: Throwable -> L11
        this.i.release();     // Catch: Throwable -> L11
    L11:
        th = move-exception;
        throw th;
    }

    private void g() {
        Object r0 = this.g;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.h >= 2) goto L10;
        this.h = 2;     // Catch: Throwable -> L13
        j r1 = j.c();     // Catch: Throwable -> L13
        String r2 = k;     // Catch: Throwable -> L13
        r1.a(r2, String.format("Stopping work for WorkSpec %s", new Object[]{this.c}), new Throwable[0]);     // Catch: Throwable -> L13
        Intent r3 = b.g(this.a, this.c);     // Catch: Throwable -> L13
        e r5 = this.d;     // Catch: Throwable -> L13
        r5.k(new e.b(r5, r3, this.b));     // Catch: Throwable -> L13
        if (this.d.e().g(this.c) == false) goto L9;
        j.c().a(r2, String.format("WorkSpec %s needs to be rescheduled", new Object[]{this.c}), new Throwable[0]);     // Catch: Throwable -> L13
        Intent r4 = b.f(this.a, this.c);     // Catch: Throwable -> L13
        e r6 = this.d;     // Catch: Throwable -> L13
        r6.k(new e.b(r6, r4, this.b));     // Catch: Throwable -> L13
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return;
    L9:
        j.c().a(r2, String.format("Processor does not have WorkSpec %s. No need to reschedule ", new Object[]{this.c}), new Throwable[0]);     // Catch: Throwable -> L13
        goto L11
    L10:
        j.c().a(k, String.format("Already stopped work for %s", new Object[]{this.c}), new Throwable[0]);     // Catch: Throwable -> L13
        goto L11
    }

    @Override // androidx.work.impl.constraints.c
    public void a(@NonNull List<String> r1) {
        g();
    }

    @Override // androidx.work.impl.utils.q.b
    public void b(@NonNull String r5) {
        j.c().a(k, String.format("Exceeded time limits on execution for %s", new Object[]{r5}), new Throwable[0]);
        g();
    }

    @Override // androidx.work.impl.b
    public void c(@NonNull String r6, boolean r7) {
        j.c().a(k, String.format("onExecuted %s, %s", new Object[]{r6, Boolean.valueOf(r7)}), new Throwable[0]);
        d();
        if (r7 == false) goto L6;
        Intent r8 = b.f(this.a, this.c);
        e r9 = this.d;
        r9.k(new e.b(r9, r8, this.b));
    L6:
        if (this.j == false) goto L9;
        Intent r10 = b.a(this.a);
        e r11 = this.d;
        r11.k(new e.b(r11, r10, this.b));
        return;
    }

    @WorkerThread
    void e() {
        this.i = m.b(this.a, String.format("%s (%s)", new Object[]{this.c, Integer.valueOf(this.b)}));
        j r0 = j.c();
        String r2 = k;
        r0.a(r2, String.format("Acquiring wakelock %s for WorkSpec %s", new Object[]{this.i, this.c}), new Throwable[0]);
        this.i.acquire();
        p r1 = this.d.g().o().L().n(this.c);
        if (r1 != null) goto L6;
        g();
        return;
    L6:
        boolean r3 = r1.b();
        this.j = r3;
        if (r3 == true) goto L9;
        j.c().a(r2, String.format("No constraints for %s", new Object[]{this.c}), new Throwable[0]);
        f(Collections.singletonList(this.c));
        return;
    L9:
        this.f.d(Collections.singletonList(r1));
    }

    @Override // androidx.work.impl.constraints.c
    public void f(@NonNull List<String> r7) {
        if (r7.contains(this.c) == true) goto L5;
        return;
    L5:
        Object r8 = this.g;
        monitor-enter(r8);
    L16:
        th = move-exception;
        throw th;
    L8:
        if (this.h != 0) goto L13;
        this.h = 1;     // Catch: Throwable -> L16
        j.c().a(k, String.format("onAllConstraintsMet for %s", new Object[]{this.c}), new Throwable[0]);     // Catch: Throwable -> L16
        if (this.d.e().j(this.c) == false) goto L12;
        this.d.h().b(this.c, 600000, this);     // Catch: Throwable -> L16
    L14:
        monitor-exit(r8);     // Catch: Throwable -> L16
        return;
    L12:
        d();     // Catch: Throwable -> L16
        goto L14
    L13:
        j.c().a(k, String.format("Already started work for %s", new Object[]{this.c}), new Throwable[0]);     // Catch: Throwable -> L16
        goto L14
    }
}
