package com.yy.hiyo.gamelist.desktopredpoint;

import kotlin.jvm.internal.Intrinsics;
import net.ihago.act.api.returnusers.ActionInfo;
import net.ihago.act.api.returnusers.ActionType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public final class k {

    @NotNull
    private final ActionType a;

    @NotNull
    private final ActionInfo b;

    public k(@NotNull ActionType r2, @NotNull ActionInfo r3) {
        Intrinsics.checkNotNullParameter(r2, "action");
        Intrinsics.checkNotNullParameter(r3, "info");
        this.a = r2;
        this.b = r3;
    }

    @NotNull
    public final ActionType a() {
        return this.a;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof k) == true) goto L8;
        return false;
    L8:
        k r6 = (k) r5;
        if (this.a == r6.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    @NotNull
    public String toString() {
        return "ReflowUserInfo(action=" + this.a + ", info=" + this.b + ')';
    }
}
