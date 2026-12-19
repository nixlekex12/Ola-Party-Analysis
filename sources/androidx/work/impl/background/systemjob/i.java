package androidx.work.impl.background.systemjob;

import android.app.job.JobInfo;
import android.app.job.JobInfo$TriggerContentUri;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.v0;
import androidx.core.os.BuildCompat;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.impl.model.p;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@RestrictTo
class i {
    private static final String b = null;
    private final ComponentName a;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[NetworkType.values().length];
            a = r0;
            r0[NetworkType.NOT_REQUIRED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            a[NetworkType.CONNECTED.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            a[NetworkType.UNMETERED.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            a[NetworkType.NOT_ROAMING.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            a[NetworkType.METERED.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    static {
        b = androidx.work.j.f("SystemJobInfoConverter");
    }

    @VisibleForTesting
    i(@NonNull Context r3) {
        this.a = new ComponentName(r3.getApplicationContext(), SystemJobService.class);
    }

    @RequiresApi
    private static JobInfo$TriggerContentUri b(androidx.work.c.a r2) {
        boolean r0 = r2.b();
        return new JobInfo$TriggerContentUri(r2.a(), r0 ? 1 : 0);
    }

    static int c(NetworkType r5) {
        int r0 = a.a[r5.ordinal()];
        if (r0 != 1) goto L5;
        return 0;
    L5:
        if (r0 != 2) goto L7;
        return 1;
    L7:
        if (r0 != 3) goto L9;
        return 2;
    L9:
        if (r0 == 4) goto L17;
        if (r0 == 5) goto L14;
    L19:
        androidx.work.j.c().a(b, String.format("API version too low. Cannot convert network type value %s", new Object[]{r5}), new Throwable[0]);
        return 1;
    L14:
        if (Build.VERSION.SDK_INT < 26) goto L19;
        return 4;
    L17:
        if (Build.VERSION.SDK_INT < 24) goto L19;
        return 3;
    }

    static void d(@NonNull JobInfo.Builder r2, @NonNull NetworkType r3) {
        if (Build.VERSION.SDK_INT >= 30) goto L5;
    L7:
        r2.setRequiredNetworkType(c(r3));
        return;
    L5:
        if (r3 != NetworkType.TEMPORARILY_UNMETERED) goto L7;
        h.a(r2, new NetworkRequest.Builder().addCapability(25).build());
    }

    JobInfo a(p r10, int r11) {
        androidx.work.b r0 = r10.j;
        PersistableBundle r1 = new PersistableBundle();
        r1.putString("EXTRA_WORK_SPEC_ID", r10.a);
        v0.a(r1, "EXTRA_IS_PERIODIC", r10.d());
        JobInfo.Builder r12 = new JobInfo.Builder(r11, this.a).setRequiresCharging(r0.g()).setRequiresDeviceIdle(r0.h()).setExtras(r1);
        d(r12, r0.b());
        boolean r2 = false;
        if (r0.h() == false) goto L5;
    L9:
        long r4 = Math.max(r10.a() - System.currentTimeMillis(), 0);
        int r3 = Build.VERSION.SDK_INT;
        if (r3 > 28) goto L13;
    L11:
        r12.setMinimumLatency(r4);
    L19:
        if (r3 >= 24) goto L21;
    L27:
        r12.setPersisted(false);
        if (Build.VERSION.SDK_INT < 26) goto L31;
        e.a(r12, r0.f());
        f.a(r12, r0.i());
    L31:
        if (r10.k <= 0) goto L34;
        r2 = true;
    L34:
        if (BuildCompat.c() == false) goto L40;
        if (r10.q == false) goto L40;
        if (r2 == true) goto L40;
        g.a(r12, true);
    L40:
        return r12.build();
    L21:
        if (r0.e() == false) goto L27;
        Iterator<androidx.work.c.a> r5 = r0.a().b().iterator();
    L24:
        if (r5.hasNext() == false) goto L26;
        b.a(r12, b(r5.next()));
        goto L24
    L26:
        c.a(r12, r0.c());
        d.a(r12, r0.d());
        goto L27
    L13:
        if (r4 > 0) goto L11;
        if (r10.q == true) goto L19;
        androidx.work.impl.background.systemjob.a.a(r12, true);
        goto L19
    L5:
        if (r10.l != BackoffPolicy.LINEAR) goto L7;
        int r6 = 0;
    L8:
        r12.setBackoffCriteria(r10.m, r6);
        goto L9
    L7:
        r6 = 1;
        goto L8
    }
}
