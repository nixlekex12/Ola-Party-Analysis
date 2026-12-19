package com.yy.hiyo.bbs.base.bean;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class f1 {

    @SerializedName("uid")
    private long a;

    @SerializedName(RemoteMessageConst.DATA)
    @NotNull
    private Map<String, ? extends Map<String, e1>> b;

    public f1(long r2, @NotNull Map<String, ? extends Map<String, e1>> r4) {
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.DATA);
        this.a = r2;
        this.b = r4;
    }

    @NotNull
    public final Map<String, Map<String, e1>> a() {
        return this.b;
    }

    public final long b() {
        return this.a;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof f1) == true) goto L8;
        return false;
    L8:
        f1 r9 = (f1) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "VisitLogs(uid=" + this.a + ", data=" + this.b + ')';
    }
}
