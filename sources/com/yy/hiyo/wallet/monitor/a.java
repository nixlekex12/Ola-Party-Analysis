package com.yy.hiyo.wallet.monitor;

import android.os.SystemClock;
import com.inmobi.commons.core.configs.CrashConfig;
import com.yy.base.taskexecutor.u;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class a implements Runnable {
    public String a;
    public int b;
    private Map<String, Object> c;
    private long d;
    private volatile int f;
    private b g;

    public a(String r1, int r2, b r3) {
        this.a = r1;
        this.b = r2;
        this.d = SystemClock.elapsedRealtime();
        this.g = r3;
        u.r(this, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
    }

    public int a() {
        return (int) Math.abs(SystemClock.elapsedRealtime() - this.d);
    }

    public int b(String r3) {
        Map<String, Object> r0 = this.c;
        if (r0 != null) goto L5;
        return 0;
    L5:
        Object r4 = r0.get(r3);
        if ((r4 instanceof Integer) == true) goto L8;
        return 0;
    L8:
        return ((Integer) r4).intValue();
    }

    public String c(String r3) {
        Map<String, Object> r0 = this.c;
        if (r0 != null) goto L5;
        return "";
    L5:
        Object r4 = r0.get(r3);
        if ((r4 instanceof String) == true) goto L8;
        return "";
    L8:
        return (String) r4;
    }

    public void d(String r2, Object r3) {
        if (this.c != null) goto L5;
        this.c = new HashMap();
    L5:
        this.c.put(r2, r3);
    }

    public void e() {
        u.Z(this);
        b r0 = this.g;
        if (r0 == null) goto L6;
        r0.b(this);
        return;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f++;
        b r0 = this.g;
        if (r0 == null) goto L6;
        r0.a(this);
    L6:
        if (this.f >= 1) goto L8;
        u.r(this, CrashConfig.DEFAULT_INCOMPLETE_LOG_THRESHOLD_INTERVAL);
        return;
    L8:
        e();
    }
}
