package com.yy.hiyo.channel.cbase.publicscreen.msg;

import com.google.gson.annotations.SerializedName;
import com.yy.base.utils.p1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @SerializedName("gid")
    @NotNull
    private String a;

    @SerializedName("roomid")
    @NotNull
    private String b;

    @SerializedName("model")
    private int c;

    @SerializedName("playload")
    @NotNull
    private String d;

    public e() {
        this(null, null, 0, null, 15, null);
    }

    public e(@NotNull String r2, @NotNull String r3, int r4, @NotNull String r5) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r3, "roomId");
        Intrinsics.checkNotNullParameter(r5, "payload");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    public /* synthetic */ e(String r2, String r3, int r4, String r5, int r6, DefaultConstructorMarker r7) {
        if ((r6 & 1) == 0) goto L6;
        r2 = "";
    L6:
        if ((r6 & 2) == 0) goto L9;
        r3 = "";
    L9:
        if ((r6 & 4) == 0) goto L12;
        r4 = 0;
    L12:
        if ((r6 & 8) == 0) goto L14;
        r5 = "";
    L14:
        this(r2, r3, r4, r5);
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.d;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final boolean d() {
        return p1.G(this.a);
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof e) == true) goto L8;
        return false;
    L8:
        e r6 = (e) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r6.b) == true) goto L15;
        return false;
    L15:
        if (this.c == r6.c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c) * 31) + this.d.hashCode();
    }

    @NotNull
    public String toString() {
        return "IndieInviteData(gid=" + this.a + ", roomId=" + this.b + ", model=" + this.c + ", payload=" + this.d + ')';
    }
}
