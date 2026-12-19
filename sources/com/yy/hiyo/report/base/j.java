package com.yy.hiyo.report.base;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class j {

    @SerializedName("session_id")
    @NotNull
    private String a;

    @SerializedName("tips")
    @Nullable
    private k b;

    public j() {
        this.a = "";
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @Nullable
    public final k b() {
        return this.b;
    }

    public final void c(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "<set-?>");
        this.a = r2;
    }

    public final void d(@Nullable k r1) {
        this.b = r1;
    }
}
