package com.yy.hiyo.game.framework.module.common.comhandlers;

import com.yy.base.utils.DontProguardClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@DontProguardClass
public final class ReportResult {
    private final int code;

    public ReportResult(int r1) {
        this.code = r1;
    }

    public static /* synthetic */ ReportResult copy$default(ReportResult r0, int r1, int r2, Object r3) {
        if ((r2 & 1) == 0) goto L6;
        r1 = r0.code;
    L6:
        return r0.copy(r1);
    }

    public final int component1() {
        return this.code;
    }

    @NotNull
    public final ReportResult copy(int r2) {
        return new ReportResult(r2);
    }

    public boolean equals(@Nullable Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if ((r4 instanceof ReportResult) == true) goto L9;
        return false;
    L9:
        if (this.code == ((ReportResult) r4).code) goto L11;
        return false;
    L11:
        return true;
    }

    public final int getCode() {
        return this.code;
    }

    public int hashCode() {
        return this.code;
    }

    @NotNull
    public String toString() {
        return "ReportResult(code=" + this.code + ')';
    }
}
