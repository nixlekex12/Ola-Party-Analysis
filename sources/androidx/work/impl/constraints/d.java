package androidx.work.impl.constraints;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.impl.constraints.controllers.e;
import androidx.work.impl.constraints.controllers.f;
import androidx.work.impl.constraints.controllers.g;
import androidx.work.impl.constraints.controllers.h;
import androidx.work.impl.model.p;
import androidx.work.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class d implements androidx.work.impl.constraints.controllers.c.a {
    private static final String d = null;

    @Nullable
    private final c a;
    private final androidx.work.impl.constraints.controllers.c<?>[] b;
    private final Object c;

    static {
        d = j.f("WorkConstraintsTracker");
    }

    public d(@NonNull Context r3, @NonNull androidx.work.impl.utils.taskexecutor.a r4, @Nullable c r5) {
        Context r6 = r3.getApplicationContext();
        this.a = r5;
        this.b = new androidx.work.impl.constraints.controllers.c[]{new androidx.work.impl.constraints.controllers.a(r6, r4), new androidx.work.impl.constraints.controllers.b(r6, r4), new h(r6, r4), new androidx.work.impl.constraints.controllers.d(r6, r4), new g(r6, r4), new f(r6, r4), new e(r6, r4)};
        this.c = new Object();
    }

    @Override // androidx.work.impl.constraints.controllers.c.a
    public void a(@NonNull List<String> r9) {
        Object r0 = this.c;
        monitor-enter(r0);
        ArrayList r1 = new ArrayList();     // Catch: Throwable -> L15
        Iterator<String> r10 = r9.iterator();     // Catch: Throwable -> L15
    L6:
        if (r10.hasNext() == false) goto L10;
        String r2 = r10.next();     // Catch: Throwable -> L15
        if (c(r2) == false) goto L6;
        j.c().a(d, String.format("Constraints met for %s", new Object[]{r2}), new Throwable[0]);     // Catch: Throwable -> L15
        r1.add(r2);     // Catch: Throwable -> L15
        goto L6
    L10:
        c r11 = this.a;     // Catch: Throwable -> L15
        if (r11 == null) goto L13;
        r11.f(r1);     // Catch: Throwable -> L15
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    @Override // androidx.work.impl.constraints.controllers.c.a
    public void b(@NonNull List<String> r3) {
        Object r0 = this.c;
        monitor-enter(r0);
        c r1 = this.a;     // Catch: Throwable -> L9
        if (r1 == null) goto L7;
        r1.a(r3);     // Catch: Throwable -> L9
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }

    public boolean c(@NonNull String r9) {
        Object r0 = this.c;
        monitor-enter(r0);
        androidx.work.impl.constraints.controllers.c<?>[] r1 = this.b;     // Catch: Throwable -> L15
        int r2 = r1.length;     // Catch: Throwable -> L15
        int r4 = 0;
    L6:
        if (r4 >= r2) goto L13;
        androidx.work.impl.constraints.controllers.c<?> r6 = r1[r4];     // Catch: Throwable -> L15
        if (r6.d(r9) == true) goto L9;
        r4 = r4 + 1;     // Catch: Throwable -> L15
        goto L6
    L9:
        j.c().a(d, String.format("Work %s constrained by %s", new Object[]{r9, r6.getClass().getSimpleName()}), new Throwable[0]);     // Catch: Throwable -> L15
        monitor-exit(r0);     // Catch: Throwable -> L15
        return false;
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return true;
    L15:
        th = move-exception;
        throw th;
    }

    public void d(@NonNull Iterable<p> r8) {
        Object r0 = this.c;
        monitor-enter(r0);
        androidx.work.impl.constraints.controllers.c<?>[] r1 = this.b;     // Catch: Throwable -> L15
        int r2 = r1.length;     // Catch: Throwable -> L15
        int r3 = 0;
        int r4 = 0;
    L5:
        if (r4 >= r2) goto L7;
        r1[r4].g(null);     // Catch: Throwable -> L15
        r4 = r4 + 1;     // Catch: Throwable -> L15
        goto L5
    L7:
        androidx.work.impl.constraints.controllers.c<?>[] r5 = this.b;     // Catch: Throwable -> L15
        int r6 = r5.length;     // Catch: Throwable -> L15
        int r7 = 0;
    L8:
        if (r7 >= r6) goto L10;
        r5[r7].e(r8);     // Catch: Throwable -> L15
        r7 = r7 + 1;     // Catch: Throwable -> L15
        goto L8
    L10:
        androidx.work.impl.constraints.controllers.c<?>[] r9 = this.b;     // Catch: Throwable -> L15
        int r10 = r9.length;     // Catch: Throwable -> L15
    L11:
        if (r3 >= r10) goto L13;
        r9[r3].g(this);     // Catch: Throwable -> L15
        r3 = r3 + 1;     // Catch: Throwable -> L15
        goto L11
    L13:
        monitor-exit(r0);     // Catch: Throwable -> L15
        return;
    L15:
        th = move-exception;
        throw th;
    }

    public void e() {
        Object r0 = this.c;
        monitor-enter(r0);
        androidx.work.impl.constraints.controllers.c<?>[] r1 = this.b;     // Catch: Throwable -> L9
        int r2 = r1.length;     // Catch: Throwable -> L9
        int r3 = 0;
    L5:
        if (r3 >= r2) goto L7;
        r1[r3].f();     // Catch: Throwable -> L9
        r3 = r3 + 1;     // Catch: Throwable -> L9
        goto L5
    L7:
        monitor-exit(r0);     // Catch: Throwable -> L9
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
