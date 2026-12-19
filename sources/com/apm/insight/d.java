package com.apm.insight;

import com.apm.insight.runtime.m;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class d {
    public d() {
        com.apm.insight.f.a.a();
    }

    public void a(String r3) {
        a(r3, "EnsureNotReachHere", null);
    }

    public void a(String r3, String r4, Map<String, String> r5) {
        if (i.i().isEnsureEnable() == true) goto L5;
        return;
    L5:
        com.apm.insight.f.b.a(Thread.currentThread().getStackTrace(), 5, r3, r4, r5);
    }

    public void a(String r1, Throwable r2) {
        m.a(r2, r1);
    }

    public void a(Throwable r2, String r3) {
        if (a(r2) == true) goto L5;
        return;
    L5:
        com.apm.insight.f.b.a(r2, r3, true);
    }

    public boolean a(Throwable r2) {
        if (i.i().isEnsureEnable() == true) goto L5;
    L7:
        return false;
    L5:
        if (com.apm.insight.l.j.a(r2) == true) goto L7;
        return true;
    }
}
