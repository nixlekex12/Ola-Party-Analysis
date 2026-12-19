package androidx.work.impl.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.os.BuildCompat;
import androidx.work.ListenableWorker;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class n implements Runnable {
    static final String h = null;
    final androidx.work.impl.utils.futures.a<Void> a;
    final Context b;
    final androidx.work.impl.model.p c;
    final ListenableWorker d;
    final androidx.work.f f;
    final androidx.work.impl.utils.taskexecutor.a g;

    class a implements Runnable {
        final /* synthetic */ androidx.work.impl.utils.futures.a a;
        final /* synthetic */ n b;

        a(n r1, androidx.work.impl.utils.futures.a r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.q(this.b.d.getForegroundInfoAsync());
        }
    }

    class b implements Runnable {
        final /* synthetic */ androidx.work.impl.utils.futures.a a;
        final /* synthetic */ n b;

        b(n r1, androidx.work.impl.utils.futures.a r2) {
            this.b = r1;
            this.a = r2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            androidx.work.e r0 = (androidx.work.e) this.a.get();     // Catch: Throwable -> L7
            if (r0 == null) goto L6;
            androidx.work.j.c().a(n.h, String.format("Updating notification for %s", new Object[]{this.b.c.c}), new Throwable[0]);     // Catch: Throwable -> L7
            this.b.d.setRunInForeground(true);     // Catch: Throwable -> L7
            n r1 = this.b;     // Catch: Throwable -> L7
            r1.a.q(r1.f.a(r1.b, r1.d.getId(), r0));     // Catch: Throwable -> L7
            return;
        L6:
            throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", new Object[]{this.b.c.c}));     // Catch: Throwable -> L7
        L7:
            th = move-exception;
            this.b.a.p(th);
        }
    }

    static {
        h = androidx.work.j.f("WorkForegroundRunnable");
    }

    @SuppressLint({"LambdaLast"})
    public n(@NonNull Context r2, @NonNull androidx.work.impl.model.p r3, @NonNull ListenableWorker r4, @NonNull androidx.work.f r5, @NonNull androidx.work.impl.utils.taskexecutor.a r6) {
        this.a = androidx.work.impl.utils.futures.a.s();
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public com.google.common.util.concurrent.m<Void> a() {
        return this.a;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"UnsafeExperimentalUsageError"})
    public void run() {
        if (this.c.q == true) goto L5;
    L9:
        this.a.o(null);
        return;
    L5:
        if (BuildCompat.c() == true) goto L9;
        androidx.work.impl.utils.futures.a r0 = androidx.work.impl.utils.futures.a.s();
        this.g.a().execute(new a(this, r0));
        r0.addListener(new b(this, r0), this.g.a());
    }
}
