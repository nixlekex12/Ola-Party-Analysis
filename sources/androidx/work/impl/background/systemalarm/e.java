package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.impl.j;
import androidx.work.impl.utils.m;
import androidx.work.impl.utils.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class e implements androidx.work.impl.b {
    static final String l = null;
    final Context a;
    private final androidx.work.impl.utils.taskexecutor.a b;
    private final q c;
    private final androidx.work.impl.d d;
    private final j f;
    final androidx.work.impl.background.systemalarm.b g;
    private final Handler h;
    final List<Intent> i;
    Intent j;

    @Nullable
    private c k;

    class a implements Runnable {
        final /* synthetic */ e a;

        a(e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            List<Intent> r0 = this.a.i;
            monitor-enter(r0);
            e r1 = this.a;     // Catch: Throwable -> L19
            r1.j = r1.i.get(0);     // Catch: Throwable -> L19
            monitor-exit(r0);     // Catch: Throwable -> L19
            Intent r2 = this.a.j;
            if (r2 == null) goto L18;
            String r3 = r2.getAction();
            int r4 = this.a.j.getIntExtra("KEY_START_ID", 0);
            androidx.work.j r5 = androidx.work.j.c();
            String r6 = e.l;
            r5.a(r6, String.format("Processing command %s, %s", new Object[]{this.a.j, Integer.valueOf(r4)}), new Throwable[0]);
            PowerManager.WakeLock r7 = m.b(this.a.a, String.format("%s (%s)", new Object[]{r3, Integer.valueOf(r4)}));
            androidx.work.j.c().a(r6, String.format("Acquiring operation wake lock (%s) %s", new Object[]{r3, r7}), new Throwable[0]);     // Catch: Throwable -> L11
            r7.acquire();     // Catch: Throwable -> L11
            e r8 = this.a;     // Catch: Throwable -> L11
            r8.g.p(r8.j, r4, r8);     // Catch: Throwable -> L11
            androidx.work.j.c().a(r6, String.format("Releasing operation wake lock (%s) %s", new Object[]{r3, r7}), new Throwable[0]);
            r7.release();
            e r9 = this.a;
            d r10 = new d(r9);
        L14:
            r9.k(r10);
            return;
        L11:
            th = move-exception;
            androidx.work.j r11 = androidx.work.j.c();     // Catch: Throwable -> L15
            String r12 = e.l;     // Catch: Throwable -> L15
            r11.b(r12, "Unexpected error in onHandleIntent", new Throwable[]{th});     // Catch: Throwable -> L15
            androidx.work.j.c().a(r12, String.format("Releasing operation wake lock (%s) %s", new Object[]{r3, r7}), new Throwable[0]);
            r7.release();
            r9 = this.a;
            r10 = new d(r9);
        L15:
            th = move-exception;
            androidx.work.j.c().a(e.l, String.format("Releasing operation wake lock (%s) %s", new Object[]{r3, r7}), new Throwable[0]);
            r7.release();
            e r13 = this.a;
            r13.k(new d(r13));
            throw th;
        L18:
            return;
        L19:
            th = move-exception;
            throw th;
        }
    }

    static class b implements Runnable {
        private final e a;
        private final Intent b;
        private final int c;

        b(@NonNull e r1, @NonNull Intent r2, int r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a(this.b, this.c);
        }
    }

    interface c {
        void b();
    }

    static class d implements Runnable {
        private final e a;

        d(@NonNull e r1) {
            this.a = r1;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.d();
        }
    }

    static {
        l = androidx.work.j.f("SystemAlarmDispatcher");
    }

    e(@NonNull Context r2) {
        this(r2, null, null);
    }

    @VisibleForTesting
    e(@NonNull Context r3, @Nullable androidx.work.impl.d r4, @Nullable j r5) {
        Context r0 = r3.getApplicationContext();
        this.a = r0;
        this.g = new androidx.work.impl.background.systemalarm.b(r0);
        this.c = new q();
        if (r5 != null) goto L6;
        r5 = j.k(r3);
    L6:
        this.f = r5;
        if (r4 != null) goto L10;
        r4 = r5.m();
    L10:
        this.d = r4;
        this.b = r5.p();
        r4.d(this);
        this.i = new ArrayList();
        this.j = null;
        this.h = new Handler(Looper.getMainLooper());
    }

    private void b() {
        if (this.h.getLooper().getThread() != Thread.currentThread()) goto L6;
        return;
    L6:
        throw new IllegalStateException("Needs to be invoked on the main thread.");
    }

    @MainThread
    private boolean i(@NonNull String r4) {
        b();
        List<Intent> r0 = this.i;
        monitor-enter(r0);
        Iterator<Intent> r1 = this.i.iterator();     // Catch: Throwable -> L15
    L6:
        if (r1.hasNext() == false) goto L13;
        if (r4.equals(r1.next().getAction()) == false) goto L6;
        monitor-exit(r0);     // Catch: Throwable -> L15
        return true;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return false;
    L15:
        th = move-exception;
        throw th;
    }

    @MainThread
    private void l() {
        b();
        PowerManager.WakeLock r0 = m.b(this.a, "ProcessCommand");
        r0.acquire();     // Catch: Throwable -> L6
        this.f.p().b(new a(this));     // Catch: Throwable -> L6
        r0.release();
        return;
    L6:
        th = move-exception;
        r0.release();
        throw th;
    }

    @MainThread
    public boolean a(@NonNull Intent r8, int r9) {
        androidx.work.j r0 = androidx.work.j.c();
        String r1 = l;
        boolean r4 = false;
        r0.a(r1, String.format("Adding command %s (%s)", new Object[]{r8, Integer.valueOf(r9)}), new Throwable[0]);
        b();
        String r2 = r8.getAction();
        if (TextUtils.isEmpty(r2) == false) goto L7;
        androidx.work.j.c().h(r1, "Unknown command. Ignoring", new Throwable[0]);
        return false;
    L7:
        if ("ACTION_CONSTRAINTS_CHANGED".equals(r2) == true) goto L9;
    L11:
        r8.putExtra("KEY_START_ID", r9);
        List<Intent> r10 = this.i;
        monitor-enter(r10);
    L21:
        th = move-exception;
        throw th;
    L14:
        if (this.i.isEmpty() == true) goto L16;
        r4 = true;
    L16:
        this.i.add(r8);     // Catch: Throwable -> L21
        if (r4 == true) goto L19;
        l();     // Catch: Throwable -> L21
    L19:
        monitor-exit(r10);     // Catch: Throwable -> L21
        return true;
    L9:
        if (i("ACTION_CONSTRAINTS_CHANGED") == false) goto L11;
        return false;
    }

    @Override // androidx.work.impl.b
    public void c(@NonNull String r3, boolean r4) {
        k(new b(this, androidx.work.impl.background.systemalarm.b.d(this.a, r3, r4), 0));
    }

    @MainThread
    void d() {
        androidx.work.j r0 = androidx.work.j.c();
        String r1 = l;
        r0.a(r1, "Checking if commands are complete.", new Throwable[0]);
        b();
        List<Intent> r2 = this.i;
        monitor-enter(r2);
    L25:
        th = move-exception;
        throw th;
    L5:
        if (this.j == null) goto L11;
        androidx.work.j.c().a(r1, String.format("Removing command %s", new Object[]{this.j}), new Throwable[0]);     // Catch: Throwable -> L25
        if (this.i.remove(0).equals(this.j) == false) goto L10;
        this.j = null;     // Catch: Throwable -> L25
        goto L11
    L10:
        throw new IllegalStateException("Dequeue-d command is not the first.");     // Catch: Throwable -> L25
    L11:
        androidx.work.impl.utils.j r3 = this.b.getBackgroundExecutor();     // Catch: Throwable -> L25
        if (this.g.o() == true) goto L21;
        if (this.i.isEmpty() == false) goto L21;
        if (r3.a() == true) goto L21;
        androidx.work.j.c().a(r1, "No more commands & intents.", new Throwable[0]);     // Catch: Throwable -> L25
        c r4 = this.k;     // Catch: Throwable -> L25
        if (r4 == null) goto L23;
        r4.b();     // Catch: Throwable -> L25
    L23:
        monitor-exit(r2);     // Catch: Throwable -> L25
        return;
    L21:
        if (this.i.isEmpty() == true) goto L23;
        l();     // Catch: Throwable -> L25
        goto L23
    }

    androidx.work.impl.d e() {
        return this.d;
    }

    androidx.work.impl.utils.taskexecutor.a f() {
        return this.b;
    }

    j g() {
        return this.f;
    }

    q h() {
        return this.c;
    }

    void j() {
        androidx.work.j.c().a(l, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        this.d.i(this);
        this.c.a();
        this.k = null;
    }

    void k(@NonNull Runnable r2) {
        this.h.post(r2);
    }

    void m(@NonNull c r4) {
        if (this.k == null) goto L6;
        androidx.work.j.c().b(l, "A completion listener for SystemAlarmDispatcher already exists.", new Throwable[0]);
        return;
    L6:
        this.k = r4;
    }
}
