package com.huawei.hms.push.utils;

import com.huawei.hms.support.log.HMSLog;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public class DateUtil {
    public DateUtil() {
    }

    public static String parseMilliSecondToString(Long r3) {
        if (r3 != null) goto L12;
        return null;
    L12:
    L9:
        e = move-exception;
        HMSLog.e("DateUtil", "parseMilliSecondToString Exception.", e);
        return null;
    L7:
        return new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'").format(r3);
    }

    public static long parseUtcToMillisecond(String r5) throws ParseException, StringIndexOutOfBoundsException {
        SimpleDateFormat r0 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        r0.setTimeZone(TimeZone.getTimeZone("UTC"));
        return r0.parse(r5.substring(0, r5.indexOf(".")) + (r5.substring(r5.indexOf(".")).substring(0, 4) + "Z")).getTime();
    }
}
