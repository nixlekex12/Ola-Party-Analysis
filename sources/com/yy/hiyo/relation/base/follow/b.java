package com.yy.hiyo.relation.base.follow;

import com.yy.appbase.data.relation.Relation;
import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class b {

    @NotNull
    private final UserInfoKS a;

    @NotNull
    private final Relation b;
    private final int c;

    public b(@NotNull UserInfoKS r2, @NotNull Relation r3, int r4) {
        Intrinsics.checkNotNullParameter(r2, "user");
        Intrinsics.checkNotNullParameter(r3, "relation");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public final int a() {
        return this.c;
    }

    @NotNull
    public final Relation b() {
        return this.b;
    }

    @NotNull
    public final UserInfoKS c() {
        return this.a;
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
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c;
    }

    @NotNull
    public String toString() {
        return "FollowUserInfo(user=" + this.a + ", relation=" + this.b + ", path=" + this.c + ')';
    }
}
