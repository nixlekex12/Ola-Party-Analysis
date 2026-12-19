package com.hago.android.discover.data;

import com.yy.appbase.kvo.UserInfoKS;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    @NotNull
    private final DiscoverRankListType a;

    @NotNull
    private final List<UserInfoKS> b;

    @NotNull
    private final String c;

    /* JADX WARN: Multi-variable type inference failed */
    public h(@NotNull DiscoverRankListType r2, @NotNull List<? extends UserInfoKS> r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "users");
        Intrinsics.checkNotNullParameter(r4, "jumpUrl");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final String a() {
        return this.c;
    }

    @NotNull
    public final DiscoverRankListType b() {
        return this.a;
    }

    @NotNull
    public final List<UserInfoKS> c() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof h) == true) goto L8;
        return false;
    L8:
        h r6 = (h) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "DiscoverRankListItem(type=" + this.a + ", users=" + this.b + ", jumpUrl=" + this.c + ')';
    }
}
