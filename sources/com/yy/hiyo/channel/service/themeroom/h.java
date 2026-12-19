package com.yy.hiyo.channel.service.themeroom;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.themeroom.ThemeOpenTask;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class h {

    @NotNull
    private final String a;

    @NotNull
    private final ThemeOpenTask b;
    private final long c;

    public h(@NotNull String r2, @NotNull ThemeOpenTask r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        Intrinsics.checkNotNullParameter(r3, RemoteMessageConst.DATA);
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final ThemeOpenTask a() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof h) == true) goto L8;
        return false;
    L8:
        h r9 = (h) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c);
    }

    @NotNull
    public String toString() {
        return "OpenThemeActNotify(cid=" + this.a + ", data=" + this.b + ", timestamp=" + this.c + ')';
    }
}
