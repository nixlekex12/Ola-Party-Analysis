package com.yy.hiyo.linkmic.data.entity;

import com.yy.appbase.kvo.UserInfoKS;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class d {
    private final long a;
    private final long b;
    private final int c;
    private final boolean d;

    @Nullable
    private UserInfoKS e;

    @Nullable
    private List<Integer> f;

    public d(long r1, long r3, int r5, boolean r6, @Nullable UserInfoKS r7, @Nullable List<Integer> r8) {
        this.a = r1;
        this.b = r3;
        this.c = r5;
        this.d = r6;
        this.e = r7;
        this.f = r8;
    }

    public /* synthetic */ d(long r12, long r14, int r16, boolean r17, UserInfoKS r18, List r19, int r20, DefaultConstructorMarker r21) {
        if ((r20 & 16) == 0) goto L5;
        UserInfoKS r9 = null;
    L7:
        if ((r20 & 32) == 0) goto L9;
        List r10 = null;
    L10:
        this(r12, r14, r16, r17, r9, r10);
        return;
    L9:
        r10 = r19;
        goto L10
    L5:
        r9 = r18;
        goto L7
    }

    public final boolean a() {
        return this.d;
    }

    public final long b() {
        return this.a;
    }

    @Nullable
    public final List<Integer> c() {
        return this.f;
    }

    @Nullable
    public final UserInfoKS d() {
        return this.e;
    }

    public final void e(@Nullable List<Integer> r1) {
        this.f = r1;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof d) == true) goto L8;
        return false;
    L8:
        d r9 = (d) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r9.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r9.f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public final void f(@Nullable UserInfoKS r1) {
        this.e = r1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public int hashCode() {
        int r0 = ((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.b)) * 31) + this.c) * 31;
        boolean r1 = this.d;
        ?? r2 = r1;
        if (r1 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = (r0 + r2) * 31;
        UserInfoKS r4 = this.e;
        int r5 = 0;
        if (r4 != null) goto L8;
        int r6 = 0;
    L9:
        int r7 = (r3 + r6) * 31;
        List<Integer> r8 = this.f;
        if (r8 == null) goto L14;
        r5 = r8.hashCode();
    L14:
        return r7 + r5;
    L8:
        r6 = r4.hashCode();
        goto L9
    }

    @NotNull
    public String toString() {
        return "JoinMicOperation(joinUid=" + this.a + ", anchorUid=" + this.b + ", joinMicType=" + this.c + ", delete=" + this.d + ", userInfoKS=" + this.e + ", medalIds=" + this.f + ')';
    }
}
