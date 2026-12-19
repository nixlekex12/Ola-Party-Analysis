package com.yy.hiyo.bbs.bussiness.discovery.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class q {
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    public q(long r2, @NotNull String r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r5, "desc");
        this.a = r2;
        this.b = r4;
        this.c = r5;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public final long c() {
        return this.a;
    }
}
