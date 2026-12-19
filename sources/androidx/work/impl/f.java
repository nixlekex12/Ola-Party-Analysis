package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.model.p;
import androidx.work.impl.model.q;
import com.inmobi.commons.core.configs.CrashConfig;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class f {
    private static final String a = null;

    static {
        a = androidx.work.j.f("Schedulers");
    }

    @NonNull
    static e a(@NonNull Context r4, @NonNull j r5) {
        if (Build.VERSION.SDK_INT < 23) goto L5;
        androidx.work.impl.background.systemjob.j r0 = new androidx.work.impl.background.systemjob.j(r4, r5);
        androidx.work.impl.utils.f.a(r4, SystemJobService.class, true);
        androidx.work.j.c().a(a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
        return r0;
    L5:
        e r1 = c(r4);
        if (r1 != null) goto L10;
        androidx.work.impl.background.systemalarm.f r2 = new androidx.work.impl.background.systemalarm.f(r4);
        androidx.work.impl.utils.f.a(r4, SystemAlarmService.class, true);
        androidx.work.j.c().a(a, "Created SystemAlarmScheduler", new Throwable[0]);
        return r2;
    L10:
        return r1;
    }

    public static void b(@NonNull androidx.work.a r6, @NonNull WorkDatabase r7, List<e> r8) {
        if (r8 != null) goto L4;
        return;
    L4:
        if (r8.size() == 0) goto L55;
        q r0 = r7.L();
        r7.e();
        List<p> r9 = r0.r(r6.h());     // Catch: Throwable -> L36
        List<p> r1 = r0.h(CrashConfig.DEFAULT_MAX_NO_OF_LINES);     // Catch: Throwable -> L36
        if (r9 != null) goto L10;
    L15:
        r7.A();     // Catch: Throwable -> L36
        r7.i();
        if (r9 != null) goto L19;
    L26:
        if (r1 != null) goto L28;
        return;
    L28:
        if (r1.size() <= 0) goto L53;
        p[] r10 = (p[]) r1.toArray(new p[r1.size()]);
        Iterator<e> r11 = r8.iterator();
    L31:
        if (r11.hasNext() == false) goto L54;
        e r12 = r11.next();
        if (r12.b() == true) goto L31;
        r12.e(r10);
        goto L31
    L54:
        return;
    L53:
        return;
    L19:
        if (r9.size() <= 0) goto L26;
        p[] r13 = (p[]) r9.toArray(new p[r9.size()]);
        Iterator<e> r14 = r8.iterator();
    L22:
        if (r14.hasNext() == false) goto L26;
        e r2 = r14.next();
        if (r2.b() == false) goto L22;
        r2.e(r13);
        goto L22
    L10:
        if (r9.size() <= 0) goto L15;
        long r3 = System.currentTimeMillis();     // Catch: Throwable -> L36
        Iterator<p> r4 = r9.iterator();     // Catch: Throwable -> L36
    L13:
        if (r4.hasNext() == false) goto L15;
        r0.p(r4.next().a, r3);     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        r7.i();
        throw th;
    }

    @Nullable
    private static e c(@NonNull Context r7) {
        e r8 = (e) Class.forName("androidx.work.impl.background.gcm.GcmScheduler").getConstructor(new Class[]{Context.class}).newInstance(new Object[]{r7});     // Catch: Throwable -> L5
        androidx.work.j.c().a(a, String.format("Created %s", new Object[]{"androidx.work.impl.background.gcm.GcmScheduler"}), new Throwable[0]);     // Catch: Throwable -> L5
        return r8;
    L5:
        th = move-exception;
        androidx.work.j.c().a(a, "Unable to create GCM Scheduler", new Throwable[]{th});
        return null;
    }
}
