package com.apm.insight.g;

import android.content.Context;
import com.apm.insight.CrashType;
import com.apm.insight.l.i;
import com.apm.insight.l.o;
import com.apm.insight.l.r;
import com.apm.insight.l.v;
import com.apm.insight.runtime.a.f;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class d implements c {
    private Context a;

    public d(Context r1) {
        this.a = r1;
    }

    public static int a() {
        return 6;
    }

    static /* synthetic */ Context a(d r0) {
        return r0.a;
    }

    @Override // com.apm.insight.g.c
    public void a(final long r17, final Thread r19, final Throwable r20, final String r21, File r22, final String r23, final boolean r24) {
        final File r11 = new File(o.a(this.a), r21);
        a.a().a(r11.getName());
        r11.mkdirs();
        i.f(r11);
        final boolean r4 = v.c(r20);
        com.apm.insight.entity.a r1 = f.a().a(CrashType.JAVA, null, new AnonymousClass1(this, r20, r4, r17, r23, r24, r19, r21, r11), true);
        long r2 = System.currentTimeMillis() - r17;
        r1.a(CrashHianalyticsData.CRASH_TYPE, "normal");     // Catch: Throwable -> L5
        r1.b("crash_cost", String.valueOf(r2));     // Catch: Throwable -> L5
        r1.a("crash_cost", String.valueOf(r2 / 1000));     // Catch: Throwable -> L5
    L8:
        if (r.a(4) == false) goto L10;
        return;
    L10:
        r.a(2048);
        return;
    L5:
        th = move-exception;
        com.apm.insight.c.a().a("NPTH_CATCH", th);
        goto L8
    }

    @Override // com.apm.insight.g.c
    public boolean a(Throwable r1) {
        return true;
    }
}
