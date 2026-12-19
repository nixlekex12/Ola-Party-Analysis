package com.tradplus.ads.common.serialization.serializer;

import java.lang.reflect.Type;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class SimpleDateFormatSerializer implements ObjectSerializer {
    private final String pattern;

    public SimpleDateFormatSerializer(String r1) {
        this.pattern = r1;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        if (r2 != null) goto L5;
        r1.out.writeNull();
        return;
    L5:
        SimpleDateFormat r6 = new SimpleDateFormat(this.pattern, r1.locale);
        r6.setTimeZone(r1.timeZone);
        r1.write(r6.format((Date) r2));
    }
}
