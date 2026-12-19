package com.yy.socialplatform.platform;

import android.os.Handler;
import android.os.HandlerThread;
import com.yy.base.taskexecutor.hook.f;
import kotlin.j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.k;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class AppOpenAdExecutor extends HandlerThread {

    @NotNull
    public static final AppOpenAdExecutor a = null;

    @NotNull
    private static final j b = null;

    static {
        AppOpenAdExecutor r0 = new AppOpenAdExecutor();
        a = r0;
        b = k.b(AppOpenAdExecutor$handler$2.INSTANCE);
        f.h(r0, "\u200bcom.yy.socialplatform.platform.AppOpenAdExecutor").start();
    }

    private AppOpenAdExecutor() {
        super(f.f("AppOpenAdExecutor", "\u200bcom.yy.socialplatform.platform.AppOpenAdExecutor"), -1);
    }

    public static /* synthetic */ void b(AppOpenAdExecutor r0, long r1, Runnable r3, int r4, Object r5) {
        if ((r4 & 1) == 0) goto L5;
        r1 = 0;
    L5:
        r0.a(r1, r3);
    }

    private final Handler c() {
        return (Handler) b.getValue();
    }

    public final void a(long r2, @NotNull Runnable r4) {
        Intrinsics.checkNotNullParameter(r4, "task");
        c().postDelayed(r4, r2);
    }
}
