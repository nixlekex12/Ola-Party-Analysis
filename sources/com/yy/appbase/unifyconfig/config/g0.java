package com.yy.appbase.unifyconfig.config;

import com.huawei.hms.android.HwBuildEx;
import com.yy.appbase.unifyconfig.BssCode;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class g0 extends a {
    private int a;
    private int b;
    private int c;
    private int d;

    public g0() {
        this.a = HwBuildEx.VersionCodes.CUR_DEVELOPMENT;
        this.b = 5;
        this.c = 30000;
        this.d = 2;
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.a;
    }

    public int c() {
        return this.d;
    }

    public int d() {
        return this.c;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.AUTO_INVITE_TRIGGER_TIME;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r7) {
        com.yy.base.logger.m.o();
        JSONObject r4 = com.yy.base.utils.json.a.f(r7);     // Catch: Throwable -> L16
        if (r4.has("new_user_trigger_time") == false) goto L7;
        this.a = r4.optInt("new_user_trigger_time");     // Catch: Throwable -> L16
    L7:
        if (r4.has("new_user_trigger_max_count") == false) goto L10;
        this.b = r4.optInt("new_user_trigger_max_count");     // Catch: Throwable -> L16
    L10:
        if (r4.has("old_user_trigger_time") == false) goto L13;
        this.c = r4.optInt("old_user_trigger_time");     // Catch: Throwable -> L16
    L13:
        if (r4.has("old_user_trigger_max_count") == false) goto L20;
        this.d = r4.optInt("old_user_trigger_max_count");     // Catch: Throwable -> L16
        return;
    L20:
        return;
    L16:
        com.yy.base.logger.m.l("AutoInviteTriggerTimeConfig", "parseConfig %s error", new Object[]{r7});
    }
}
