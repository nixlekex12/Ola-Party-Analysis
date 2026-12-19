package com.yy.hiyo.app.deeplink;

import android.net.Uri;
import android.text.TextUtils;
import com.android.installreferrer.api.ReferrerDetails;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class o {

    @Nullable
    private ReferrerDetails a;

    @Nullable
    private String b;

    @Nullable
    private Uri c;

    @Nullable
    private Uri d;
    private long e;
    private long f;
    private boolean g;

    public o() {
    }

    private final Uri d(Uri r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r4 = r3.getQueryParameter("utm_content");
        if (r4 != null) goto L9;
        return null;
    L9:
        return Uri.parse(r4);
    }

    private final Uri g(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return null;
    L7:
        return Uri.parse("https://play.google.com?" + r3);
    }

    public final long a() {
        return this.f;
    }

    public final long b() {
        return this.e;
    }

    @Nullable
    public final Uri c() {
        return this.c;
    }

    @Nullable
    public final Uri e() {
        return this.d;
    }

    @Nullable
    public final String f() {
        return this.b;
    }

    public final void h(long r1) {
        this.f = r1;
    }

    public final void i(long r1) {
        this.e = r1;
    }

    public final void j(boolean r1) {
        this.g = r1;
    }

    public final void k(@Nullable ReferrerDetails r1) {
        this.a = r1;
    }

    public final void l(@Nullable String r2) {
        if (Intrinsics.c(this.b, r2) == true) goto L6;
        this.b = r2;
        Uri r3 = g(r2);
        this.d = r3;
        this.c = d(r3);
        return;
    }

    @NotNull
    public String toString() {
        return "PlayInstallData(referrerDetail=" + this.a + ", referrerUrl=" + this.b + ", appInstallTime=" + this.e + ", appClickTime=" + this.f + ", isPlayInstant=" + this.g + ')';
    }
}
