package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public final class d1 extends a {
    public d1() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    @NotNull
    public BssCode getBssCode() {
        return BssCode.CHANNEL_DELETE_SHOW;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(@Nullable String r4) {
        if (r4 == null) goto L10;
        JSONObject r5 = com.yy.base.utils.json.a.f(r4);     // Catch: Exception -> L5
        boolean r0 = r5.optBoolean("normal_group_delete_show", false);     // Catch: Exception -> L5
        boolean r6 = r5.optBoolean("family_group_delete_show", false);     // Catch: Exception -> L5
        com.yy.base.utils.d1.u("normal_channel_delete_show", r0);     // Catch: Exception -> L5
        com.yy.base.utils.d1.u("family_channel_delete_show", r6);     // Catch: Exception -> L5
        return;
    L5:
        e = move-exception;
        com.yy.base.logger.m.e("ChannelDeleteShowConfig", e);
        return;
    }
}
