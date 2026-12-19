package androidx.work.impl.background.greedy;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.WorkInfo;
import androidx.work.impl.constraints.c;
import androidx.work.impl.constraints.d;
import androidx.work.impl.e;
import androidx.work.impl.j;
import androidx.work.impl.model.p;
import androidx.work.impl.utils.i;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class b implements e, c, androidx.work.impl.b {
    private static final String j = null;
    private final Context a;
    private final j b;
    private final d c;
    private final Set<p> d;
    private a f;
    private boolean g;
    private final Object h;
    Boolean i;

    static {
        j = androidx.work.j.f("GreedyScheduler");
    }

    public b(@NonNull Context r2, @NonNull androidx.work.a r3, @NonNull androidx.work.impl.utils.taskexecutor.a r4, @NonNull j r5) {
        this.d = new HashSet();
        this.a = r2;
        this.b = r5;
        this.c = new d(r2, r4, this);
        this.f = new a(this, r3.k());
        this.h = new Object();
    }

    private void g() {
        androidx.work.a r0 = this.b.i();
        this.i = Boolean.valueOf(i.b(this.a, r0));
    }

    private void h() {
        if (this.g == true) goto L6;
        this.b.m().d(this);
        this.g = true;
        return;
    }

    private void i(@NonNull String r8) {
        Object r0 = this.h;
        monitor-enter(r0);
        Iterator<p> r1 = this.d.iterator();     // Catch: Throwable -> L12
    L6:
        if (r1.hasNext() == false) goto L10;
        p r2 = r1.next();     // Catch: Throwable -> L12
        if (r2.a.equals(r8) == false) goto L6;
        androidx.work.j.c().a(j, String.format("Stopping tracking for %s", new Object[]{r8}), new Throwable[0]);     // Catch: Throwable -> L12
        this.d.remove(r2);     // Catch: Throwable -> L12
        this.c.d(this.d);     // Catch: Throwable -> L12
    L10:
        monitor-exit(r0);     // Catch: Throwable -> L12
        return;
    L12:
        th = move-exception;
        throw th;
    }

    @Override // androidx.work.impl.constraints.c
    public void a(@NonNull List<String> r7) {
        Iterator<String> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        String r0 = r8.next();
        androidx.work.j.c().a(j, String.format("Constraints not met: Cancelling work ID %s", new Object[]{r0}), new Throwable[0]);
        this.b.x(r0);
        goto L4
    }

    @Override // androidx.work.impl.e
    public boolean b() {
        return false;
    }

    @Override // androidx.work.impl.b
    public void c(@NonNull String r1, boolean r2) {
        i(r1);
    }

    @Override // androidx.work.impl.e
    public void d(@NonNull String r6) {
        if (this.i != null) goto L6;
        g();
    L6:
        if (this.i.booleanValue() == true) goto L9;
        androidx.work.j.c().d(j, "Ignoring schedule request in non-main process", new Throwable[0]);
        return;
    L9:
        h();
        androidx.work.j.c().a(j, String.format("Cancelling work ID %s", new Object[]{r6}), new Throwable[0]);
        a r0 = this.f;
        if (r0 == null) goto L12;
        r0.b(r6);
    L12:
        this.b.x(r6);
    }

    @Override // androidx.work.impl.e
    public void e(@NonNull p... r14) {
        if (this.i != null) goto L6;
        g();
    L6:
        if (this.i.booleanValue() == true) goto L9;
        androidx.work.j.c().d(j, "Ignoring schedule request in a secondary process", new Throwable[0]);
        return;
    L9:
        h();
        HashSet r0 = new HashSet();
        HashSet r2 = new HashSet();
        int r3 = r14.length;
        int r4 = 0;
    L11:
        if (r4 >= r3) goto L34;
        p r6 = r14[r4];
        long r7 = r6.a();
        long r9 = System.currentTimeMillis();
        if (r6.b != WorkInfo.State.ENQUEUED) goto L33;
        if (r9 >= r7) goto L20;
        a r5 = this.f;
        if (r5 == null) goto L33;
        r5.a(r6);
        goto L33
    L20:
        if (r6.b() == false) goto L32;
        int r8 = Build.VERSION.SDK_INT;
        if (r8 < 23) goto L27;
        if (r6.j.h() == false) goto L27;
        androidx.work.j.c().a(j, String.format("Ignoring WorkSpec %s, Requires device idle.", new Object[]{r6}), new Throwable[0]);
    L27:
        if (r8 >= 24) goto L29;
    L31:
        r0.add(r6);
        r2.add(r6.a);
        goto L33
    L29:
        if (r6.j.e() == false) goto L31;
        androidx.work.j.c().a(j, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", new Object[]{r6}), new Throwable[0]);
        goto L33
    L32:
        androidx.work.j.c().a(j, String.format("Starting work for %s", new Object[]{r6.a}), new Throwable[0]);
        this.b.u(r6.a);
    L33:
        r4 = r4 + 1;
        goto L11
    L34:
        Object r15 = this.h;
        monitor-enter(r15);
    L41:
        th = move-exception;
        throw th;
    L37:
        if (r0.isEmpty() == true) goto L39;
        androidx.work.j.c().a(j, String.format("Starting tracking for [%s]", new Object[]{TextUtils.join(",", r2)}), new Throwable[0]);     // Catch: Throwable -> L41
        this.d.addAll(r0);     // Catch: Throwable -> L41
        this.c.d(this.d);     // Catch: Throwable -> L41
    L39:
        monitor-exit(r15);     // Catch: Throwable -> L41
    }

    @Override // androidx.work.impl.constraints.c
    public void f(@NonNull List<String> r7) {
        Iterator<String> r8 = r7.iterator();
    L4:
        if (r8.hasNext() == false) goto L6;
        String r0 = r8.next();
        androidx.work.j.c().a(j, String.format("Constraints met: Scheduling work ID %s", new Object[]{r0}), new Throwable[0]);
        this.b.u(r0);
        goto L4
    }
}
