package com.yy.appbase.data;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.AgeRestrainConfig;
import com.yy.appbase.unifyconfig.config.v0;
import com.yy.base.utils.d1;
import java.util.Calendar;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    public static String a() {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.BIRTHDAY_REG);
        v0.d.a();
        if ((r0 instanceof v0) == false) goto L5;
        ((v0) r0).b();
    L5:
        Calendar.getInstance().get(1);
        return c() + "-" + HiAnalyticsConstant.KeyAndValue.NUMBER_01 + "-" + HiAnalyticsConstant.KeyAndValue.NUMBER_01;
    }

    public static int b() {
        UnifyConfig r0 = UnifyConfig.INSTANCE;
        BssCode r1 = BssCode.AGE_RESTRAIN_CONFIG;
        com.yy.appbase.unifyconfig.config.a r2 = r0.getConfigData(r1);
        if (r2 != null) goto L6;
        com.yy.base.logger.m.l("BirthdayDefines", "getAgeRestrain is null", new Object[0]);
        r0.fetchConfigData(r1, null);
        r0.fetchConfigData(BssCode.BIRTHDAY_REG, null);
    L6:
        if ((r2 instanceof AgeRestrainConfig) == false) goto L11;
        AgeRestrainConfig r3 = (AgeRestrainConfig) r2;
        if (r3.getAge() != 0) goto L10;
        return 0;
    L10:
        return r3.getAge();
    L11:
        return 0;
    }

    public static int c() {
        boolean r0 = "googlead".equals(d1.p("key_login_channel", "other"));
        com.yy.appbase.unifyconfig.config.a r1 = UnifyConfig.INSTANCE.getConfigData(BssCode.BIRTHDAY_REG);
        int r2 = v0.d.a();
        if ((r1 instanceof v0) == false) goto L6;
        r2 = ((v0) r1).b();
    L6:
        return (Calendar.getInstance().get(1) - r2) - (r0 ? 1 : 0);
    }
}
