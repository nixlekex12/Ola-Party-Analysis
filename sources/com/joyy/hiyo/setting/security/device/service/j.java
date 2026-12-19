package com.joyy.hiyo.setting.security.device.service;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    @SerializedName("device_id")
    @NotNull
    private String a;

    @SerializedName("dev_type")
    @NotNull
    private String b;

    @SerializedName("enable")
    private boolean c;

    @SerializedName("nonce")
    @NotNull
    private String d;

    @SerializedName("token")
    @NotNull
    private String e;

    public j(@NotNull String r2, @NotNull String r3, boolean r4, @NotNull String r5, @NotNull String r6) {
        Intrinsics.checkNotNullParameter(r2, "deviceId");
        Intrinsics.checkNotNullParameter(r3, "deviceType");
        Intrinsics.checkNotNullParameter(r5, "nonce");
        Intrinsics.checkNotNullParameter(r6, "securityToken");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
    }

    public /* synthetic */ j(String r8, String r9, boolean r10, String r11, String r12, int r13, DefaultConstructorMarker r14) {
        if ((r13 & 2) == 0) goto L5;
        String r3 = "";
    L7:
        if ((r13 & 8) == 0) goto L9;
        r11 = String.valueOf(System.currentTimeMillis());
    L9:
        String r5 = r11;
        if ((r13 & 16) == 0) goto L12;
        String r6 = "";
    L13:
        this(r8, r3, r10, r5, r6);
        return;
    L12:
        r6 = r12;
        goto L13
    L5:
        r3 = r9;
        goto L7
    }
}
