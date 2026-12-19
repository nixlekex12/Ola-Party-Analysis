package com.apm.insight.i;

import android.content.Context;
import androidx.annotation.NonNull;
import com.apm.insight.CrashType;
import com.apm.insight.Npth;
import com.apm.insight.g.c;
import com.apm.insight.l.i;
import com.apm.insight.l.o;
import com.apm.insight.l.r;
import com.apm.insight.l.v;
import com.apm.insight.runtime.a.f;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class b implements c {
    private Context a;

    public b(@NonNull Context r1) {
        this.a = r1;
    }

    static /* synthetic */ Context a(b r0) {
        return r0.a;
    }

    private synchronized void b(final long r17, final Thread r19, final Throwable r20, final String r21, File r22, final String r23, final boolean r24) {
        monitor-enter(this);
        final File r11 = new File(o.a(this.a), r21);     // Catch: Throwable -> L23
        com.apm.insight.g.a.a().a(r11.getName());     // Catch: Throwable -> L23
        r11.mkdirs();     // Catch: Throwable -> L23
        i.f(r11);     // Catch: Throwable -> L23
        final boolean r4 = v.c(r20);     // Catch: Throwable -> L23
        com.apm.insight.entity.a r0 = f.a().a(CrashType.LAUNCH, null, new AnonymousClass1(this, r20, r4, r17, r23, r24, r19, r21, r11), true);     // Catch: Throwable -> L23
        long r1 = System.currentTimeMillis() - r17;
        r0.a(CrashHianalyticsData.CRASH_TYPE, "normal");     // Catch: Throwable -> L8
        r0.b("crash_cost", String.valueOf(r1));     // Catch: Throwable -> L8
        r0.a("crash_cost", String.valueOf(r1 / 1000));     // Catch: Throwable -> L8
    L11:
        if (r.a(4) == false) goto L15;
        monitor-exit(this);
        return;
    L15:
        if (Npth.isStopUpload() == true) goto L21;
        if (r.a(2048) == true) goto L21;
        monitor-exit(this);
        return;
    L21:
        monitor-exit(this);
        return;
    L8:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        throw th;
    }

    @Override // com.apm.insight.g.c
    public void a(long r1, Thread r3, Throwable r4, String r5, File r6, String r7, boolean r8) {
        b(r1, r3, r4, r5, r6, r7, r8);
    }

    @Override // com.apm.insight.g.c
    public boolean a(Throwable r1) {
        return true;
    }
}
