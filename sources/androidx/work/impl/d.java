package androidx.work.impl;

import android.content.Context;
import android.os.PowerManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.core.content.ContextCompat;
import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.m;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class d implements b, androidx.work.impl.foreground.a {
    private static final String m = null;

    @Nullable
    private PowerManager.WakeLock a;
    private Context b;
    private androidx.work.a c;
    private androidx.work.impl.utils.taskexecutor.a d;
    private WorkDatabase f;
    private Map<String, k> g;
    private Map<String, k> h;
    private List<e> i;
    private Set<String> j;
    private final List<b> k;
    private final Object l;

    private static class a implements Runnable {

        @NonNull
        private b a;

        @NonNull
        private String b;

        @NonNull
        private m<Boolean> c;

        a(@NonNull b r1, @NonNull String r2, @NonNull m<Boolean> r3) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean r0 = this.c.get().booleanValue();     // Catch: Throwable -> L4
        L5:
            this.a.c(this.b, r0);
            return;
        L4:
            r0 = true;
            goto L5
        }
    }

    static {
        m = androidx.work.j.f("Processor");
    }

    public d(@NonNull Context r1, @NonNull androidx.work.a r2, @NonNull androidx.work.impl.utils.taskexecutor.a r3, @NonNull WorkDatabase r4, @NonNull List<e> r5) {
        this.b = r1;
        this.c = r2;
        this.d = r3;
        this.f = r4;
        this.h = new HashMap();
        this.g = new HashMap();
        this.i = r5;
        this.j = new HashSet();
        this.k = new ArrayList();
        this.a = null;
        this.l = new Object();
    }

    private static boolean e(@NonNull String r4, @Nullable k r5) {
        if (r5 == null) goto L6;
        r5.d();
        androidx.work.j.c().a(m, String.format("WorkerWrapper interrupted for %s", new Object[]{r4}), new Throwable[0]);
        return true;
    L6:
        androidx.work.j.c().a(m, String.format("WorkerWrapper could not be found for %s", new Object[]{r4}), new Throwable[0]);
        return false;
    }

    private void m() {
        Object r0 = this.l;
        monitor-enter(r0);
    L16:
        th = move-exception;
        throw th;
    L5:
        if ((!this.g.isEmpty()) == false) goto L21;
    L14:
        monitor-exit(r0);     // Catch: Throwable -> L16
        return;
    L21:
        this.b.startService(androidx.work.impl.foreground.b.e(this.b));     // Catch: Throwable -> L9
    L11:
        PowerManager.WakeLock r1 = this.a;     // Catch: Throwable -> L16
        if (r1 == null) goto L14;
        r1.release();     // Catch: Throwable -> L16
        this.a = null;     // Catch: Throwable -> L16
        goto L14
    L9:
        th = move-exception;
        androidx.work.j.c().b(m, "Unable to stop foreground service", new Throwable[]{th});     // Catch: Throwable -> L16
        goto L11
    }

    @Override // androidx.work.impl.foreground.a
    public void a(@NonNull String r3) {
        Object r0 = this.l;
        monitor-enter(r0);
        this.g.remove(r3);     // Catch: Throwable -> L7
        m();     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // androidx.work.impl.foreground.a
    public void b(@NonNull String r7, @NonNull androidx.work.e r8) {
        Object r0 = this.l;
        monitor-enter(r0);
        androidx.work.j.c().d(m, String.format("Moving WorkSpec (%s) to the foreground", new Object[]{r7}), new Throwable[0]);     // Catch: Throwable -> L12
        k r1 = this.h.remove(r7);     // Catch: Throwable -> L12
        if (r1 != null) goto L7;
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L7:
        if (this.a != null) goto L9;
        PowerManager.WakeLock r2 = androidx.work.impl.utils.m.b(this.b, "ProcessorForegroundLck");     // Catch: Throwable -> L12
        this.a = r2;     // Catch: Throwable -> L12
        r2.acquire();     // Catch: Throwable -> L12
    L9:
        this.g.put(r7, r1);     // Catch: Throwable -> L12
        ContextCompat.startForegroundService(this.b, androidx.work.impl.foreground.b.d(this.b, r7, r8));     // Catch: Throwable -> L12
    L12:
        th = move-exception;
        throw th;
    }

    @Override // androidx.work.impl.b
    public void c(@NonNull String r9, boolean r10) {
        Object r0 = this.l;
        monitor-enter(r0);
        this.h.remove(r9);     // Catch: Throwable -> L10
        androidx.work.j.c().a(m, String.format("%s %s executed; reschedule = %s", new Object[]{getClass().getSimpleName(), r9, Boolean.valueOf(r10)}), new Throwable[0]);     // Catch: Throwable -> L10
        Iterator<b> r1 = this.k.iterator();     // Catch: Throwable -> L10
    L6:
        if (r1.hasNext() == false) goto L8;
        r1.next().c(r9, r10);     // Catch: Throwable -> L10
        goto L6
    L8:
        monitor-exit(r0);     // Catch: Throwable -> L10
        return;
    L10:
        th = move-exception;
        throw th;
    }

    public void d(@NonNull b r3) {
        Object r0 = this.l;
        monitor-enter(r0);
        this.k.add(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean f(@NonNull String r3) {
        Object r0 = this.l;
        monitor-enter(r0);
        boolean r4 = this.j.contains(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean g(@NonNull String r3) {
        Object r0 = this.l;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (this.h.containsKey(r3) == false) goto L7;
    L10:
        boolean r4 = true;
    L11:
        monitor-exit(r0);     // Catch: Throwable -> L13
        return r4;
    L7:
        if (this.g.containsKey(r3) == true) goto L10;
        r4 = false;
        goto L11
    }

    public boolean h(@NonNull String r3) {
        Object r0 = this.l;
        monitor-enter(r0);
        boolean r4 = this.g.containsKey(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public void i(@NonNull b r3) {
        Object r0 = this.l;
        monitor-enter(r0);
        this.k.remove(r3);     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean j(@NonNull String r2) {
        return k(r2, null);
    }

    public boolean k(@NonNull String r12, @Nullable WorkerParameters.a r13) {
        Object r0 = this.l;
        monitor-enter(r0);
    L13:
        th = move-exception;
        throw th;
    L5:
        if (g(r12) == false) goto L9;
        androidx.work.j.c().a(m, String.format("Work %s is already enqueued for processing", new Object[]{r12}), new Throwable[0]);     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        return false;
    L9:
        k r14 = new k.c(this.b, this.c, this.d, this, this.f, r12).c(this.i).b(r13).a();     // Catch: Throwable -> L13
        m<Boolean> r1 = r14.b();     // Catch: Throwable -> L13
        r1.addListener(new a(this, r12, r1), this.d.a());     // Catch: Throwable -> L13
        this.h.put(r12, r14);     // Catch: Throwable -> L13
        monitor-exit(r0);     // Catch: Throwable -> L13
        this.d.getBackgroundExecutor().execute(r14);
        androidx.work.j.c().a(m, String.format("%s: processing %s", new Object[]{getClass().getSimpleName(), r12}), new Throwable[0]);
        return true;
    }

    public boolean l(@NonNull String r8) {
        Object r0 = this.l;
        monitor-enter(r0);
        boolean r4 = true;
        androidx.work.j.c().a(m, String.format("Processor cancelling %s", new Object[]{r8}), new Throwable[0]);     // Catch: Throwable -> L15
        this.j.add(r8);     // Catch: Throwable -> L15
        k r1 = this.g.remove(r8);     // Catch: Throwable -> L15
        if (r1 != null) goto L8;
        r4 = false;
    L8:
        if (r1 != null) goto L10;
        r1 = this.h.remove(r8);     // Catch: Throwable -> L15
    L10:
        boolean r9 = e(r8, r1);     // Catch: Throwable -> L15
        if (r4 == false) goto L13;
        m();     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return r9;
    L15:
        th = move-exception;
        throw th;
    }

    public boolean n(@NonNull String r7) {
        Object r0 = this.l;
        monitor-enter(r0);
        androidx.work.j.c().a(m, String.format("Processor stopping foreground work %s", new Object[]{r7}), new Throwable[0]);     // Catch: Throwable -> L7
        boolean r8 = e(r7, this.g.remove(r7));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r8;
    L7:
        th = move-exception;
        throw th;
    }

    public boolean o(@NonNull String r7) {
        Object r0 = this.l;
        monitor-enter(r0);
        androidx.work.j.c().a(m, String.format("Processor stopping background work %s", new Object[]{r7}), new Throwable[0]);     // Catch: Throwable -> L7
        boolean r8 = e(r7, this.h.remove(r7));     // Catch: Throwable -> L7
        monitor-exit(r0);     // Catch: Throwable -> L7
        return r8;
    L7:
        th = move-exception;
        throw th;
    }
}
