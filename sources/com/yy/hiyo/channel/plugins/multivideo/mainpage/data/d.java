package com.yy.hiyo.channel.plugins.multivideo.mainpage.data;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class d extends c {

    @NotNull
    private final String e;

    @NotNull
    private final String f;

    @NotNull
    private final List<String> g;
    private final long h;

    public d(@NotNull String r2, @NotNull String r3, @NotNull List<String> r4, long r5) {
        Intrinsics.checkNotNullParameter(r2, "mId");
        Intrinsics.checkNotNullParameter(r3, "mName");
        Intrinsics.checkNotNullParameter(r4, "mAvatarList");
        super(r2, r3, r4, r5);
        this.e = r2;
        this.f = r3;
        this.g = r4;
        this.h = r5;
    }

    @NotNull
    public final List<String> c() {
        return this.g;
    }

    @NotNull
    public final String d() {
        return this.f;
    }

    public final long e() {
        return this.h;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof d) == true) goto L8;
        return false;
    L8:
        d r9 = (d) r8;
        if (Intrinsics.c(this.e, r9.e) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f, r9.f) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.g, r9.g) == true) goto L18;
        return false;
    L18:
        if (this.h == r9.h) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.e.hashCode() * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.h);
    }

    @NotNull
    public String toString() {
        return "MultiVideoRoomLessData(mId=" + this.e + ", mName=" + this.f + ", mAvatarList=" + this.g + ", mPlayerNum=" + this.h + ')';
    }
}
