package com.facebook;

import android.content.SharedPreferences;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata
public final class d0 {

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

    public d0() {
        SharedPreferences r0 = w.l().getSharedPreferences("com.facebook.AccessTokenManager.SharedPreferences", 0);
        Intrinsics.checkNotNullExpressionValue(r0, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)");
        this.a = r0;
    }

    public final void a() {
        this.a.edit().remove("com.facebook.ProfileManager.CachedProfile").apply();
    }

    @Nullable
    public final Profile b() {
        String r0 = this.a.getString("com.facebook.ProfileManager.CachedProfile", null);
        if (r0 != null) goto L8;
    L6:
        return null;
    L8:
        return new Profile(new JSONObject(r0));
    }

    public final void c(@NotNull Profile r3) {
        Intrinsics.checkNotNullParameter(r3, "profile");
        JSONObject r4 = r3.toJSONObject();
        if (r4 == null) goto L6;
        this.a.edit().putString("com.facebook.ProfileManager.CachedProfile", r4.toString()).apply();
        return;
    }
}
