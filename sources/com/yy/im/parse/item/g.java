package com.yy.im.parse.item;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class g {

    @SerializedName("dev_id")
    @NotNull
    private String a;

    @SerializedName("dev_type")
    @NotNull
    private String b;

    @SerializedName("app")
    @NotNull
    private String c;

    @SerializedName("os")
    @NotNull
    private String d;

    @SerializedName("timestamp")
    private long e;

    @SerializedName("source")
    private int f;

    public g() {
        this(null, null, null, null, 0, 0, 63, null);
    }

    public g(@NotNull String r2, @NotNull String r3, @NotNull String r4, @NotNull String r5, long r6, int r8) {
        Intrinsics.checkNotNullParameter(r2, "devId");
        Intrinsics.checkNotNullParameter(r3, "devType");
        Intrinsics.checkNotNullParameter(r4, "app");
        Intrinsics.checkNotNullParameter(r5, "os");
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
        this.e = r6;
        this.f = r8;
    }

    public /* synthetic */ g(String r6, String r7, String r8, String r9, long r10, int r12, int r13, DefaultConstructorMarker r14) {
        String r0 = "";
        if ((r13 & 1) == 0) goto L5;
        String r15 = "";
    L7:
        if ((r13 & 2) == 0) goto L9;
        String r1 = "";
    L11:
        if ((r13 & 4) == 0) goto L13;
        String r2 = "";
    L15:
        if ((r13 & 8) != 0) goto L19;
        r0 = r9;
    L19:
        if ((r13 & 16) == 0) goto L21;
        r10 = 0;
    L21:
        long r3 = r10;
        if ((r13 & 32) == 0) goto L24;
        int r16 = 0;
    L25:
        this(r15, r1, r2, r0, r3, r16);
        return;
    L24:
        r16 = r12;
        goto L25
    L13:
        r2 = r8;
        goto L15
    L9:
        r1 = r7;
        goto L11
    L5:
        r15 = r6;
        goto L7
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final int b() {
        return this.f;
    }

    public final long c() {
        return this.e;
    }
}
