package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.constraints.c;
import androidx.work.impl.constraints.d;
import androidx.work.impl.model.p;
import androidx.work.j;
import com.google.common.util.concurrent.m;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class ConstraintTrackingWorker extends ListenableWorker implements c {
    private static final String g = null;
    private WorkerParameters a;
    final Object b;
    volatile boolean c;
    androidx.work.impl.utils.futures.a<ListenableWorker.a> d;

    @Nullable
    private ListenableWorker f;

    class a implements Runnable {
        final /* synthetic */ ConstraintTrackingWorker a;

        a(ConstraintTrackingWorker r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.e();
        }
    }

    class b implements Runnable {
        final /* synthetic */ m a;
        final /* synthetic */ ConstraintTrackingWorker b;

        b(ConstraintTrackingWorker r1, m r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object r0 = this.b.b;
            monitor-enter(r0);
        L10:
            th = move-exception;
            throw th;
        L5:
            if (this.b.c == false) goto L7;
            this.b.d();     // Catch: Throwable -> L10
        L8:
            monitor-exit(r0);     // Catch: Throwable -> L10
            return;
        L7:
            this.b.d.q(this.a);     // Catch: Throwable -> L10
            goto L8
        }
    }

    static {
        g = j.f("ConstraintTrkngWrkr");
    }

    public ConstraintTrackingWorker(@NonNull Context r1, @NonNull WorkerParameters r2) {
        super(r1, r2);
        this.a = r2;
        this.b = new Object();
        this.c = false;
        this.d = androidx.work.impl.utils.futures.a.s();
    }

    @Override // androidx.work.impl.constraints.c
    public void a(@NonNull List<String> r7) {
        j.c().a(g, String.format("Constraints changed for %s", new Object[]{r7}), new Throwable[0]);
        Object r8 = this.b;
        monitor-enter(r8);
        this.c = true;     // Catch: Throwable -> L7
        monitor-exit(r8);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @NonNull
    @RestrictTo
    @VisibleForTesting
    public WorkDatabase b() {
        return androidx.work.impl.j.k(getApplicationContext()).o();
    }

    void c() {
        this.d.o(ListenableWorker.a.a());
    }

    void d() {
        this.d.o(ListenableWorker.a.b());
    }

    void e() {
        String r0 = getInputData().i("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (TextUtils.isEmpty(r0) == false) goto L7;
        j.c().b(g, "No worker to delegate to.", new Throwable[0]);
    L5:
        c();
        return;
    L7:
        ListenableWorker r1 = getWorkerFactory().b(getApplicationContext(), r0, this.a);
        this.f = r1;
        if (r1 != null) goto L10;
        j.c().a(g, "No worker to delegate to.", new Throwable[0]);
        goto L5
    L10:
        p r2 = b().L().n(getId().toString());
        if (r2 != null) goto L14;
        c();
        return;
    L14:
        d r3 = new d(getApplicationContext(), getTaskExecutor(), this);
        r3.d(Collections.singletonList(r2));
        if (r3.c(getId().toString()) == false) goto L31;
        j.c().a(g, String.format("Constraints met for delegate %s", new Object[]{r0}), new Throwable[0]);
        m<ListenableWorker.a> r4 = this.f.startWork();     // Catch: Throwable -> L19
        r4.addListener(new b(this, r4), getBackgroundExecutor());     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        j r5 = j.c();
        String r6 = g;
        r5.a(r6, String.format("Delegated worker %s threw exception in startWork.", new Object[]{r0}), new Throwable[]{th});
        monitor-enter(this.b);
    L28:
        th = move-exception;
        throw th;
    L23:
        if (this.c == false) goto L25;
        j.c().a(r6, "Constraints were unmet, Retrying.", new Throwable[0]);     // Catch: Throwable -> L28
        d();     // Catch: Throwable -> L28
    L26:
        return;
    L25:
        c();     // Catch: Throwable -> L28
        goto L26
    L31:
        j.c().a(g, String.format("Constraints not met for delegate %s. Requesting retry.", new Object[]{r0}), new Throwable[0]);
        d();
    }

    @Override // androidx.work.impl.constraints.c
    public void f(@NonNull List<String> r1) {
    }

    @Override // androidx.work.ListenableWorker
    @NonNull
    @RestrictTo
    @VisibleForTesting
    public androidx.work.impl.utils.taskexecutor.a getTaskExecutor() {
        return androidx.work.impl.j.k(getApplicationContext()).p();
    }

    @Override // androidx.work.ListenableWorker
    public boolean isRunInForeground() {
        ListenableWorker r0 = this.f;
        if (r0 != null) goto L5;
    L7:
        return false;
    L5:
        if (r0.isRunInForeground() == false) goto L7;
        return true;
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        ListenableWorker r0 = this.f;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r0.isStopped() == true) goto L9;
        this.f.stop();
        return;
    }

    @Override // androidx.work.ListenableWorker
    @NonNull
    public m<ListenableWorker.a> startWork() {
        getBackgroundExecutor().execute(new a(this));
        return this.d;
    }
}
