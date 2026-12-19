package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import androidx.work.impl.model.p;
import androidx.work.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class c {
    private static final String e = null;
    private final Context a;
    private final int b;
    private final e c;
    private final androidx.work.impl.constraints.d d;

    static {
        e = j.f("ConstraintsCmdHandler");
    }

    c(@NonNull Context r2, int r3, @NonNull e r4) {
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = new androidx.work.impl.constraints.d(r2, r4.f(), null);
    }

    @WorkerThread
    void a() {
        List<p> r0 = this.c.g().o().L().m();
        ConstraintProxy.a(this.a, r0);
        this.d.d(r0);
        ArrayList r1 = new ArrayList(r0.size());
        long r2 = System.currentTimeMillis();
        Iterator<p> r3 = r0.iterator();
    L4:
        if (r3.hasNext() == false) goto L12;
        p r4 = r3.next();
        String r5 = r4.a;
        if (r2 < r4.a()) goto L4;
        if (r4.b() == false) goto L11;
        if (this.d.c(r5) == false) goto L4;
    L11:
        r1.add(r4);
        goto L4
    L12:
        Iterator r6 = r1.iterator();
    L14:
        if (r6.hasNext() == false) goto L16;
        String r7 = ((p) r6.next()).a;
        Intent r8 = b.b(this.a, r7);
        j.c().a(e, String.format("Creating a delay_met command for workSpec with id (%s)", new Object[]{r7}), new Throwable[0]);
        e r9 = this.c;
        r9.k(new e.b(r9, r8, this.b));
        goto L14
    L16:
        this.d.e();
    }
}
