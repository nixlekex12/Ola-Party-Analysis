package com.yy.hiyo.module.performancemonitor.perfcollect.generalmonitor;

import com.yy.base.monitor.c;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class a {

    /* JADX INFO: renamed from: com.yy.hiyo.module.performancemonitor.perfcollect.generalmonitor.a$a, reason: collision with other inner class name */
    class C2133a implements com.yy.base.monitor.b {
        C2133a() {
        }

        @Override // com.yy.base.monitor.b
        public void a(@NotNull com.yy.base.monitor.a r1, @NotNull String r2, int r3, int r4, int r5) {
            b.i(r1);
        }
    }

    public static void a() {
        b.g();
        c.a.d(new C2133a());
    }
}
