package com.yy.hiyo.gamelist.home.adapter.module.partygame.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import common.Page;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.room.api.rrec.RoomTabItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    @NotNull
    private final List<RoomTabItem> a;

    @NotNull
    private final Page b;
    private final long c;

    public d(@NotNull List<RoomTabItem> r2, @NotNull Page r3, long r4) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "page");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final List<RoomTabItem> a() {
        return this.a;
    }

    public final long b() {
        return this.c;
    }

    @NotNull
    public final Page c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof d) == true) goto L8;
        return false;
    L8:
        d r9 = (d) r8;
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
        return "RoomTabItemPageData(data=" + this.a + ", page=" + this.b + ", interval=" + this.c + ')';
    }
}
