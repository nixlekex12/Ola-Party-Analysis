package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONScanner;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public class SqlDateDeserializer extends AbstractDateDeserializer {
    public static final SqlDateDeserializer instance = null;
    public static final SqlDateDeserializer instance_timestamp = null;
    private boolean timestamp;

    static {
        instance = new SqlDateDeserializer();
        instance_timestamp = new SqlDateDeserializer(true);
    }

    public SqlDateDeserializer() {
        this.timestamp = false;
    }

    public SqlDateDeserializer(boolean r1) {
        this.timestamp = true;
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.AbstractDateDeserializer
    protected <T> T cast(DefaultJSONParser r3, Type r4, Object r5, Object r6) {
        if (this.timestamp == false) goto L7;
        return (T) castTimestamp(r3, r4, r5, r6);
    L7:
        if (r6 != null) goto L10;
        return null;
    L10:
        if ((r6 instanceof Date) == false) goto L13;
        return (T) new java.sql.Date(((Date) r6).getTime());
    L13:
        if ((r6 instanceof BigDecimal) == false) goto L16;
        return (T) new java.sql.Date(TypeUtils.longValue((BigDecimal) r6));
    L16:
        if ((r6 instanceof Number) == false) goto L20;
        return (T) new java.sql.Date(((Number) r6).longValue());
    L20:
        if ((r6 instanceof String) == false) goto L39;
        String r7 = (String) r6;
        if (r7.length() != 0) goto L24;
        return null;
    L24:
        JSONScanner r8 = new JSONScanner(r7);
    L35:
        th = move-exception;
        r8.close();
        throw th;
    L26:
        if (r8.scanISO8601DateIfMatch() == false) goto L41;
        long r9 = r8.getCalendar().getTimeInMillis();     // Catch: Throwable -> L35
    L33:
        r8.close();
        return (T) new java.sql.Date(r9);
    L41:
        T r10 = (T) new java.sql.Date(r3.getDateFormat().parse(r7).getTime());
        r8.close();
        return r10;
    L32:
        r9 = Long.parseLong(r7);     // Catch: Throwable -> L35
        goto L33
    L39:
        throw new JSONException("parse error : " + r6);
    }

    protected <T> T castTimestamp(DefaultJSONParser r3, Type r4, Object r5, Object r6) {
        if (r6 != null) goto L6;
        return null;
    L6:
        if ((r6 instanceof Date) == false) goto L10;
        return (T) new Timestamp(((Date) r6).getTime());
    L10:
        if ((r6 instanceof BigDecimal) == false) goto L14;
        return (T) new Timestamp(TypeUtils.longValue((BigDecimal) r6));
    L14:
        if ((r6 instanceof Number) == false) goto L18;
        return (T) new Timestamp(((Number) r6).longValue());
    L18:
        if ((r6 instanceof String) == false) goto L59;
        String r7 = (String) r6;
        if (r7.length() != 0) goto L22;
        return null;
    L22:
        JSONScanner r8 = new JSONScanner(r7);
    L55:
        th = move-exception;
        r8.close();
        throw th;
    L24:
        if (r7.length() <= 19) goto L46;
        if (r7.charAt(4) != '-') goto L46;
        if (r7.charAt(7) != '-') goto L46;
        if (r7.charAt(10) != ' ') goto L46;
        if (r7.charAt(13) != ':') goto L46;
        if (r7.charAt(16) != ':') goto L46;
        if (r7.charAt(19) != '.') goto L46;
        String r9 = r3.getDateFomartPattern();     // Catch: Throwable -> L55
        if (r9.length() == r7.length()) goto L46;
        if (r9 != JSON.DEFFAULT_DATE_FORMAT) goto L46;
        T r10 = (T) Timestamp.valueOf(r7);
        r8.close();
        return r10;
    L46:
        if (r8.scanISO8601DateIfMatch(false) == false) goto L60;
        long r11 = r8.getCalendar().getTimeInMillis();     // Catch: Throwable -> L55
    L53:
        r8.close();
        return (T) new Timestamp(r11);
    L60:
        T r12 = (T) new Timestamp(r3.getDateFormat().parse(r7).getTime());
        r8.close();
        return r12;
    L52:
        r11 = Long.parseLong(r7);     // Catch: Throwable -> L55
        goto L53
    L59:
        throw new JSONException("parse error");
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 2;
    }
}
