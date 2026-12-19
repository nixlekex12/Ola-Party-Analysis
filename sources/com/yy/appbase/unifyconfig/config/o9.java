package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class o9 extends a {
    private boolean a;
    private boolean b;

    public o9() {
        this.a = true;
    }

    public boolean a() {
        return this.b;
    }

    public boolean b() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.RADIO_ENABLE_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r8) {
        JSONObject r9 = com.yy.base.utils.json.a.f(r8);     // Catch: JSONException -> L10
        boolean r3 = r9.optBoolean("radioenabled", false);     // Catch: JSONException -> L10
        com.yy.base.utils.d1.u("radio_from_group_enabled", r3);     // Catch: JSONException -> L10
        com.yy.base.logger.m.l("RadioEnableConfig", "mRadioFromGroupEnabled " + r3, new Object[0]);     // Catch: JSONException -> L10
        if (r9.has("radio_page_support_reuse") == false) goto L7;
        this.a = r9.optBoolean("radio_page_support_reuse", false);     // Catch: JSONException -> L10
        com.yy.base.logger.m.l("RadioEnableConfig", "isSupportRadioPageReuse:" + this.a, new Object[0]);     // Catch: JSONException -> L10
    L7:
        if (r9.has("radio_page_support_context") == false) goto L15;
        this.b = r9.optBoolean("radio_page_support_context", false);     // Catch: JSONException -> L10
        com.yy.base.logger.m.l("RadioEnableConfig", "isSupportCurrentContext:" + this.b, new Object[0]);     // Catch: JSONException -> L10
        return;
    L15:
        return;
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("RadioEnableConfig", e);
    }
}
