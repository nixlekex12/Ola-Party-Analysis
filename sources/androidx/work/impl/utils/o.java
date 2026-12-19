package androidx.work.impl.utils;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.WorkInfo;
import androidx.work.impl.WorkDatabase;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class o implements androidx.work.f {
    private static final String d = null;
    private final androidx.work.impl.utils.taskexecutor.a a;
    final androidx.work.impl.foreground.a b;
    final androidx.work.impl.model.q c;

    class a implements Runnable {
        final /* synthetic */ androidx.work.impl.utils.futures.a a;
        final /* synthetic */ UUID b;
        final /* synthetic */ androidx.work.e c;
        final /* synthetic */ Context d;
        final /* synthetic */ o f;

        a(o r1, androidx.work.impl.utils.futures.a r2, UUID r3, androidx.work.e r4, Context r5) {
            this.f = r1;
            this.a = r2;
            this.b = r3;
            this.c = r4;
            this.d = r5;
        }

        @Override // java.lang.Runnable
        public void run() {
        L13:
            th = move-exception;
            this.a.p(th);
            return;
        L3:
            if (this.a.isCancelled() == true) goto L11;
            String r0 = this.b.toString();     // Catch: Throwable -> L13
            WorkInfo.State r1 = this.f.c.e(r0);     // Catch: Throwable -> L13
            if (r1 == null) goto L10;
            if (r1.isFinished() == true) goto L10;
            this.f.b.b(r0, this.c);     // Catch: Throwable -> L13
            Intent r2 = androidx.work.impl.foreground.b.b(this.d, r0, this.c);     // Catch: Throwable -> L13
            this.d.startService(r2);     // Catch: Throwable -> L13
        L10:
            throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");     // Catch: Throwable -> L13
        L11:
            this.a.o(null);     // Catch: Throwable -> L13
        }
    }

    static {
        d = androidx.work.j.f("WMFgUpdater");
    }

    public o(@NonNull WorkDatabase r1, @NonNull androidx.work.impl.foreground.a r2, @NonNull androidx.work.impl.utils.taskexecutor.a r3) {
        this.b = r2;
        this.a = r3;
        this.c = r1.L();
    }

    @Override // androidx.work.f
    @NonNull
    public com.google.common.util.concurrent.m<Void> a(@NonNull Context r10, @NonNull UUID r11, @NonNull androidx.work.e r12) {
        androidx.work.impl.utils.futures.a r6 = androidx.work.impl.utils.futures.a.s();
        this.a.b(new a(this, r6, r11, r12, r10));
        return r6;
    }
}
