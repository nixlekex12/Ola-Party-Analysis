package com.yy.hiyo.linkmic.data.entity;

import com.yy.appbase.kvo.UserInfoKS;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class g {

    @NotNull
    private final UserInfoKS a;
    private final boolean b;

    @Nullable
    private List<Integer> c;

    public g(@NotNull UserInfoKS r2, boolean r3, @Nullable List<Integer> r4) {
        Intrinsics.checkNotNullParameter(r2, "user");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ g(UserInfoKS r1, boolean r2, List r3, int r4, DefaultConstructorMarker r5) {
        if ((r4 & 4) == 0) goto L5;
        r3 = null;
    L5:
        this(r1, r2, r3);
    }

    @Nullable
    public final List<Integer> a() {
        return this.c;
    }

    @NotNull
    public final UserInfoKS b() {
        return this.a;
    }

    public final boolean c() {
        return this.b;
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
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int hashCode() {
        int r0 = this.a.hashCode() * 31;
        boolean r1 = this.b;
        ?? r2 = r1;
        if (r1 == false) goto L5;
        r2 = 1;
    L5:
        int r3 = (r0 + r2) * 31;
        List<Integer> r4 = this.c;
        if (r4 != null) goto L8;
        int r5 = 0;
    L10:
        return r3 + r5;
    L8:
        r5 = r4.hashCode();
        goto L10
    }

    @NotNull
    public String toString() {
        return "OnlineOperation(user=" + this.a + ", isDelete=" + this.b + ", medalIds=" + this.c + ')';
    }
}
