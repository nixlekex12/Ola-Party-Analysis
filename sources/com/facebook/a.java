package com.facebook;

import android.content.SharedPreferences;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class a {

    @NotNull
    public static final C0314a d = null;

    @NotNull
    private final SharedPreferences a;

    @NotNull
    private final b b;

    @Nullable
    private c0 c;

    /* JADX INFO: renamed from: com.facebook.a$a, reason: collision with other inner class name */
    @Metadata
    public static final class C0314a {
        private C0314a() {
        }

        public /* synthetic */ C0314a(DefaultConstructorMarker r1) {
            this();
        }
    }

    @Metadata
    public static final class b {
        public b() {
        }

        @NotNull
        public final c0 a() {
            return new c0(w.l(), null, 2, null);
        }
    }

    static {
        d = new C0314a(null);
    }

    public a() {
        SharedPreferences r0 = w.l().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(r0, "FacebookSdk.getApplicationContext()\n              .getSharedPreferences(\n                  AccessTokenManager.SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)");
        this(r0, new b());
    }

    public a(@NotNull SharedPreferences r2, @NotNull b r3) {
        Intrinsics.checkNotNullParameter(r2, "sharedPreferences");
        Intrinsics.checkNotNullParameter(r3, "tokenCachingStrategyFactory");
        this.a = r2;
        this.b = r3;
    }

    private final AccessToken b() {
        String r0 = this.a.getString("com.facebook.AccessTokenManager.CachedAccessToken", null);
        if (r0 == null) goto L10;
        JSONObject r1 = new JSONObject(r0);     // Catch: JSONException -> L7
        return AccessToken.Companion.d(r1);
    L11:
        return null;
    L10:
        return null;
    }

    private final AccessToken c() {
        Bundle r0 = d().c();
        if (r0 != null) goto L5;
    L7:
        return null;
    L5:
        if (c0.c.g(r0) == false) goto L7;
        return AccessToken.Companion.e(r0);
    }

    private final c0 d() {
        if (com.facebook.internal.instrument.crashshield.a.d(this) == false) goto L25;
        return null;
    L25:
    L22:
        th = move-exception;
        com.facebook.internal.instrument.crashshield.a.b(th, this);
        return null;
    L6:
        if (this.c != null) goto L17;
        monitor-enter(this);     // Catch: Throwable -> L22
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L22
    L9:
        if (this.c != null) goto L11;
        this.c = this.b.a();     // Catch: Throwable -> L14
    L11:
        Unit r0 = Unit.a;     // Catch: Throwable -> L14
        monitor-exit(this);     // Catch: Throwable -> L22
        goto L17
    L17:
        c0 r1 = this.c;     // Catch: Throwable -> L22
        if (r1 == null) goto L21;
        return r1;
    L21:
        throw new IllegalStateException("Required value was null.".toString());     // Catch: Throwable -> L22
    }

    private final boolean e() {
        return this.a.contains("com.facebook.AccessTokenManager.CachedAccessToken");
    }

    private final boolean h() {
        return w.I();
    }

    public final void a() {
        this.a.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
        if (h() == false) goto L6;
        d().a();
        return;
    }

    @Nullable
    public final AccessToken f() {
        if (e() == false) goto L6;
        return b();
    L6:
        if (h() == false) goto L10;
        AccessToken r0 = c();
        if (r0 == null) goto L13;
        g(r0);
        d().a();
        return r0;
    L13:
        return r0;
    L10:
        return null;
    }

    public final void g(@NotNull AccessToken r3) {
        Intrinsics.checkNotNullParameter(r3, "accessToken");
        JSONObject r4 = r3.toJSONObject$facebook_core_release();     // Catch: JSONException -> L5
        this.a.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", r4.toString()).apply();     // Catch: JSONException -> L5
        return;
    }
}
