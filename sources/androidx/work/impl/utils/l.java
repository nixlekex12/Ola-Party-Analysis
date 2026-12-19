package androidx.work.impl.utils;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class l implements Runnable {
    private static final String d = null;
    private final androidx.work.impl.j a;
    private final String b;
    private final boolean c;

    static {
        d = androidx.work.j.f("StopWorkRunnable");
    }

    public l(@NonNull androidx.work.impl.j r1, @NonNull String r2, boolean r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        WorkDatabase r0 = this.a.o();
        androidx.work.impl.d r1 = this.a.m();
        androidx.work.impl.model.q r2 = r0.L();
        r0.e();
        boolean r3 = r1.h(this.b);     // Catch: Throwable -> L14
        if (this.c == false) goto L6;
        boolean r4 = this.a.m().n(this.b);     // Catch: Throwable -> L14
    L11:
        androidx.work.j.c().a(d, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", new Object[]{this.b, Boolean.valueOf(r4)}), new Throwable[0]);     // Catch: Throwable -> L14
        r0.A();     // Catch: Throwable -> L14
        r0.i();
        return;
    L6:
        if (r3 == false) goto L8;
    L10:
        r4 = this.a.m().o(this.b);     // Catch: Throwable -> L14
        goto L11
    L8:
        if (r2.e(this.b) != WorkInfo.State.RUNNING) goto L10;
        r2.a(WorkInfo.State.ENQUEUED, new String[]{this.b});     // Catch: Throwable -> L14
    L14:
        th = move-exception;
        r0.i();
        throw th;
    }
}
