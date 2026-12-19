package com.yy.appbase.common;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class o implements Runnable {

    @NotNull
    private final String a;

    @NotNull
    private final Runnable b;

    public o(@NotNull String r2, @NotNull Runnable r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.TAG);
        Intrinsics.checkNotNullParameter(r3, "action");
        this.a = r2;
        this.b = r3;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.run();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        com.yy.base.logger.m.e(this.a, e);
    }
}
