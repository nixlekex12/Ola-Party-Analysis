package com.joyy.hiyo.setting.security.accountsecurity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class w {

    @SerializedName("open_id")
    @NotNull
    private final String a;

    @SerializedName("open_key")
    @NotNull
    private final String b;

    @SerializedName("open_source")
    private final int c;

    @SerializedName("verify_code")
    @NotNull
    private final String d;

    @NotNull
    private final transient String e;

    @SerializedName("ts")
    @NotNull
    private final String f;

    public w(@NotNull String r9, @NotNull String r10, int r11, @NotNull String r12, @NotNull String r13) {
        Intrinsics.checkNotNullParameter(r9, "openId");
        Intrinsics.checkNotNullParameter(r10, "openKey");
        Intrinsics.checkNotNullParameter(r12, "verifyCode");
        Intrinsics.checkNotNullParameter(r13, "mobile");
        this.a = r9;
        this.b = r10;
        this.c = r11;
        this.d = r12;
        this.e = r13;
        String r14 = d.f(r13, r12, null, 0, 12, null);
        Intrinsics.checkNotNullExpressionValue(r14, "genThirdUnbindReqTs(mobile, verifyCode)");
        this.f = r14;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof w) == true) goto L8;
        return false;
    L8:
        w r6 = (w) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode()) * 31) + this.e.hashCode();
    }

    @NotNull
    public String toString() {
        return "ThirdPartyUnBindReq(openId=" + this.a + ", openKey=" + this.b + ", openSource=" + this.c + ", verifyCode=" + this.d + ", mobile=" + this.e + ')';
    }
}
