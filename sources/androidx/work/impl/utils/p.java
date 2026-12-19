package androidx.work.impl.utils;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class p implements androidx.work.m {
    static final String c = null;
    final WorkDatabase a;
    final androidx.work.impl.utils.taskexecutor.a b;

    class a implements Runnable {
        final /* synthetic */ UUID a;
        final /* synthetic */ androidx.work.d b;
        final /* synthetic */ androidx.work.impl.utils.futures.a c;
        final /* synthetic */ p d;

        a(p r1, UUID r2, androidx.work.d r3, androidx.work.impl.utils.futures.a r4) {
            this.d = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r0 = this.a.toString();
            androidx.work.j r1 = androidx.work.j.c();
            String r2 = p.c;
            r1.a(r2, String.format("Updating progress for %s (%s)", new Object[]{this.a, this.b}), new Throwable[0]);
            this.d.a.e();
            androidx.work.impl.model.p r3 = this.d.a.L().n(r0);     // Catch: Throwable -> L12
            if (r3 == null) goto L11;
            if (r3.b != WorkInfo.State.RUNNING) goto L8;
            this.d.a.K().f(new androidx.work.impl.model.m(r0, this.b));     // Catch: Throwable -> L12
        L9:
            this.c.o(null);     // Catch: Throwable -> L12
            this.d.a.A();     // Catch: Throwable -> L12
        L14:
            this.d.a.i();
            return;
        L8:
            androidx.work.j.c().h(r2, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", new Object[]{r0}), new Throwable[0]);     // Catch: Throwable -> L12
            goto L9
        L11:
            throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");     // Catch: Throwable -> L12
        L12:
            th = move-exception;
            androidx.work.j.c().b(p.c, "Error updating Worker progress", new Throwable[]{th});     // Catch: Throwable -> L16
            this.c.p(th);     // Catch: Throwable -> L16
        L16:
            th = move-exception;
            this.d.a.i();
            throw th;
        }
    }

    static {
        c = androidx.work.j.f("WorkProgressUpdater");
    }

    public p(@NonNull WorkDatabase r1, @NonNull androidx.work.impl.utils.taskexecutor.a r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // androidx.work.m
    @NonNull
    public com.google.common.util.concurrent.m<Void> a(@NonNull Context r3, @NonNull UUID r4, @NonNull androidx.work.d r5) {
        androidx.work.impl.utils.futures.a r6 = androidx.work.impl.utils.futures.a.s();
        this.b.b(new a(this, r4, r5, r6));
        return r6;
    }
}
