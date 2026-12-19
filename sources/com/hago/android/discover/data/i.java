package com.hago.android.discover.data;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements m {

    @NotNull
    private final DiscoverRevenueType a;

    @NotNull
    private final List<String> b;

    @NotNull
    private final String c;

    public i(@NotNull DiscoverRevenueType r2, @NotNull List<String> r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "type");
        Intrinsics.checkNotNullParameter(r3, "avatars");
        Intrinsics.checkNotNullParameter(r4, "jumpUrl");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    @NotNull
    public final List<String> a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.c;
    }

    @NotNull
    public final DiscoverRevenueType c() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof i) == true) goto L8;
        return false;
    L8:
        i r6 = (i) r5;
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
        return "DiscoverRevenueItem(type=" + this.a + ", avatars=" + this.b + ", jumpUrl=" + this.c + ')';
    }
}
