package com.yy.hiyo.report.base;

import com.yy.base.utils.DontProguardClass;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
@DontProguardClass
public final class ReportUuid {

    @NotNull
    private String[] uuids;

    public ReportUuid() {
        this.uuids = new String[0];
    }

    @NotNull
    public final String[] getUuids() {
        return this.uuids;
    }

    public final void setUuids(@NotNull String[] r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.uuids = r2;
    }
}
