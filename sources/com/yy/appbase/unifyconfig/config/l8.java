package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class l8 extends a {
    public l8() {
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.NOTIFY_POST_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r6) {
        if (com.yy.base.utils.p1.G(r6) == false) goto L12;
        com.yy.base.logger.m.l("NotifyPostConfigConfig config:", r6, new Object[0]);
        JSONObject r7 = com.yy.base.utils.json.a.f(r6);     // Catch: JSONException -> L7
        boolean r1 = r7.optBoolean("enable", false);     // Catch: JSONException -> L7
        boolean r2 = r7.optBoolean("enableCompletely", false);     // Catch: JSONException -> L7
        int r8 = r7.optInt("maxMillisInsideHandleMessage", 50);     // Catch: JSONException -> L7
        com.yy.base.utils.d1.u("key_notify_post_enable", r1);     // Catch: JSONException -> L7
        com.yy.base.utils.d1.u("key_notify_post_enable_completely", r2);     // Catch: JSONException -> L7
        com.yy.base.utils.d1.w("key_notify_post_max_mills", r8);     // Catch: JSONException -> L7
        return;
    L7:
        e = move-exception;
        com.yy.base.logger.m.c("NotifyPostConfigConfig", "parseConfig error", e, new Object[0]);
        return;
    }
}
