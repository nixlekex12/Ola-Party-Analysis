package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class JumpGameExtendResponse {

    @NotNull
    private final String extend;

    public JumpGameExtendResponse(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "extend");
        this.extend = r2;
    }

    public static /* synthetic */ JumpGameExtendResponse copy$default(JumpGameExtendResponse r0, String r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.extend;
    L6:
        return r0.copy(r1);
    }

    @NotNull
    public final String component1() {
        return this.extend;
    }

    @NotNull
    public final JumpGameExtendResponse copy(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "extend");
        return new JumpGameExtendResponse(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof JumpGameExtendResponse) == true) goto L9;
        return false;
    L9:
        if (Intrinsics.c(this.extend, ((JumpGameExtendResponse) r4).extend) == true) goto L11;
        return false;
    L11:
        return true;
    }

    @NotNull
    public final String getExtend() {
        return this.extend;
    }

    public int hashCode() {
        return this.extend.hashCode();
    }

    @NotNull
    public String toString() {
        return "JumpGameExtendResponse(extend=" + this.extend + ')';
    }
}
