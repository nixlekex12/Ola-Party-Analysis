package com.yy.hiyo.wallet.prop.data.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yy.appbase.resource.file.ResPersistUtils;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private final String a;

    @NotNull
    private final ResPersistUtils.Dir b;

    public a(@NotNull String r2, @NotNull ResPersistUtils.Dir r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        Intrinsics.checkNotNullParameter(r3, "dir");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final ResPersistUtils.Dir a() {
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
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "InvisiblePropInfo(url=" + this.a + ", dir=" + this.b + ')';
    }
}
