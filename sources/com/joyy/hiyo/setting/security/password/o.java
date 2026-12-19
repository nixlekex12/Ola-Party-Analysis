package com.joyy.hiyo.setting.security.password;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class o {

    @SerializedName("password")
    @NotNull
    private final String a;

    public o(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "password");
        this.a = r2;
    }
}
