package com.yy.hiyo.channel.plugins.party3d.level.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class a extends b {

    @NotNull
    private final String a;
    private final int b;

    public a(@NotNull String r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.ICON);
        super(null);
        this.a = r2;
        this.b = r3;
    }

    public final int a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b;
    }

    @NotNull
    public String toString() {
        return "CapacityPrize(icon=" + this.a + ", count=" + this.b + ')';
    }
}
