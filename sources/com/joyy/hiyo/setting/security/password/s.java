package com.joyy.hiyo.setting.security.password;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class s {

    @SerializedName("q_and_as")
    @NotNull
    private String a;

    @SerializedName("nonce")
    @NotNull
    private String b;

    public s(@NotNull String r2, @NotNull String r3) {
        Intrinsics.checkNotNullParameter(r2, "qAndAs");
        Intrinsics.checkNotNullParameter(r3, "nonce");
        this.a = r2;
        this.b = r3;
    }

    public /* synthetic */ s(String r1, String r2, int r3, DefaultConstructorMarker r4) {
        if ((r3 & 1) == 0) goto L6;
        r1 = "";
    L6:
        if ((r3 & 2) == 0) goto L8;
        r2 = String.valueOf(System.currentTimeMillis());
    L8:
        this(r1, r2);
    }
}
