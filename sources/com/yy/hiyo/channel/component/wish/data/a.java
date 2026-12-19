package com.yy.hiyo.channel.component.wish.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a {
    private final long a;

    @NotNull
    private final String b;
    private final long c;

    public a(long r2, @NotNull String r4, long r5) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.Notification.CONTENT);
        this.a = r2;
        this.b = r4;
        this.c = r5;
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    public final long b() {
        return this.c;
    }

    @NotNull
    public String toString() {
        return "{id " + this.a + ", content " + this.b + " ts " + this.c + '}';
    }
}
