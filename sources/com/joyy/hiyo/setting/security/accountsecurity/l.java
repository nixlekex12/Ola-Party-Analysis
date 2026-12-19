package com.joyy.hiyo.setting.security.accountsecurity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class l {

    @SerializedName("bind_session_key")
    @NotNull
    private final String a;

    @SerializedName("mobile")
    @NotNull
    private final String b;

    @SerializedName("country_code")
    @NotNull
    private final String c;

    public l(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "bindSessionKey");
        Intrinsics.checkNotNullParameter(r3, "mobile");
        Intrinsics.checkNotNullParameter(r4, "countryCode");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof l) == true) goto L8;
        return false;
    L8:
        l r6 = (l) r5;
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
        return "BindSendCodeReq(bindSessionKey=" + this.a + ", mobile=" + this.b + ", countryCode=" + this.c + ')';
    }
}
