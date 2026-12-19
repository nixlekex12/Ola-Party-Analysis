package com.yy.hiyo.linkmic.base.bean;

import com.yy.appbase.media.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class b implements c {

    @NotNull
    private final String a;

    @Nullable
    private final Long b;

    @Nullable
    private final Long c;
    private final int d;

    @Nullable
    private Long e;

    public b(@NotNull String r2, @Nullable Long r3, @Nullable Long r4, int r5, @Nullable Long r6) {
        Intrinsics.checkNotNullParameter(r2, "cid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    @Override // com.yy.appbase.media.c
    @NotNull
    public String a() {
        return this.a;
    }

    @Override // com.yy.appbase.media.c
    public boolean b() {
        return true;
    }

    @Override // com.yy.appbase.media.c
    public boolean c() {
        return false;
    }

    @Override // com.yy.appbase.media.c
    @Nullable
    public Long d() {
        return this.c;
    }

    @Nullable
    public final Long e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    @NotNull
    public final String f() {
        return this.a;
    }

    @Nullable
    public final Long g() {
        return this.e;
    }

    @Nullable
    public final Long h() {
        return this.c;
    }

    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        Long r1 = this.b;
        int r2 = 0;
        if (r1 != null) goto L5;
        int r3 = 0;
    L6:
        int r4 = (r0 + r3) * 31;
        Long r5 = this.c;
        if (r5 != null) goto L9;
        int r6 = 0;
    L10:
        int r7 = (((r4 + r6) * 31) + this.d) * 31;
        Long r8 = this.e;
        if (r8 == null) goto L15;
        r2 = r8.hashCode();
    L15:
        return r7 + r2;
    L9:
        r6 = r5.hashCode();
        goto L10
    L5:
        r3 = r1.hashCode();
        goto L6
    }

    public final int i() {
        return this.d;
    }

    @NotNull
    public String toString() {
        return "UserLinkMicInfo(uid=" + this.b + ", cid='" + this.a + "', otherUid=" + this.c + ", mode=" + this.d + ')';
    }
}
