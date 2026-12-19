package com.yy.hago.gamesdk.api;

import android.content.SharedPreferences;
import com.yy.hago.gamesdk.interfaces.d;
import com.yy.hago.gamesdk.interfaces.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@Metadata
public final class b {

    @NotNull
    private final String a;
    private long b;

    @NotNull
    public SharedPreferences c;

    @NotNull
    private final d d;

    public b(@NotNull d r2) {
        Intrinsics.g(r2, "bridge");
        this.d = r2;
        this.a = "TokenCache";
    }

    private final void e() {
        if (this.c != null) goto L5;
        SharedPreferences r0 = this.d.getContext().getSharedPreferences("game_sdk_shared_pref", 0);
        Intrinsics.d(r0, "bridge.getContext().getS…           .MODE_PRIVATE)");
        this.c = r0;
    L5:
        SharedPreferences r1 = this.c;
        if (r1 != null) goto L9;
        Intrinsics.x("pref");
    L9:
        if (r1.getLong("uid", 0) == this.b) goto L15;
        SharedPreferences r2 = this.c;
        if (r2 != null) goto L13;
        Intrinsics.x("pref");
    L13:
        r2.edit().clear().putLong("uid", this.b).commit();
        return;
    }

    public final void a(@Nullable String r3, @NotNull String r4, @Nullable SharedPreferences.Editor r5) {
        Intrinsics.g(r4, "tokenStr");
        if (r3 != null) goto L9;
        e r6 = this.d.e();
        if (r6 == null) goto L16;
        r6.e(this.a, "can't cache gameId is null!");
        return;
    L16:
        return;
    L9:
        if (r5 != null) goto L14;
        e();
        SharedPreferences r7 = this.c;
        if (r7 != null) goto L13;
        Intrinsics.x("pref");
    L13:
        r7.edit().putString("token_json_" + r3, r4).apply();
        return;
    L14:
        r5.putString("token_json_" + r3, r4);
    }

    public final void b(@NotNull JSONObject r7) {
        Intrinsics.g(r7, "result");
        int r0 = r7.optInt("errcode", -2);
        if (r0 == 0) goto L8;
        e r1 = this.d.e();
        if (r1 == null) goto L27;
        r1.e(this.a, "processBatchResult error code " + r0 + ' ' + r7.optString("errmsg"));
        return;
    L27:
        return;
    L8:
        String r2 = r7.optString("version", "not_found");
        e();
        SharedPreferences r3 = this.c;
        if (r3 != null) goto L11;
        Intrinsics.x("pref");
    L11:
        SharedPreferences.Editor r4 = r3.edit();
        r4.putString("batch_version", r2);
        JSONArray r8 = r7.optJSONArray("gameData");
        if (r8 == null) goto L19;
        int r5 = r8.length();
        int r6 = 1;
    L14:
        if (r6 >= r5) goto L22;
        JSONObject r9 = r8.optJSONObject(r6);
        if (r9 == null) goto L18;
        String r10 = r9.optString("gameId", null);
        String r11 = r9.toString();
        Intrinsics.d(r11, "gameObject.toString()");
        a(r10, r11, r4);
    L18:
        r6 = r6 + 1;
    L22:
        r4.apply();
        return;
    L19:
        e r12 = this.d.e();
        if (r12 == null) goto L22;
        r12.d(this.a, "no gameData maybe in cache");
        goto L22
    }

    @Nullable
    public final c c(@NotNull String r6) {
        Intrinsics.g(r6, "gameId");
        e();
        SharedPreferences r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("pref");
    L5:
        String r7 = r0.getString("token_json_" + r6, null);
        if (r7 != null) goto L15;
    L14:
        return null;
    L15:
        c r8 = g(new JSONObject(r7));     // Catch: Exception -> L10
        if (r8 == null) goto L14;
        return r8;
    L10:
        e = move-exception;
        e r1 = this.d.e();
        if (r1 == null) goto L14;
        r1.e(this.a, "parse cache to json error " + e);
        goto L14
    }

    @NotNull
    public final SharedPreferences d() {
        SharedPreferences r0 = this.c;
        if (r0 != null) goto L5;
        Intrinsics.x("pref");
    L5:
        return r0;
    }

    public boolean equals(@Nullable Object r2) {
        if (this != r2) goto L4;
        return true;
    L4:
        if ((r2 instanceof b) == true) goto L6;
        return false;
    L6:
        if (Intrinsics.c(this.d, ((b) r2).d) == true) goto L13;
        return false;
    L13:
        return true;
    }

    @Nullable
    public final String f() {
        e();
        SharedPreferences r0 = this.c;
        if (r0 != null) goto L6;
        Intrinsics.x("pref");
    L6:
        return r0.getString("batch_version", "default");
    }

    @Nullable
    public final c g(@NotNull JSONObject r11) {
        Intrinsics.g(r11, "result");
        String r3 = r11.optString("code", null);
        String r4 = r11.optString("openid", null);
        if (r3 == null) goto L30;
        if (r4 == null) goto L30;
        c r0 = new c(r3, r4, null, null, 12, null);
        JSONObject r1 = r11.optJSONObject("submoduleInfo");
        if (r1 == null) goto L19;
        JSONArray r2 = r1.optJSONArray("submodules");
        if (r2 == null) goto L19;
        if (r2.length() <= 0) goto L19;
        int r5 = r2.length();
        int r6 = 0;
    L13:
        if (r6 >= r5) goto L19;
        JSONObject r7 = r2.optJSONObject(r6);
        int r8 = r7.optInt("id");
        String r9 = r7.optString("domain");
        String r10 = r7.optString("routeKey");
        if (r9 == null) goto L18;
        if (r10 == null) goto L18;
        r0.c().put(Integer.valueOf(r8), r9 + '/' + r10 + '/');
    L18:
        r6 = r6 + 1;
    L19:
        JSONArray r12 = r11.optJSONArray("adUnitIds");
        if (r12 != null) goto L22;
    L29:
        return r0;
    L22:
        if (r12.length() <= 0) goto L29;
        int r13 = r12.length();
        int r14 = 0;
    L24:
        if (r14 >= r13) goto L29;
        int r15 = r12.optInt(r14, 0);
        if (r15 <= 0) goto L28;
        r0.a().add(Integer.valueOf(r15));
    L28:
        r14 = r14 + 1;
    L30:
        return null;
    }

    public final void h(@NotNull SharedPreferences r2) {
        Intrinsics.g(r2, "<set-?>");
        this.c = r2;
    }

    public int hashCode() {
        d r0 = this.d;
        if (r0 != null) goto L7;
        return 0;
    L7:
        return r0.hashCode();
    }

    public final void i(long r1) {
        this.b = r1;
    }

    @NotNull
    public String toString() {
        return "TokenCache(bridge=" + this.d + ")";
    }
}
