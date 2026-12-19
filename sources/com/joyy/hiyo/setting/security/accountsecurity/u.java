package com.joyy.hiyo.setting.security.accountsecurity;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class u {

    @SerializedName("access_token")
    @NotNull
    private final String a;

    @SerializedName("open_id")
    @NotNull
    private final String b;

    @SerializedName("open_key")
    @NotNull
    private final String c;

    @SerializedName("open_source")
    private final int d;

    @SerializedName("open_name")
    @NotNull
    private final String e;

    @SerializedName("id_token")
    @NotNull
    private final String f;

    @SerializedName("ts")
    @NotNull
    private final String g;

    public u(@NotNull String r2, @NotNull String r3, @NotNull String r4, int r5, @NotNull String r6, @NotNull String r7) {
        Intrinsics.checkNotNullParameter(r2, "accessToken");
        Intrinsics.checkNotNullParameter(r3, "openId");
        Intrinsics.checkNotNullParameter(r4, "openKey");
        Intrinsics.checkNotNullParameter(r6, "openNickName");
        Intrinsics.checkNotNullParameter(r7, "idToken");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = d.a(r3);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof u) == true) goto L8;
        return false;
    L8:
        u r6 = (u) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (this.d == r6.d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r6.f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d) * 31) + this.e.hashCode()) * 31) + this.f.hashCode();
    }

    @NotNull
    public String toString() {
        return "ThirdPartyBindReq(accessToken=" + this.a + ", openId=" + this.b + ", openKey=" + this.c + ", openSource=" + this.d + ", openNickName=" + this.e + ", idToken=" + this.f + ')';
    }
}
