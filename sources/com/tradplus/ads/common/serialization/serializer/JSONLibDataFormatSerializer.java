package com.tradplus.ads.common.serialization.serializer;

import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.tradplus.ads.common.serialization.JSONObject;
import java.lang.reflect.Type;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class JSONLibDataFormatSerializer implements ObjectSerializer {
    public JSONLibDataFormatSerializer() {
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        if (r2 != null) goto L5;
        r1.out.writeNull();
        return;
    L5:
        Date r6 = (Date) r2;
        JSONObject r7 = new JSONObject();
        r7.put2("date", Integer.valueOf(r6.getDate()));
        r7.put2("day", Integer.valueOf(r6.getDay()));
        r7.put2("hours", Integer.valueOf(r6.getHours()));
        r7.put2("minutes", Integer.valueOf(r6.getMinutes()));
        r7.put2("month", Integer.valueOf(r6.getMonth()));
        r7.put2("seconds", Integer.valueOf(r6.getSeconds()));
        r7.put2(CrashHianalyticsData.TIME, Long.valueOf(r6.getTime()));
        r7.put2("timezoneOffset", Integer.valueOf(r6.getTimezoneOffset()));
        r7.put2("year", Integer.valueOf(r6.getYear()));
        r1.write(r7);
    }
}
