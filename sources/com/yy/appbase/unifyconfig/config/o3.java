package com.yy.appbase.unifyconfig.config;

import com.google.gson.annotations.SerializedName;
import com.yy.appbase.kvo.UserInfoKS;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class o3 {

    @SerializedName("avatar")
    @NotNull
    private final String a;

    @SerializedName(UserInfoKS.kvo_scene)
    @NotNull
    private final String b;

    @SerializedName("shot_3d")
    @NotNull
    private final String c;

    public o3() {
        this(null, null, null, 7, null);
    }

    public o3(@NotNull String r2, @NotNull String r3, @NotNull String r4) {
        Intrinsics.checkNotNullParameter(r2, "avatar");
        Intrinsics.checkNotNullParameter(r3, UserInfoKS.kvo_scene);
        Intrinsics.checkNotNullParameter(r4, "shot3d");
        this.a = r2;
        this.b = r3;
        this.c = r4;
    }

    public /* synthetic */ o3(String r2, String r3, String r4, int r5, DefaultConstructorMarker r6) {
        if ((r5 & 1) == 0) goto L6;
        r2 = "";
    L6:
        if ((r5 & 2) == 0) goto L9;
        r3 = "";
    L9:
        if ((r5 & 4) == 0) goto L11;
        r4 = "";
    L11:
        this(r2, r3, r4);
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.b;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof o3) == true) goto L8;
        return false;
    L8:
        o3 r6 = (o3) r5;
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
        return "DressAvatarAndScene(avatar=" + this.a + ", scene=" + this.b + ", shot3d=" + this.c + ')';
    }
}
