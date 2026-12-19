package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.base.utils.SystemUtils;

/* JADX INFO: loaded from: classes5.dex */
public class vd extends a {
    private int a;

    public vd() {
        this.a = -1;
    }

    public int a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.WANGGUOJIZHAN_DEFAULT_GIFT;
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
        com.yy.base.logger.m.l("WangguojizhanDefaultGiftConfig", r0.toString(), new Object[0]);
        if (com.yy.base.utils.p1.E(r5) == false) goto L14;
        return;
    L14:
        this.a = com.yy.base.utils.json.a.f(r5).optInt("propId", -1);     // Catch: Exception -> L11
        return;
    L11:
        e = move-exception;
        com.yy.base.logger.m.c("WangguojizhanDefaultGiftConfig", "parseConfig error", e, new Object[0]);
        return;
    L5:
        r1 = r5;
        goto L6
    }
}
