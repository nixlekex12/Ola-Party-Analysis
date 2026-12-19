package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class e5 extends a {
    private boolean a;
    private boolean b;

    public e5() {
    }

    public final boolean a() {
        return this.b;
    }

    public final boolean b() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.GROUP_OPT_COMPAT_GUIDE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r3) {
        if (r3 == null) goto L10;
        JSONObject r4 = com.yy.base.utils.json.a.f(r3);     // Catch: Exception -> L5
        this.a = r4.optBoolean("owner_first_enter_group_dialog", false);     // Catch: Exception -> L5
        this.b = r4.optBoolean("member_first_click_party_dialog", false);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("GroupOptCompatConfig", e);
        return;
    }
}
