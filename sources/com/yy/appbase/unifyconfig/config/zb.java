package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class zb extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a e = null;

    @Nullable
    private String a;

    @Nullable
    private Long b;

    @Nullable
    private Long c;

    @Nullable
    private JSONArray d;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        e = new a(null);
    }

    public zb() {
    }

    @Nullable
    public final String a() {
        return this.a;
    }

    @Nullable
    public final Long b() {
        return this.c;
    }

    @Nullable
    public final Long c() {
        return this.b;
    }

    public final boolean d(@NotNull String r5) {
        Intrinsics.checkNotNullParameter(r5, "gid");
        JSONArray r0 = this.d;
        if (r0 != null) goto L5;
        return false;
    L5:
        Intrinsics.e(r0);
        int r1 = r0.length();
        int r2 = 0;
    L6:
        if (r2 >= r1) goto L12;
        JSONArray r3 = this.d;
        Intrinsics.e(r3);
        if (r3.getString(r2).equals(r5) == true) goto L9;
        r2 = r2 + 1;
        goto L6
    L9:
        return true;
    L12:
        return false;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.TEAM_UP_LIST_RELEVANCE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r5) {
        if (r5 != null) goto L5;
    L8:
        boolean r1 = true;
    L9:
        if (r1 == true) goto L17;
        JSONObject r2 = new JSONObject(r5);     // Catch: Exception -> L12
        this.a = r2.optString("new_user_filter_dialog_default_gid");     // Catch: Exception -> L12
        this.c = Long.valueOf(r2.optLong("retain_panel_show_min_in_room_time"));     // Catch: Exception -> L12
        this.b = Long.valueOf(r2.optLong("new_user_filter_dialog_show_min_time"));     // Catch: Exception -> L12
        this.d = r2.optJSONArray("new_user_filter_dialog_can_show_gid");     // Catch: Exception -> L12
        return;
    L12:
        e = move-exception;
        com.yy.base.logger.m.d("TeamUpListRelevanceConfig", "parseConfig error, " + e.getMessage(), new Object[0]);
        return;
    L17:
        return;
    L5:
        if (kotlin.text.h.C(r5) == true) goto L8;
        r1 = false;
        goto L9
    }
}
