package com.yy.hiyo.tools.revenue.point;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
@Keep
public final class PkPoint {

    @NotNull
    private final PkPointStatus status;

    public PkPoint(@NotNull PkPointStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "status");
        this.status = r2;
    }

    public static /* synthetic */ PkPoint copy$default(PkPoint r0, PkPointStatus r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.status;
    L6:
        return r0.copy(r1);
    }

    @NotNull
    public final PkPointStatus component1() {
        return this.status;
    }

    @NotNull
    public final PkPoint copy(@NotNull PkPointStatus r2) {
        Intrinsics.checkNotNullParameter(r2, "status");
        return new PkPoint(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof PkPoint) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.status, ((PkPoint) r4).status) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @NotNull
    public final PkPointStatus getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.status.hashCode();
    }

    @NotNull
    public String toString() {
        return "PkPoint(status=" + this.status + ')';
    }
}
