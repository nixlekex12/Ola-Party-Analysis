package com.facebook;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class h {

    @NotNull
    public static final a b = null;

    @NotNull
    private final SharedPreferences a;

    @Metadata
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        b = new a(null);
    }

    public h() {
        SharedPreferences r0 = w.l().getSharedPreferences("com.facebook.AuthenticationTokenManager.SharedPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(r0, "FacebookSdk.getApplicationContext()\n              .getSharedPreferences(\n                  AuthenticationTokenManager.SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)");
        this(r0);
    }

    public h(@NotNull SharedPreferences r2) {
        Intrinsics.checkNotNullParameter(r2, "sharedPreferences");
        this.a = r2;
    }

    public final void a() {
        this.a.edit().remove("com.facebook.AuthenticationManager.CachedAuthenticationToken").apply();
    }

    public final void b(@NotNull AuthenticationToken r3) {
        Intrinsics.checkNotNullParameter(r3, "authenticationToken");
        JSONObject r4 = r3.toJSONObject$facebook_core_release();     // Catch: JSONException -> L5
        this.a.edit().putString("com.facebook.AuthenticationManager.CachedAuthenticationToken", r4.toString()).apply();     // Catch: JSONException -> L5
        return;
    }
}
