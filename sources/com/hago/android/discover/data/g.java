package com.hago.android.discover.data;

import com.yy.appbase.kvo.UserInfoKS;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements m {

    @NotNull
    private final String a;

    @NotNull
    private final UserInfoKS b;

    @NotNull
    private final List<k> c;

    @NotNull
    private final String d;

    @NotNull
    private final String f;
    private int g;

    public g(@NotNull String r2, @NotNull UserInfoKS r3, @NotNull List<k> r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r2, "medal");
        Intrinsics.checkNotNullParameter(r3, "user");
        Intrinsics.checkNotNullParameter(r4, "statuses");
        Intrinsics.checkNotNullParameter(r5, "pluginId");
        Intrinsics.checkNotNullParameter(r6, "cid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.f = r6;
    }

    @NotNull
    public final String a() {
        return this.f;
    }

    public final int b() {
        return this.g;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    @NotNull
    public final List<k> e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof g) == true) goto L8;
        return false;
    L8:
        g r6 = (g) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f, r6.f) == true) goto L23;
        return false;
    L23:
        return true;
    }

    @NotNull
    public final UserInfoKS f() {
        return this.b;
    }

    public final void g(int r1) {
        this.g = r1;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.f.hashCode();
    }

    @NotNull
    public String toString() {
        return "DiscoverPartyItem(medal=" + this.a + ", user=" + this.b + ", statuses=" + this.c + ", pluginId=" + this.d + ", cid=" + this.f + ')';
    }
}
