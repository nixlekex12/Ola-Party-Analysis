package androidx.work.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.work.ListenableWorker;
import androidx.work.WorkInfo;
import androidx.work.WorkerParameters;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.model.p;
import androidx.work.impl.model.q;
import androidx.work.impl.model.t;
import androidx.work.impl.utils.n;
import androidx.work.impl.utils.o;
import com.google.common.util.concurrent.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class k implements Runnable {
    static final String u = null;
    Context a;
    private String b;
    private List<e> c;
    private WorkerParameters.a d;
    p f;
    ListenableWorker g;
    androidx.work.impl.utils.taskexecutor.a h;

    @NonNull
    ListenableWorker.a i;
    private androidx.work.a j;
    private androidx.work.impl.foreground.a k;
    private WorkDatabase l;
    private q m;
    private androidx.work.impl.model.b n;
    private t o;
    private List<String> p;
    private String q;

    @NonNull
    androidx.work.impl.utils.futures.a<Boolean> r;

    @Nullable
    m<ListenableWorker.a> s;
    private volatile boolean t;

    class a implements Runnable {
        final /* synthetic */ m a;
        final /* synthetic */ androidx.work.impl.utils.futures.a b;
        final /* synthetic */ k c;

        a(k r1, m r2, androidx.work.impl.utils.futures.a r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.get();     // Catch: Throwable -> L4
            androidx.work.j.c().a(k.u, String.format("Starting work for %s", new Object[]{this.c.f.c}), new Throwable[0]);     // Catch: Throwable -> L4
            k r0 = this.c;     // Catch: Throwable -> L4
            r0.s = r0.g.startWork();     // Catch: Throwable -> L4
            this.b.q(this.c.s);     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            this.b.p(th);
        }
    }

    class b implements Runnable {
        final /* synthetic */ androidx.work.impl.utils.futures.a a;
        final /* synthetic */ String b;
        final /* synthetic */ k c;

        b(k r1, androidx.work.impl.utils.futures.a r2, String r3) {
            this.c = r1;
            this.a = r2;
            this.b = r3;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            ListenableWorker.a r2 = (ListenableWorker.a) this.a.get();     // Catch: Throwable -> L8 ExecutionException -> L10 InterruptedException -> L12 CancellationException -> L14
            if (r2 != null) goto L6;
            androidx.work.j.c().b(k.u, String.format("%s returned a null result. Treating it as a failure.", new Object[]{this.c.f.c}), new Throwable[0]);     // Catch: Throwable -> L8 ExecutionException -> L10 InterruptedException -> L12 CancellationException -> L14
        L22:
        L16:
            this.c.f();
            return;
        L6:
            androidx.work.j.c().a(k.u, String.format("%s returned a %s result.", new Object[]{this.c.f.c, r2}), new Throwable[0]);     // Catch: Throwable -> L8 ExecutionException -> L10 InterruptedException -> L12 CancellationException -> L14
            this.c.i = r2;     // Catch: Throwable -> L8 ExecutionException -> L10 InterruptedException -> L12 CancellationException -> L14
        L8:
            th = move-exception;
            this.c.f();
            throw th;
        L12:
            e = e;
        L13:
            androidx.work.j.c().b(k.u, String.format("%s failed because it threw an exception/error", new Object[]{this.b}), new Throwable[]{e});     // Catch: Throwable -> L8
        L14:
            e = move-exception;
            androidx.work.j.c().d(k.u, String.format("%s was cancelled", new Object[]{this.b}), new Throwable[]{e});     // Catch: Throwable -> L8
        L10:
            e = e;
            goto L13
        }
    }

    @RestrictTo
    public static class c {

        @NonNull
        Context a;

        @Nullable
        ListenableWorker b;

        @NonNull
        androidx.work.impl.foreground.a c;

        @NonNull
        androidx.work.impl.utils.taskexecutor.a d;

        @NonNull
        androidx.work.a e;

        @NonNull
        WorkDatabase f;

        @NonNull
        String g;
        List<e> h;

        @NonNull
        WorkerParameters.a i;

        public c(@NonNull Context r2, @NonNull androidx.work.a r3, @NonNull androidx.work.impl.utils.taskexecutor.a r4, @NonNull androidx.work.impl.foreground.a r5, @NonNull WorkDatabase r6, @NonNull String r7) {
            this.i = new WorkerParameters.a();
            this.a = r2.getApplicationContext();
            this.d = r4;
            this.c = r5;
            this.e = r3;
            this.f = r6;
            this.g = r7;
        }

        @NonNull
        public k a() {
            return new k(this);
        }

        @NonNull
        public c b(@Nullable WorkerParameters.a r1) {
            if (r1 == null) goto L4;
            this.i = r1;
        L4:
            return this;
        }

        @NonNull
        public c c(@NonNull List<e> r1) {
            this.h = r1;
            return this;
        }
    }

    static {
        u = androidx.work.j.f("WorkerWrapper");
    }

    k(@NonNull c r2) {
        this.i = ListenableWorker.a.a();
        this.r = androidx.work.impl.utils.futures.a.s();
        this.s = null;
        this.a = r2.a;
        this.h = r2.d;
        this.k = r2.c;
        this.b = r2.g;
        this.c = r2.h;
        this.d = r2.i;
        this.g = r2.b;
        this.j = r2.e;
        WorkDatabase r3 = r2.f;
        this.l = r3;
        this.m = r3.L();
        this.n = this.l.D();
        this.o = this.l.M();
    }

    private String a(List<String> r5) {
        StringBuilder r0 = new StringBuilder("Work [ id=");
        r0.append(this.b);
        r0.append(", tags={ ");
        Iterator<String> r6 = r5.iterator();
        boolean r1 = true;
    L4:
        if (r6.hasNext() == false) goto L10;
        String r2 = r6.next();
        if (r1 == false) goto L8;
        r1 = false;
    L9:
        r0.append(r2);
        goto L4
    L8:
        r0.append(", ");
        goto L9
    L10:
        r0.append(" } ]");
        return r0.toString();
    }

    private void c(ListenableWorker.a r5) {
        if ((r5 instanceof ListenableWorker.a.c) == false) goto L9;
        androidx.work.j.c().d(u, String.format("Worker result SUCCESS for %s", new Object[]{this.q}), new Throwable[0]);
        if (this.f.d() == false) goto L7;
    L6:
        h();
        return;
    L7:
        m();
        return;
    L9:
        if ((r5 instanceof ListenableWorker.a.b) == false) goto L11;
        androidx.work.j.c().d(u, String.format("Worker result RETRY for %s", new Object[]{this.q}), new Throwable[0]);
        g();
        return;
    L11:
        androidx.work.j.c().d(u, String.format("Worker result FAILURE for %s", new Object[]{this.q}), new Throwable[0]);
        if (this.f.d() == true) goto L6;
        l();
    }

    private void e(String r6) {
        LinkedList r0 = new LinkedList();
        r0.add(r6);
    L4:
        if (r0.isEmpty() == true) goto L9;
        String r7 = (String) r0.remove();
        if (this.m.e(r7) == WorkInfo.State.CANCELLED) goto L8;
        this.m.a(WorkInfo.State.FAILED, new String[]{r7});
    L8:
        r0.addAll(this.n.b(r7));
        goto L4
    }

    private void g() {
        this.l.e();
        this.m.a(WorkInfo.State.ENQUEUED, new String[]{this.b});     // Catch: Throwable -> L6
        this.m.k(this.b, System.currentTimeMillis());     // Catch: Throwable -> L6
        this.m.p(this.b, -1);     // Catch: Throwable -> L6
        this.l.A();     // Catch: Throwable -> L6
        this.l.i();
        i(true);
        return;
    L6:
        th = move-exception;
        this.l.i();
        i(true);
        throw th;
    }

    private void h() {
        this.l.e();
        this.m.k(this.b, System.currentTimeMillis());     // Catch: Throwable -> L6
        this.m.a(WorkInfo.State.ENQUEUED, new String[]{this.b});     // Catch: Throwable -> L6
        this.m.j(this.b);     // Catch: Throwable -> L6
        this.m.p(this.b, -1);     // Catch: Throwable -> L6
        this.l.A();     // Catch: Throwable -> L6
        this.l.i();
        i(false);
        return;
    L6:
        th = move-exception;
        this.l.i();
        i(false);
        throw th;
    }

    private void i(boolean r6) {
        this.l.e();
    L18:
        th = move-exception;
        this.l.i();
        throw th;
    L4:
        if (this.l.L().i() == true) goto L6;
        androidx.work.impl.utils.f.a(this.a, RescheduleReceiver.class, false);     // Catch: Throwable -> L18
    L6:
        if (r6 == false) goto L9;
        this.m.a(WorkInfo.State.ENQUEUED, new String[]{this.b});     // Catch: Throwable -> L18
        this.m.p(this.b, -1);     // Catch: Throwable -> L18
    L9:
        if (this.f == null) goto L15;
        ListenableWorker r0 = this.g;     // Catch: Throwable -> L18
        if (r0 == null) goto L15;
        if (r0.isRunInForeground() == false) goto L15;
        this.k.a(this.b);     // Catch: Throwable -> L18
    L15:
        this.l.A();     // Catch: Throwable -> L18
        this.l.i();
        this.r.o(Boolean.valueOf(r6));
    }

    private void j() {
        WorkInfo.State r0 = this.m.e(this.b);
        if (r0 != WorkInfo.State.RUNNING) goto L5;
        androidx.work.j.c().a(u, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", new Object[]{this.b}), new Throwable[0]);
        i(true);
        return;
    L5:
        androidx.work.j.c().a(u, String.format("Status for %s is %s; not doing any work", new Object[]{this.b, r0}), new Throwable[0]);
        i(false);
    }

    private void k() {
        if (n() == false) goto L5;
        return;
    L5:
        this.l.e();
        p r0 = this.m.n(this.b);     // Catch: Throwable -> L59
        this.f = r0;     // Catch: Throwable -> L59
        if (r0 != null) goto L12;
        androidx.work.j.c().b(u, String.format("Didn't find WorkSpec for id %s", new Object[]{this.b}), new Throwable[0]);     // Catch: Throwable -> L59
        i(false);     // Catch: Throwable -> L59
        this.l.A();     // Catch: Throwable -> L59
        this.l.i();
        return;
    L12:
        if (r0.b == WorkInfo.State.ENQUEUED) goto L17;
        j();     // Catch: Throwable -> L59
        this.l.A();     // Catch: Throwable -> L59
        androidx.work.j.c().a(u, String.format("%s is not in ENQUEUED state. Nothing more to do.", new Object[]{this.f.c}), new Throwable[0]);     // Catch: Throwable -> L59
        this.l.i();
        return;
    L17:
        if (r0.d() == false) goto L19;
    L20:
        long r4 = System.currentTimeMillis();     // Catch: Throwable -> L59
        p r1 = this.f;     // Catch: Throwable -> L59
        if (r1.n != 0) goto L23;
        boolean r6 = true;
    L24:
        if (r6 == false) goto L26;
    L30:
        this.l.A();     // Catch: Throwable -> L59
        this.l.i();
        if (this.f.d() == false) goto L35;
        androidx.work.d r2 = this.f.e;
    L40:
        WorkerParameters r3 = new WorkerParameters(UUID.fromString(this.b), r2, this.p, this.d, this.f.k, this.j.e(), this.h, this.j.m(), new androidx.work.impl.utils.p(this.l, this.h), new o(this.l, this.k, this.h));
        if (this.g != null) goto L43;
        this.g = this.j.m().b(this.a, this.f.c, r3);
    L43:
        ListenableWorker r5 = this.g;
        if (r5 != null) goto L48;
        androidx.work.j.c().b(u, String.format("Could not create Worker %s", new Object[]{this.f.c}), new Throwable[0]);
        l();
        return;
    L48:
        if (r5.isUsed() == false) goto L51;
        androidx.work.j.c().b(u, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", new Object[]{this.f.c}), new Throwable[0]);
        l();
        return;
    L51:
        this.g.setUsed();
        if (o() == true) goto L54;
        j();
        return;
    L54:
        if (n() == false) goto L56;
        return;
    L56:
        androidx.work.impl.utils.futures.a r7 = androidx.work.impl.utils.futures.a.s();
        n r9 = new n(this.a, this.f, this.g, r3.b(), this.h);
        this.h.a().execute(r9);
        m<Void> r8 = r9.a();
        r8.addListener(new a(this, r8, r7), this.h.a());
        r7.addListener(new b(this, r7, this.q), this.h.getBackgroundExecutor());
        return;
    L35:
        androidx.work.h r10 = this.j.f().b(this.f.d);
        if (r10 != null) goto L39;
        androidx.work.j.c().b(u, String.format("Could not create Input Merger %s", new Object[]{this.f.d}), new Throwable[0]);
        l();
        return;
    L39:
        ArrayList r11 = new ArrayList();
        r11.add(this.f.e);
        r11.addAll(this.m.g(this.b));
        r2 = r10.b(r11);
        goto L40
    L26:
        if (r4 >= r1.a()) goto L30;
        androidx.work.j.c().a(u, String.format("Delaying execution for %s because it is being executed before schedule.", new Object[]{this.f.c}), new Throwable[0]);     // Catch: Throwable -> L59
        i(true);     // Catch: Throwable -> L59
        this.l.A();     // Catch: Throwable -> L59
        this.l.i();
        return;
    L23:
        r6 = false;
        goto L24
    L19:
        if (this.f.c() == false) goto L30;
    L59:
        th = move-exception;
        this.l.i();
        throw th;
    }

    private void m() {
        this.l.e();
        this.m.a(WorkInfo.State.SUCCEEDED, new String[]{this.b});     // Catch: Throwable -> L14
        this.m.s(this.b, ((ListenableWorker.a.c) this.i).e());     // Catch: Throwable -> L14
        long r1 = System.currentTimeMillis();     // Catch: Throwable -> L14
        Iterator<String> r4 = this.n.b(this.b).iterator();     // Catch: Throwable -> L14
    L5:
        if (r4.hasNext() == false) goto L11;
        String r5 = r4.next();     // Catch: Throwable -> L14
        if (this.m.e(r5) != WorkInfo.State.BLOCKED) goto L5;
        if (this.n.c(r5) == false) goto L5;
        androidx.work.j.c().d(u, String.format("Setting status to enqueued for %s", new Object[]{r5}), new Throwable[0]);     // Catch: Throwable -> L14
        this.m.a(WorkInfo.State.ENQUEUED, new String[]{r5});     // Catch: Throwable -> L14
        this.m.k(r5, r1);     // Catch: Throwable -> L14
        goto L5
    L11:
        this.l.A();     // Catch: Throwable -> L14
        this.l.i();
        i(false);
        return;
    L14:
        th = move-exception;
        this.l.i();
        i(false);
        throw th;
    }

    private boolean n() {
        if (this.t == false) goto L9;
        androidx.work.j.c().a(u, String.format("Work interrupted for %s", new Object[]{this.q}), new Throwable[0]);
        WorkInfo.State r0 = this.m.e(this.b);
        if (r0 != null) goto L7;
        i(false);
    L8:
        return true;
    L7:
        i(!r0.isFinished());
        goto L8
    L9:
        return false;
    }

    private boolean o() {
        this.l.e();
        boolean r2 = true;
        if (this.m.e(this.b) != WorkInfo.State.ENQUEUED) goto L6;
        this.m.a(WorkInfo.State.RUNNING, new String[]{this.b});     // Catch: Throwable -> L10
        this.m.u(this.b);     // Catch: Throwable -> L10
    L7:
        this.l.A();     // Catch: Throwable -> L10
        this.l.i();
        return r2;
    L6:
        r2 = false;
    L10:
        th = move-exception;
        this.l.i();
        throw th;
    }

    @NonNull
    public m<Boolean> b() {
        return this.r;
    }

    @RestrictTo
    public void d() {
        this.t = true;
        n();
        m<ListenableWorker.a> r1 = this.s;
        if (r1 == null) goto L5;
        boolean r2 = r1.isDone();
        this.s.cancel(true);
    L6:
        ListenableWorker r3 = this.g;
        if (r3 == null) goto L10;
        if (r2 == true) goto L10;
        r3.stop();
        return;
    L10:
        androidx.work.j.c().a(u, String.format("WorkSpec %s is already done. Not interrupting.", new Object[]{this.f}), new Throwable[0]);
        return;
    L5:
        r2 = false;
        goto L6
    }

    void f() {
        if (n() == true) goto L19;
        this.l.e();
        WorkInfo.State r0 = this.m.e(this.b);     // Catch: Throwable -> L16
        this.l.K().d(this.b);     // Catch: Throwable -> L16
        if (r0 != null) goto L9;
        i(false);     // Catch: Throwable -> L16
    L14:
        this.l.A();     // Catch: Throwable -> L16
        this.l.i();
        goto L19
    L9:
        if (r0 != WorkInfo.State.RUNNING) goto L12;
        c(this.i);     // Catch: Throwable -> L16
        goto L14
    L12:
        if (r0.isFinished() == true) goto L14;
        g();     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        this.l.i();
        throw th;
    L19:
        List<e> r1 = this.c;
        if (r1 == null) goto L30;
        Iterator<e> r2 = r1.iterator();
    L23:
        if (r2.hasNext() == false) goto L25;
        r2.next().d(this.b);
        goto L23
    L25:
        f.b(this.j, this.l, this.c);
        return;
    }

    @VisibleForTesting
    void l() {
        this.l.e();
        e(this.b);     // Catch: Throwable -> L6
        androidx.work.d r1 = ((ListenableWorker.a.C0096a) this.i).e();     // Catch: Throwable -> L6
        this.m.s(this.b, r1);     // Catch: Throwable -> L6
        this.l.A();     // Catch: Throwable -> L6
        this.l.i();
        i(false);
        return;
    L6:
        th = move-exception;
        this.l.i();
        i(false);
        throw th;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public void run() {
        List<String> r0 = this.o.a(this.b);
        this.p = r0;
        this.q = a(r0);
        k();
    }
}
