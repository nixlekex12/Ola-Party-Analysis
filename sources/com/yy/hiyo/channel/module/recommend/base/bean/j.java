package com.yy.hiyo.channel.module.recommend.base.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.friendbcst.PublishedItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class j extends n {
    private final long j;

    @NotNull
    private final List<PublishedItem> k;

    @NotNull
    private String l;

    public j(long r2, @NotNull List<PublishedItem> r4) {
        Intrinsics.checkNotNullParameter(r4, "publishedItems");
        this.j = r2;
        this.k = r4;
        this.l = "";
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    public long c() {
        return this.j;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof j) == true) goto L8;
        return false;
    L8:
        j r9 = (j) r8;
        if (this.j == r9.j) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.k, r9.k) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (androidx.privacysandbox.ads.adservices.adselection.b.a(this.j) * 31) + this.k.hashCode();
    }

    @NotNull
    public final List<PublishedItem> q() {
        return this.k;
    }

    @Override // com.yy.hiyo.channel.module.recommend.base.bean.n
    @NotNull
    public String toString() {
        return "FriendBroadcastGroup(id=" + c() + ", name='" + d() + "' pos=" + e() + ')';
    }
}
