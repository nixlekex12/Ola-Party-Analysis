package com.joyy.hiyo.setting.security.password;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class c {

    @SerializedName("password")
    @NotNull
    private String a;

    @SerializedName("nonce")
    @NotNull
    private String b;

    @SerializedName("security_token")
    @NotNull
    private String c;

    public c(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "password");
        Intrinsics.checkNotNullParameter(r3, "nonce");
        Intrinsics.checkNotNullParameter(r4, "securityToken");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ c(String r4, String r5, String r6, int r7, DefaultConstructorMarker r8) {
        if ((r7 & 1) == 0) goto L6;
        r4 = "";
    L6:
        if ((r7 & 2) == 0) goto L9;
        r5 = String.valueOf(System.currentTimeMillis());
    L9:
        if ((r7 & 4) == 0) goto L11;
        r6 = "";
    L11:
        this(r4, r5, r6);
    }
}
