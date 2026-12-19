package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.impl.model.p;
import androidx.work.j;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class f implements androidx.work.impl.e {
    private static final String b = null;
    private final Context a;

    static {
        b = j.f("SystemAlarmScheduler");
    }

    public f(@NonNull Context r1) {
        this.a = r1.getApplicationContext();
    }

    private void a(@NonNull p r6) {
        j.c().a(b, String.format("Scheduling work with workSpecId %s", new Object[]{r6.a}), new Throwable[0]);
        this.a.startService(b.f(this.a, r6.a));
    }

    @Override // androidx.work.impl.e
    public boolean b() {
        return true;
    }

    @Override // androidx.work.impl.e
    public void d(@NonNull String r2) {
        Intent r3 = b.g(this.a, r2);
        this.a.startService(r3);
    }

    @Override // androidx.work.impl.e
    public void e(@NonNull p... r4) {
        int r0 = r4.length;
        int r1 = 0;
    L3:
        if (r1 >= r0) goto L5;
        a(r4[r1]);
        r1 = r1 + 1;
        goto L3
    }
}
