package com.yy.hiyo.channel.module.roomrecordpage.historyrecord.holder;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class e {

    @NotNull
    private final String a;

    @NotNull
    private final com.yy.hiyo.dyres.inner.d b;
    private final int c;

    @NotNull
    private String d;
    private int e;

    public e(@NotNull String r2, @NotNull com.yy.hiyo.dyres.inner.d r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "textColor");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.Notification.ICON);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = "";
        this.e = -1;
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    @NotNull
    public final com.yy.hiyo.dyres.inner.d b() {
        return this.b;
    }

    public final int c() {
        return this.e;
    }

    public final int d() {
        return this.c;
    }

    @NotNull
    public final String e() {
        return this.a;
    }

    public final void f(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.d = r2;
    }

    public final void g(int r1) {
        this.e = r1;
    }
}
