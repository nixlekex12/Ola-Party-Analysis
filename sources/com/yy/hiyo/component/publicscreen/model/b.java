package com.yy.hiyo.component.publicscreen.model;

import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class b {
    private final long a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;
    private final int e;

    public b() {
        this(0, null, null, null, 0, 31, null);
    }

    public b(long r2, @NotNull String r4, @NotNull String r5, @NotNull String r6, int r7) {
        Intrinsics.checkNotNullParameter(r4, "text");
        Intrinsics.checkNotNullParameter(r5, "toastText");
        Intrinsics.checkNotNullParameter(r6, RemoteMessageConst.Notification.ICON);
        this.a = r2;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.e = r7;
    }

    public /* synthetic */ b(long r8, String r10, String r11, String r12, int r13, int r14, DefaultConstructorMarker r15) {
        if ((r14 & 1) == 0) goto L5;
        r8 = 0;
    L5:
        long r1 = r8;
        if ((r14 & 2) == 0) goto L8;
        String r3 = "";
    L10:
        if ((r14 & 4) == 0) goto L12;
        String r4 = "";
    L14:
        if ((r14 & 8) == 0) goto L16;
        String r5 = "";
    L18:
        if ((r14 & 16) == 0) goto L20;
        int r6 = -1;
    L21:
        this(r1, r3, r4, r5, r6);
        return;
    L20:
        r6 = r13;
        goto L21
    L16:
        r5 = r12;
        goto L18
    L12:
        r4 = r11;
        goto L14
    L8:
        r3 = r10;
        goto L10
    }

    @NotNull
    public final String a() {
        return this.d;
    }

    public final long b() {
        return this.a;
    }

    @NotNull
    public final String c() {
        return this.b;
    }

    public final int d() {
        return this.e;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof b) == true) goto L8;
        return false;
    L8:
        b r9 = (b) r8;
        if (this.a == r9.a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.b, r9.b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.c, r9.c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.d, r9.d) == true) goto L21;
        return false;
    L21:
        if (this.e == r9.e) goto L23;
        return false;
    L23:
        return true;
    }

    public int hashCode() {
        return (((((((androidx.privacysandbox.ads.adservices.adselection.b.a(this.a) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e;
    }

    @NotNull
    public String toString() {
        return "NewUserLabel(id=" + this.a + ", text=" + this.b + ", toastText=" + this.c + ", icon=" + this.d + ", textColor=" + this.e + ')';
    }
}
