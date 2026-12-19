package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.appbase.unifyconfig.BssCode;
import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class tb extends a {

    @Nullable
    private JSONObject a;

    @Nullable
    private JSONObject b;

    @Nullable
    private JSONObject c;

    @Nullable
    private JSONObject d;

    @Nullable
    private JSONObject e;

    public tb() {
    }

    private final void a(JSONArray r4, List<String> r5) {
        if (r4 == null) goto L9;
        int r0 = 0;
        int r1 = r4.length();
    L4:
        if (r0 >= r1) goto L13;
        String r2 = CommonExtensionsKt.h(r4.getString(r0));
        if (r2 == null) goto L8;
        r5.add(r2);
    L8:
        r0 = r0 + 1;
        goto L4
    L13:
        return;
    }

    private final List<String> g(String r4, String r5) {
        ArrayList r0 = new ArrayList();
        String r6 = CommonExtensionsKt.h(r4);
        if (r6 == null) goto L38;
        JSONArray r2 = null;
        switch(r5.hashCode()) {
            case -1497378735: goto L32;
            case 146748896: goto L26;
            case 177562584: goto L20;
            case 518597685: goto L14;
            case 1102587242: goto L8;
            default: goto L37;
        };
    L37:
        a(r2, r0);
        goto L38
    L8:
        if (r5.equals("favouriteGamePage") == false) goto L37;
        JSONObject r7 = this.d;
        if (r7 == null) goto L37;
    L12:
        r2 = r7.optJSONArray(r6);
        goto L37
    L14:
        if (r5.equals("publicScreen") == false) goto L37;
        r7 = this.a;
        if (r7 == null) goto L37;
    L20:
        if (r5.equals("profilePage") == false) goto L37;
        r7 = this.c;
        if (r7 == null) goto L37;
    L26:
        if (r5.equals("gameCardList") == false) goto L37;
        r7 = this.b;
        if (r7 == null) goto L37;
    L32:
        if (r5.equals("profileDialog") == false) goto L37;
        r7 = this.e;
        if (r7 == null) goto L37;
    L38:
        return r0;
    }

    @NotNull
    public final List<String> b(@Nullable String r2) {
        return g(r2, "favouriteGamePage");
    }

    @NotNull
    public final List<String> c(@Nullable String r2) {
        return g(r2, "gameCardList");
    }

    @NotNull
    public final List<String> d(@Nullable String r2) {
        return g(r2, "profileDialog");
    }

    @NotNull
    public final List<String> e(@Nullable String r2) {
        return g(r2, "profilePage");
    }

    @NotNull
    public final List<String> f(@Nullable String r2) {
        return g(r2, "publicScreen");
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.TEAM_UP_GAME_CARD_SHOW_INFO_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r2) {
        if (r2 == null) goto L10;
        JSONObject r3 = com.yy.base.utils.json.a.f(r2);     // Catch: Exception -> L5
        this.a = r3.optJSONObject("publicScreen");     // Catch: Exception -> L5
        this.b = r3.optJSONObject("gameCardList");     // Catch: Exception -> L5
        this.c = r3.optJSONObject("profilePage");     // Catch: Exception -> L5
        this.d = r3.optJSONObject("favouriteGamePage");     // Catch: Exception -> L5
        this.e = r3.optJSONObject("profileDialog");     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("TeamUpGameCardShowInfoConfig", e);
        return;
    }
}
