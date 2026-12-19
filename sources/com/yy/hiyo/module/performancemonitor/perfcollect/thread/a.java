package com.yy.hiyo.module.performancemonitor.perfcollect.thread;

import com.yy.appbase.unifyconfig.config.opt.thread.ThreadProxyConfig;
import com.yy.base.env.l;
import com.yy.base.taskexecutor.u;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements com.yy.base.taskexecutor.threadpool.a {

    @Nullable
    private volatile Class<?> a;

    public a() {
    }

    @Override // com.yy.base.taskexecutor.threadpool.a
    public boolean a(@Nullable String r5, @Nullable Runnable r6) {
        if (r6 != null) goto L6;
        return false;
    L6:
        if (ThreadProxyConfig.a.c().t() == true) goto L8;
        return false;
    L8:
        Class<?> r0 = r6.getClass();
        if (this.a == null) goto L15;
        if (Intrinsics.c(r0, this.a) == false) goto L18;
        l.F();
        u.y(r6);
        return true;
    L18:
        return false;
    L15:
        if (Intrinsics.c("com.google.android.gms.internal.ads.zzdex", r0.getName()) == false) goto L18;
        this.a = r0;
        l.F();
        u.y(r6);
        return true;
    }
}
