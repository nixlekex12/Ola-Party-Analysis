package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class g6 extends com.yy.appbase.unifyconfig.config.a {

    @NotNull
    public static final a c = null;

    @Nullable
    private String a;
    private int b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        c = new a(null);
    }

    public g6() {
    }

    @Nullable
    public final String a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.IM_CHAT_SESSION_RECOMMEND_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        boolean r0 = true;
        if (r4 != null) goto L5;
    L10:
        r0 = false;
    L11:
        if (r0 == false) goto L19;
        JSONObject r5 = com.yy.base.utils.json.a.f(r4);     // Catch: Exception -> L14
        this.a = r5.optString("condition");     // Catch: Exception -> L14
        this.b = r5.optInt("count");     // Catch: Exception -> L14
        return;
    L14:
        e = move-exception;
        e.printStackTrace();
        return;
    L19:
        return;
    L5:
        if (r4.length() <= 0) goto L7;
        boolean r2 = true;
    L8:
        if (r2 != true) goto L10;
    L7:
        r2 = false;
        goto L8
    }
}
