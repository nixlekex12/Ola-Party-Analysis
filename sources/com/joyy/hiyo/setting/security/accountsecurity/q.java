package com.joyy.hiyo.setting.security.accountsecurity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class q {

    @SerializedName("verify_code")
    @NotNull
    private final String a;

    @SerializedName("mobile")
    @NotNull
    private final String b;

    @SerializedName("country_code")
    @NotNull
    private final String c;

    @SerializedName("ts")
    @NotNull
    private final String d;

    public q(@NotNull String r9, @NotNull String r10, @NotNull String r11) {
        Intrinsics.checkNotNullParameter(r9, "verifyCode");
        Intrinsics.checkNotNullParameter(r10, "mobile");
        Intrinsics.checkNotNullParameter(r11, "countryCode");
        this.a = r9;
        this.b = r10;
        this.c = r11;
        String r12 = d.c(r10, r9, null, 0, 12, null);
        Intrinsics.checkNotNullExpressionValue(r12, "genMobileChangeReqTs(mobile, verifyCode)");
        this.d = r12;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof q) == true) goto L8;
        return false;
    L8:
        q r6 = (q) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L17;
        return false;
    L17:
        return true;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    @NotNull
    public String toString() {
        return "MobileChangeReq(verifyCode=" + this.a + ", mobile=" + this.b + ", countryCode=" + this.c + ')';
    }
}
