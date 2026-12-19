package com.yy.base.taskexecutor.threadpool;

import com.yy.base.taskexecutor.hook.ThreadHookHelper;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class k {

    @NotNull
    public static final k a = null;

    static {
        a = new k();
    }

    private k() {
    }

    @JvmStatic
    public static final void a(@Nullable String r3, @NotNull Function0<Unit> r4, @NotNull Function0<Unit> r5) {
        Intrinsics.checkNotNullParameter(r4, "start");
        Intrinsics.checkNotNullParameter(r5, "recover");
        if (ThreadHookHelper.r() == true) goto L15;
        r4.invoke();
        return;
    L15:
        r4.invoke();     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        com.yy.base.a.c("ThreadStartRecover", "coverStart " + r3, new Object[]{th});
        com.yy.base.taskexecutor.monitor.a r0 = ThreadPoolManager.m().q();
        if (r0 == null) goto L12;
        if (r3 != null) goto L11;
        r3 = "";
    L11:
        r0.b(r3, th);
    L12:
        r5.invoke();
    }
}
