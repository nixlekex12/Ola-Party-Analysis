package com.duowan.hiyo.dress.base.dresspage;

import com.yy.hiyo.game.base.bean.GameInfo;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    @NotNull
    private final String a;

    @Nullable
    private GameInfo b;
    private boolean c;

    public a(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "sessionId");
        this.a = r2;
    }

    @Nullable
    public final GameInfo a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public final boolean c() {
        return this.c;
    }

    public final void d(@Nullable GameInfo r1) {
        this.b = r1;
    }

    public final void e(boolean r1) {
        this.c = r1;
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof a) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.a, ((a) r4).a) == true) goto L11;
        return false;
    L11:
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return "(sessionId='" + this.a + "')";
    }
}
