package com.joyy.hiyo.setting.security.accountsecurity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class j {

    @SerializedName("verify_code")
    @NotNull
    private final String a;

    @SerializedName("mobile")
    @NotNull
    private final String b;

    @SerializedName("country_code")
    @NotNull
    private final String c;

    @SerializedName("bind_session_key")
    @NotNull
    private final String d;

    @SerializedName("ts")
    @NotNull
    private final String e;

    public j(@NotNull String r9, @NotNull String r10, @NotNull String r11, @NotNull String r12) {
        Intrinsics.checkNotNullParameter(r9, "verifyCode");
        Intrinsics.checkNotNullParameter(r10, "mobile");
        Intrinsics.checkNotNullParameter(r11, "countryCode");
        Intrinsics.checkNotNullParameter(r12, "bindSessionKey");
        this.a = r9;
        this.b = r10;
        this.c = r11;
        this.d = r12;
        String r13 = d.c(r10, r9, null, 0, 12, null);
        Intrinsics.checkNotNullExpressionValue(r13, "genMobileChangeReqTs(mobile, verifyCode)");
        this.e = r13;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof j) == true) goto L8;
        return false;
    L8:
        j r6 = (j) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "BindReq(verifyCode=" + this.a + ", mobile=" + this.b + ", countryCode=" + this.c + ", bindSessionKey=" + this.d + ')';
    }
}
