package com.yy.hiyo.relation.base.fans;

import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class a {

    @NotNull
    private final UserInfoKS a;

    @NotNull
    private final Relation b;
    private final int c;
    private final boolean d;

    public a(@NotNull UserInfoKS r2, @NotNull Relation r3, int r4, boolean r5) {
        Intrinsics.checkNotNullParameter(r2, "user");
        Intrinsics.checkNotNullParameter(r3, "relation");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public final int a() {
        return this.c;
    }

    @NotNull
    public final UserInfoKS b() {
        return this.a;
    }

    public final boolean c() {
        return this.d;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L20;
        return false;
    L20:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6 */
    public int hashCode() {
        int r0 = ((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31;
        boolean r1 = this.d;
        ?? r2 = r1;
        if (r1 == false) goto L6;
        r2 = 1;
    L6:
        return r0 + r2;
    }

    @NotNull
    public String toString() {
        return "FanUserInfo(user=" + this.a + ", relation=" + this.b + ", path=" + this.c + ", isNewAdd=" + this.d + ')';
    }
}
