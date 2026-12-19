package com.yy.hiyo.component.publicscreen.msg;

import com.google.gson.annotations.SerializedName;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libjpegturbo.turbojpeg.TJ;

/* JADX INFO: loaded from: classes5.dex */
public final class a {

    @SerializedName("gid")
    @NotNull
    private String a;

    @SerializedName("action")
    private int b;

    @SerializedName("roomId")
    @NotNull
    private String c;

    @SerializedName("playload")
    @NotNull
    private String d;

    @SerializedName(RemoteMessageConst.Notification.ICON)
    @NotNull
    private String e;

    @SerializedName("title")
    @NotNull
    private String f;

    @SerializedName("desc")
    @NotNull
    private String g;

    @SerializedName("confirm")
    @NotNull
    private String h;

    public a() {
        this(null, 0, null, null, null, null, null, null, 255, null);
    }

    public a(@NotNull String r2, int r3, @NotNull String r4, @NotNull String r5, @NotNull String r6, @NotNull String r7, @NotNull String r8, @NotNull String r9) {
        Intrinsics.checkNotNullParameter(r2, "gid");
        Intrinsics.checkNotNullParameter(r4, "roomId");
        Intrinsics.checkNotNullParameter(r5, "payload");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.ICON);
        Intrinsics.checkNotNullParameter(r7, "title");
        Intrinsics.checkNotNullParameter(r8, "desc");
        Intrinsics.checkNotNullParameter(r9, "confirm");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
    }

    public /* synthetic */ a(String r10, int r11, String r12, String r13, String r14, String r15, String r16, String r17, int r18, DefaultConstructorMarker r19) {
        String r2 = "";
        if ((r18 & 1) == 0) goto L5;
        String r1 = "";
    L7:
        if ((r18 & 2) == 0) goto L9;
        int r3 = 0;
    L11:
        if ((r18 & 4) == 0) goto L13;
        String r4 = "";
    L15:
        if ((r18 & 8) == 0) goto L17;
        String r5 = "";
    L19:
        if ((r18 & 16) == 0) goto L21;
        String r6 = "";
    L23:
        if ((r18 & 32) == 0) goto L25;
        String r7 = "";
    L27:
        if ((r18 & 64) == 0) goto L29;
        String r8 = "";
    L31:
        if ((r18 & TJ.FLAG_FORCESSE3) != 0) goto L34;
        r2 = r17;
    L34:
        this(r1, r3, r4, r5, r6, r7, r8, r2);
        return;
    L29:
        r8 = r16;
        goto L31
    L25:
        r7 = r15;
        goto L27
    L21:
        r6 = r14;
        goto L23
    L17:
        r5 = r13;
        goto L19
    L13:
        r4 = r12;
        goto L15
    L9:
        r3 = r11;
        goto L11
    L5:
        r1 = r10;
        goto L7
    }

    public final int a() {
        return this.b;
    }

    @NotNull
    public final String b() {
        return this.h;
    }

    @NotNull
    public final String c() {
        return this.g;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    @NotNull
    public final String e() {
        return this.e;
    }

    public boolean equals(@Nullable Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof a) == true) goto L8;
        return false;
    L8:
        a r6 = (a) r5;
        if (Intrinsics.c(this.a, r6.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r6.b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r6.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r6.d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.e, r6.e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f, r6.f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.g, r6.g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.h, r6.h) == true) goto L32;
        return false;
    L32:
        return true;
    }

    @NotNull
    public final String f() {
        return this.d;
    }

    @NotNull
    public final String g() {
        return this.c;
    }

    @NotNull
    public final String h() {
        return this.f;
    }

    public int hashCode() {
        return (((((((((((((this.a.hashCode() * 31) + this.b) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode()) * 31) + this.h.hashCode();
    }

    @NotNull
    public String toString() {
        return "GameChannelContentData(gid=" + this.a + ", action=" + this.b + ", roomId=" + this.c + ", payload=" + this.d + ", icon=" + this.e + ", title=" + this.f + ", desc=" + this.g + ", confirm=" + this.h + ')';
    }
}
