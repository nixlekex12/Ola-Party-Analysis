package com.yy.appbase.util;

import android.text.TextUtils;
import com.yy.appbase.unifyconfig.BssCode;
import com.yy.appbase.unifyconfig.UnifyConfig;
import com.yy.appbase.unifyconfig.config.AgeRestrainConfig;
import com.yy.base.utils.d1;
import java.util.Calendar;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class a {
    public static int a(String r7) {
        if (TextUtils.isEmpty(r7) == false) goto L5;
        return 0;
    L5:
        com.yy.base.logger.m.l("AgeUtils", "birthTimeString: " + r7, new Object[0]);
        String[] r8 = r7.trim().split("-");
        int r0 = Integer.parseInt(r8[0]);     // Catch: NumberFormatException -> L15
        int r4 = Integer.parseInt(r8[1]);     // Catch: NumberFormatException -> L15
        int r9 = Integer.parseInt(r8[2]);     // Catch: NumberFormatException -> L15
        Calendar r3 = Calendar.getInstance();
        int r6 = r3.get(1);
        int r10 = r6 - r0;
        int r5 = (r3.get(2) + 1) - r4;
        int r2 = r3.get(5) - r9;
        if (r5 >= 0) goto L10;
    L9:
        r10 = r10 - 1;
    L14:
        return Math.max(r10, 0);
    L10:
        if (r5 != 0) goto L14;
        if (r2 > 0) goto L14;
    L15:
        e = move-exception;
        com.yy.base.logger.m.c("AgeUtils", "NumberFormatException", e, new Object[0]);
        return 0;
    }

    @NotNull
    public static String b(int r3, int r4, int r5) {
        String r6 = String.valueOf(r4);
        if (TextUtils.isEmpty(r6) == false) goto L5;
    L7:
        String r7 = String.valueOf(r5);
        if (TextUtils.isEmpty(r7) == true) goto L13;
        if (r7.length() != 1) goto L13;
        r7 = "0" + r7;
    L13:
        return r3 + "-" + r6 + "-" + r7;
    L5:
        if (r6.length() != 1) goto L7;
        r6 = "0" + r6;
        goto L7
    }

    public static boolean c(String r0) {
        return e(r0);
    }

    public static boolean d(String r5) {
        com.yy.appbase.unifyconfig.config.a r0 = UnifyConfig.INSTANCE.getConfigData(BssCode.AGE_RESTRAIN_CONFIG);
        if ((r0 instanceof AgeRestrainConfig) == false) goto L9;
        AgeRestrainConfig r1 = (AgeRestrainConfig) r0;
        if (r1.getData() == null) goto L9;
        if (r1.getData().getAppEntryCountry() == null) goto L9;
        boolean r2 = r1.getData().getAppEntryCountry().contains(com.yy.appbase.account.b.v());
    L10:
        boolean r3 = r2 | "us".equals(com.yy.appbase.account.b.v());
        if ("2007-01-01".equals(r5) == false) goto L17;
        if (r3 == false) goto L17;
        if (d1.g("birth" + com.yy.appbase.account.b.n(), false) == true) goto L17;
        d1.u("birth" + com.yy.appbase.account.b.n(), true);
        return true;
    L17:
        return false;
    L9:
        r2 = false;
        goto L10
    }

    public static boolean e(String r7) {
        int r0 = a(r7);
        int r1 = com.yy.appbase.data.c.b();
        com.yy.base.logger.m.l("AgeUtils", "checkAagInvalid age:%s year:%s", new Object[]{Integer.valueOf(r0), Integer.valueOf(r1)});
        if (TextUtils.isEmpty(r7) == true) goto L7;
        if (r0 < r1) goto L7;
        return false;
    L7:
        return true;
    }
}
