package com.yy.hiyo.login.security.service;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class d {

    @SerializedName("password")
    @NotNull
    private final String a;

    public d(@NotNull String r2) {
        Intrinsics.checkNotNullParameter(r2, "password");
        this.a = r2;
    }
}
