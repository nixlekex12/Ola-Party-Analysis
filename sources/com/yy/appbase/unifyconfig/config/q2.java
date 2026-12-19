package com.yy.appbase.unifyconfig.config;

import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;

/* JADX INFO: loaded from: classes5.dex */
public class q2 extends a {
    private r2 a;

    public q2() {
    }

    public static boolean b() {
        a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.COMMON_CONFIG);
        if ((r0 instanceof q2) == false) goto L7;
        r2 r1 = ((q2) r0).a;
        if (r1 == null) goto L7;
        boolean r2 = r1.c1;
    L8:
        boolean r3 = com.yy.base.utils.g.e();
        boolean r4 = com.yy.base.utils.d1.g("screenShareCdnEnable", false);
        if (r3 == false) goto L11;
        boolean r5 = r4;
    L12:
        com.yy.base.logger.m.l("CommonConfig", "enable screen share cdn enableConfig " + r2 + "showEnv" + r3 + ", settingEnable:" + r4 + ", final:" + r5, new Object[0]);
        return r5;
    L11:
        r5 = r2;
    L7:
        r2 = false;
        goto L8
    }

    public r2 a() {
        return this.a;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public BssCode getBssCode() {
        return BssCode.COMMON_CONFIG;
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public void parseConfig(String r2) {
        r2 r3 = (r2) com.yy.base.utils.json.a.j(r2, r2.class);
        this.a = r3;
        r3.b();
    }

    @Override // com.yy.appbase.unifyconfig.config.a
    public boolean parseDefault() {
        this.a = new r2();
        return true;
    }
}
