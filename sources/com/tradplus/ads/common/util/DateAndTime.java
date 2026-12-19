package com.tradplus.ads.common.util;

import com.tradplus.ads.base.util.PrivacyDataInfo;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public class DateAndTime {
    protected static DateAndTime instance;

    static {
        instance = new DateAndTime();
    }

    public DateAndTime() {
    }

    public static String getDate(int r3) {
        if (PrivacyDataInfo.getInstance().isPrivacyDeviceInfo() == false) goto L14;
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        if (r0 == null) goto L14;
        if (r0.containsKey("timezone") == false) goto L14;
        if (r3 != 0) goto L11;
        return "20240624";
    L11:
        if (r3 != 1) goto L14;
        return "2024062410";
    L14:
        if (r3 != 0) goto L16;
        String r4 = "yyyyMMdd";
    L20:
        return new SimpleDateFormat(r4).format(new Date());
    L16:
        if (r3 != 1) goto L18;
        r4 = "yyyyMMddHH";
        goto L20
    L18:
        r4 = "";
        goto L20
    }

    public static String getTimeZoneOffsetString() {
        if (PrivacyDataInfo.getInstance().isPrivacyDeviceInfo() == false) goto L10;
        HashMap<String, Boolean> r0 = PrivacyDataInfo.getInstance().getPrivacyDeviceParam();
        if (r0 == null) goto L10;
        if (r0.containsKey("timezone") == false) goto L10;
        return "";
    L10:
        SimpleDateFormat r1 = new SimpleDateFormat("Z", Locale.US);
        r1.setTimeZone(localTimeZone());
        return r1.format(now());
    }

    public static TimeZone localTimeZone() {
        return instance.internalLocalTimeZone();
    }

    public static Date now() {
        return instance.internalNow();
    }

    @Deprecated
    public static void setInstance(DateAndTime r0) {
        instance = r0;
    }

    public TimeZone internalLocalTimeZone() {
        return TimeZone.getDefault();
    }

    public Date internalNow() {
        return new Date();
    }
}
