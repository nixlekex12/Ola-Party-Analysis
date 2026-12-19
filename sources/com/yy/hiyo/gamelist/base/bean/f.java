package com.yy.hiyo.gamelist.base.bean;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class f {

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @Nullable
    private final GameExtraInfo d;
    private final long e;

    public f() {
        this(null, null, null, null, 0, 31, null);
    }

    public f(@NotNull String r2, @NotNull String r3, @NotNull String r4, @Nullable GameExtraInfo r5, long r6) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.FROM);
        Intrinsics.checkNotNullParameter(r3, "entranceId");
        Intrinsics.checkNotNullParameter(r4, "scrollToGid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    public /* synthetic */ f(String r4, String r5, String r6, GameExtraInfo r7, long r8, int r10, DefaultConstructorMarker r11) {
        String r0 = "";
        if ((r10 & 1) == 0) goto L5;
        String r12 = "";
    L7:
        if ((r10 & 2) == 0) goto L9;
        String r1 = "";
    L11:
        if ((r10 & 4) != 0) goto L15;
        r0 = r6;
    L15:
        if ((r10 & 8) == 0) goto L17;
        r7 = null;
    L17:
        GameExtraInfo r2 = r7;
        if ((r10 & 16) == 0) goto L20;
        r8 = 0;
    L20:
        String r9 = r12;
        String r13 = r1;
        String r14 = r0;
        this(r9, r13, r14, r2, r8);
        return;
    L9:
        r1 = r5;
        goto L11
    L5:
        r12 = r4;
        goto L7
    }

    @NotNull
    public final String a() {
        return this.b;
    }

    @Nullable
    public final GameExtraInfo b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    public final long d() {
        return this.e;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof f) == true) goto L8;
        return false;
    L8:
        f r9 = (f) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        int r0 = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31;
        GameExtraInfo r1 = this.d;
        if (r1 != null) goto L5;
        int r2 = 0;
    L7:
        return ((r0 + r2) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e);
    L5:
        r2 = r1.hashCode();
        goto L7
    }

    @NotNull
    public String toString() {
        return "TagGamePageParam(from=" + this.a + ", entranceId=" + this.b + ", scrollToGid=" + this.c + ", ext=" + this.d + ", moduleId=" + this.e + ')';
    }
}
