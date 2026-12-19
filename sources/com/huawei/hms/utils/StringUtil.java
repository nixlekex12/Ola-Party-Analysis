package com.huawei.hms.utils;

import com.huawei.hms.framework.common.ExceptionCode;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes4.dex */
public class StringUtil {
    public StringUtil() {
    }

    public static String addByteForNum(String r2, int r3, char r4) {
        int r0 = r2.length();
        if (r0 != r3) goto L5;
        return r2;
    L5:
        if (r0 > r3) goto L7;
        StringBuffer r1 = new StringBuffer();
    L9:
        if (r0 >= r3) goto L11;
        r1.append(r4);
        r0 = r0 + 1;
        goto L9
    L11:
        r1.append(r2);
        return r1.toString();
    L7:
        return r2.substring(r0 - r3);
    }

    public static boolean checkVersion(String r1) {
        return Pattern.compile("(^([0-9]{1,2}\\.){2}[0-9]{1,2}$)|(^([0-9]{1,2}\\.){3}[0-9]{1,3}$)").matcher(r1).find();
    }

    public static int convertVersion2Integer(String r4) {
        if (checkVersion(r4) == false) goto L11;
        String[] r5 = r4.split("\\.");
        if (r5.length >= 3) goto L7;
        return 0;
    L7:
        int r0 = ((Integer.parseInt(r5[0]) * ExceptionCode.CRASH_EXCEPTION) + (Integer.parseInt(r5[1]) * 100000)) + (Integer.parseInt(r5[2]) * 1000);
        if (r5.length == 4) goto L10;
        return r0;
    L10:
        return r0 + Integer.parseInt(r5[3]);
    L11:
        return 0;
    }

    public static String objDesc(Object r2) {
        if (r2 != null) goto L5;
        return "null";
    L5:
        return r2.getClass().getName() + '@' + Integer.toHexString(r2.hashCode());
    }
}
