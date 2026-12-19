package com.yy.hiyo.channel.base.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class w1 {
    private final int a;
    private final long b;

    @NotNull
    private final String c;

    public w1(int r2, long r3, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, RemoteMessageConst.MessageBody.MSG);
        this.a = r2;
        this.b = r3;
        this.c = r5;
    }

    public final long a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }
}
