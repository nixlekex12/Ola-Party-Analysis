package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.g;
import androidx.work.impl.model.h;
import androidx.work.j;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
class a {
    private static final String a = null;

    static {
        a = j.f("Alarms");
    }

    public static void a(@NonNull Context r4, @NonNull androidx.work.impl.j r5, @NonNull String r6) {
        h r7 = r5.o().I();
        g r0 = r7.b(r6);
        if (r0 == null) goto L6;
        b(r4, r6, r0.b);
        j.c().a(a, String.format("Removing SystemIdInfo for workSpecId (%s)", new Object[]{r6}), new Throwable[0]);
        r7.d(r6);
        return;
    }

    private static void b(@NonNull Context r5, @NonNull String r6, int r7) {
        AlarmManager r0 = (AlarmManager) r5.getSystemService("alarm");
        Intent r1 = b.b(r5, r6);
        if (Build.VERSION.SDK_INT < 23) goto L5;
        int r2 = 603979776;
    L6:
        PendingIntent r8 = PendingIntent.getService(r5, r7, r1, r2);
        if (r8 == null) goto L11;
        if (r0 == null) goto L12;
        j.c().a(a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", new Object[]{r6, Integer.valueOf(r7)}), new Throwable[0]);
        r0.cancel(r8);
        return;
    L12:
        return;
    L11:
        return;
    L5:
        r2 = 536870912;
        goto L6
    }

    public static void c(@NonNull Context r2, @NonNull androidx.work.impl.j r3, @NonNull String r4, long r5) {
        WorkDatabase r6 = r3.o();
        h r0 = r6.I();
        g r1 = r0.b(r4);
        if (r1 == null) goto L5;
        b(r2, r4, r1.b);
        int r7 = r1.b;
    L6:
        d(r2, r4, r7, r5);
        return;
    L5:
        r7 = new androidx.work.impl.utils.e(r6).b();
        r0.a(new g(r4, r7));
        goto L6
    }

    private static void d(@NonNull Context r3, @NonNull String r4, int r5, long r6) {
        AlarmManager r0 = (AlarmManager) r3.getSystemService("alarm");
        if (Build.VERSION.SDK_INT < 23) goto L5;
        int r1 = 201326592;
    L6:
        PendingIntent r7 = PendingIntent.getService(r3, r5, b.b(r3, r4), r1);
        if (r0 == null) goto L10;
        r0.setExact(0, r6, r7);
        return;
    L10:
        return;
    L5:
        r1 = 134217728;
        goto L6
    }
}
