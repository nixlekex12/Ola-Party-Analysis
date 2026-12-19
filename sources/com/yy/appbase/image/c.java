package com.yy.appbase.image;

import android.net.Uri;
import com.huawei.hms.push.constant.RemoteMessageConst;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class c {

    @NotNull
    private final String a;
    private final int b;
    private final int c;
    private final long d;

    public c(@NotNull String r2, int r3, int r4, long r5) {
        Intrinsics.checkNotNullParameter(r2, RemoteMessageConst.Notification.URL);
        this.a = r2;
        this.b = r3;
        this.c = r4;
        this.d = r5;
    }

    @NotNull
    public final String a() {
        if (kotlin.text.h.U(this.a, "/format,webp", false, 2, null) == false) goto L6;
        return "webp";
    L6:
        String r0 = Uri.parse(this.a).getLastPathSegment();
        if (r0 != null) goto L9;
        return "origin";
    L9:
        if (kotlin.text.h.U(r0, "heif", false, 2, null) == false) goto L13;
        return "heif";
    L13:
        return "origin";
    }

    public final int b() {
        return this.c;
    }

    public final long c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    public final int e() {
        return this.b;
    }

    public boolean equals(@Nullable Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof c) == true) goto L8;
        return false;
    L8:
        c r9 = (c) r8;
        if (Intrinsics.c(this.a, r9.a) == true) goto L12;
        return false;
    L12:
        if (this.b == r9.b) goto L15;
        return false;
    L15:
        if (this.c == r9.c) goto L18;
        return false;
    L18:
        if (this.d == r9.d) goto L20;
        return false;
    L20:
        return true;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + this.b) * 31) + this.c) * 31) + androidx.privacysandbox.ads.adservices.adselection.b.a(this.d);
    }

    @NotNull
    public String toString() {
        return "ImageLoadHiidoData(url=" + this.a + ", width=" + this.b + ", height=" + this.c + ", startTime=" + this.d + ')';
    }
}
