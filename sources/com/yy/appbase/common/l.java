package com.yy.appbase.common;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class l<T> extends m<T> {
    private final long b;

    @NotNull
    private final String c;

    public l(long r2, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.MSG);
        super(null);
        this.b = r2;
        this.c = r4;
    }

    public final long a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public String toString() {
        return "RequestFailure(code=" + this.b + ", msg='" + this.c + "')";
    }
}
