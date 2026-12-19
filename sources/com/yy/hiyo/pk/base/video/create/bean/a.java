package com.yy.hiyo.pk.base.video.create.bean;

import com.yy.appbase.media.c;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class a implements c {
    private final boolean a;

    @NotNull
    private final String b;
    private final long c;

    @NotNull
    private final String d;
    private final long e;

    @NotNull
    private final String f;

    @NotNull
    private final String g;
    private long h;

    public a(boolean r2, @NotNull String r3, long r4, @NotNull String r6, long r7, @NotNull String r9, @NotNull String r10) {
        Intrinsics.checkNotNullParameter(r3, "pkId");
        Intrinsics.checkNotNullParameter(r6, "cid");
        Intrinsics.checkNotNullParameter(r9, "otherSid");
        Intrinsics.checkNotNullParameter(r10, "triggerCid");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r6;
        this.e = r7;
        this.f = r9;
        this.g = r10;
    }

    @Override // com.yy.appbase.media.c
    @NotNull
    public String a() {
        return this.f;
    }

    @Override // com.yy.appbase.media.c
    public boolean b() {
        return false;
    }

    @Override // com.yy.appbase.media.c
    public boolean c() {
        return true;
    }

    @Override // com.yy.appbase.media.c
    @Nullable
    public Long d() {
        return Long.valueOf(this.e);
    }

    @NotNull
    public final String e() {
        return this.d;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof a) == true) goto L8;
        return false;
    L8:
        a r9 = (a) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r9.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r9.g) == true) goto L29;
        return false;
    L29:
        return true;
    }

    @NotNull
    public final String f() {
        return this.f;
    }

    public final long g() {
        return this.e;
    }

    @NotNull
    public final String h() {
        return this.b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    public int hashCode() {
        boolean r0 = this.a;
        ?? r1 = r0;
        if (r0 == false) goto L6;
        r1 = 1;
    L6:
        return (((((((((((r1 * 31) + this.b.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.c)) * 31) + this.d.hashCode()) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.e)) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
    }

    public final long i() {
        return this.h;
    }

    @NotNull
    public final String j() {
        return this.g;
    }

    public final long k() {
        return this.c;
    }

    public final void l(long r1) {
        this.h = r1;
    }

    @NotNull
    public String toString() {
        return "LinkMicInfo(isConnect='" + this.a + "', pkId='" + this.b + "', uid=" + this.c + ", cid='" + this.d + "', otherUid=" + this.e + ", otherSid='" + this.f + "', triggerCid='" + this.g + "')";
    }
}
