package com.yy.hiyo.channel.module.recommend.friendbroadcast.data;

import com.huawei.hms.push.constant.RemoteMessageConst;
import common.Page;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import net.ihago.channel.srv.friendbcst.PublishedItem;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class c {

    @NotNull
    private final List<PublishedItem> a;

    @NotNull
    private final Page b;

    public c(@NotNull List<PublishedItem> r2, @NotNull Page r3) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.DATA);
        Intrinsics.checkNotNullParameter(r3, "page");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final List<PublishedItem> a() {
        return this.a;
    }

    @NotNull
    public final Page b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof c) == true) goto L8;
        return false;
    L8:
        c r6 = (c) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "PublishedItemPageData(data=" + this.a + ", page=" + this.b + ')';
    }
}
