package com.yy.appbase.unifyconfig.config;

import android.os.Build;
import com.yy.appbase.unifyconfig.BssCode;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class b extends a {
    private boolean a;

    public b() {
    }

    private boolean a() {
        if (com.yy.base.utils.u.f() >= getIntValue("cpu_count", 6)) goto L5;
    L7:
        return false;
    L5:
        if (Build.VERSION.SDK_INT < getIntValue("api_level", 23)) goto L7;
        return true;
    }

    public boolean b() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.AI_DENOISE;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r5) {
        if (com.yy.base.utils.p1.E(r5) == false) goto L5;
        return;
    L5:
        this.mConfigContent = r5;
        if (com.yy.base.g.f == false) goto L13;
        com.yy.base.logger.m.l("AIDenoiseConfig", "config:%s", new Object[]{r5});
    L13:
        JSONObject r6 = com.yy.base.utils.json.a.f(r5);     // Catch: JSONException -> L10
        parseIntValueToKeysAndValues(r6, "cpu_count");     // Catch: JSONException -> L10
        parseIntValueToKeysAndValues(r6, "api_level");     // Catch: JSONException -> L10
        this.a = a();     // Catch: JSONException -> L10
        com.yy.base.logger.m.l("AIDenoiseConfig", "ai denoise enable " + this.a, new Object[0]);     // Catch: JSONException -> L10
        return;
    L10:
        e = move-exception;
        com.yy.base.logger.m.e("AIDenoiseConfigData", e);
    }
}
