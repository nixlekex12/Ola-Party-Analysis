package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.SystemUtils;

/* JADX INFO: loaded from: classes5.dex */
public class ib extends a {
    private boolean a;

    public ib() {
    }

    public boolean a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.SHOW_IP_LOCATION_DIALOG_SETTING_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r5) {
        StringBuilder r0 = new StringBuilder();
        r0.append("configs = ");
        if (r5 != null) goto L5;
        String r1 = "null";
    L6:
        r0.append(r1);
        r0.append(", country: ");
        r0.append(SystemUtils.e());
        com.yy.base.logger.m.l("ShowIpLocationDialogSettingConfig", r0.toString(), new Object[0]);
        if (com.yy.base.utils.p1.E(r5) == false) goto L14;
        return;
    L14:
        this.a = com.yy.base.utils.json.a.f(r5).optBoolean("show_ip_location_dialog_setting", false);     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.c("ShowIpLocationDialogSettingConfig", "parseConfig error", e, new Object[0]);
        return;
    L5:
        r1 = r5;
        goto L6
    }
}
