package com.linecorp.linesdk.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    @NonNull
    private final Context a;

    @NonNull
    private final String b;

    @NonNull
    private final com.linecorp.a.a.a.c c;

    public a(@NonNull Context r2, @NonNull String r3) {
        this(r2.getApplicationContext(), r3, c.a());
    }

    @VisibleForTesting
    private a(@NonNull Context r2, @NonNull String r3, @NonNull com.linecorp.a.a.a.c r4) {
        this.a = r2;
        this.b = "com.linecorp.linesdk.accesstoken." + r3;
        this.c = r4;
    }

    @NonNull
    private String a(long r3) {
        return this.c.a(this.a, String.valueOf(r3));
    }

    @NonNull
    private String b(@NonNull String r3) {
        return this.c.a(this.a, r3);
    }

    @Nullable
    private String f(@Nullable String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return this.c.d(this.a, r3);
    }

    private long g(@Nullable String r5) {
        if (r5 != null) goto L9;
        return -1;
    L9:
        return Long.valueOf(this.c.d(this.a, r5)).longValue();
    L11:
        return -1;
    }

    public final void c() {
        this.a.getSharedPreferences(this.b, 0).edit().clear().apply();
    }

    public final void d(@NonNull d r4) {
        this.a.getSharedPreferences(this.b, 0).edit().putString("accessToken", b(r4.a)).putString("expiresIn", a(r4.b)).putString("issuedClientTime", a(r4.c)).putString("refreshToken", b(r4.d)).apply();
    }

    @Nullable
    public final d e() {
        SharedPreferences r0 = this.a.getSharedPreferences(this.b, 0);
        String r4 = f(r0.getString("accessToken", null));     // Catch: com.linecorp.a.a.a.a -> L17
        long r5 = g(r0.getString("expiresIn", null));     // Catch: com.linecorp.a.a.a.a -> L17
        long r7 = g(r0.getString("issuedClientTime", null));     // Catch: com.linecorp.a.a.a.a -> L17
        if (TextUtils.isEmpty(r4) == false) goto L7;
    L16:
        return null;
    L7:
        if (r5 == (-1)) goto L16;
        if (r7 == (-1)) goto L16;
        String r1 = f(r0.getString("refreshToken", null));
        if (r1 != null) goto L15;
        r1 = "";
    L15:
        return new d(r4, r5, r7, r1);
    L17:
        c();
        return null;
    }
}
