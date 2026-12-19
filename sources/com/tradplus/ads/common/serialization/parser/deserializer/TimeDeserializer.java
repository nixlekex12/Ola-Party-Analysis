package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.JSONScanner;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.sql.Time;

/* JADX INFO: loaded from: classes4.dex */
public class TimeDeserializer implements ObjectDeserializer {
    public static final TimeDeserializer instance = null;

    static {
        instance = new TimeDeserializer();
    }

    public TimeDeserializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r5, Type r6, Object r7) {
        JSONLexer r8 = r5.lexer;
        if (r8.token() != 16) goto L18;
        r8.nextToken(4);
        if (r8.token() != 4) goto L17;
        r8.nextTokenWithColon(2);
        if (r8.token() != 2) goto L15;
        long r2 = r8.longValue();
        r8.nextToken(13);
        if (r8.token() != 13) goto L13;
        r8.nextToken(16);
        return (T) new Time(r2);
    L13:
        throw new JSONException("syntax error");
    L15:
        throw new JSONException("syntax error");
    L17:
        throw new JSONException("syntax error");
    L18:
        T r9 = (T) r5.parse();
        if (r9 != 0) goto L22;
        return null;
    L22:
        if ((r9 instanceof Time) == false) goto L25;
        return r9;
    L25:
        if ((r9 instanceof BigDecimal) == false) goto L29;
        return (T) new Time(TypeUtils.longValue((BigDecimal) r9));
    L29:
        if ((r9 instanceof Number) == false) goto L33;
        return (T) new Time(((Number) r9).longValue());
    L33:
        if ((r9 instanceof String) == false) goto L57;
        String r10 = (String) r9;
        if (r10.length() != 0) goto L37;
        return null;
    L37:
        JSONScanner r11 = new JSONScanner(r10);
        if (r11.scanISO8601DateIfMatch() == false) goto L40;
        long r0 = r11.getCalendar().getTimeInMillis();
    L54:
        r11.close();
        return (T) new Time(r0);
    L40:
        boolean r12 = false;
        int r1 = 0;
    L42:
        if (r1 >= r10.length()) goto L49;
        char r3 = r10.charAt(r1);
        if (r3 < '0') goto L50;
        if (r3 > '9') goto L50;
        r1 = r1 + 1;
    L50:
        if (r12 == true) goto L53;
        r11.close();
        return (T) Time.valueOf(r10);
    L53:
        r0 = Long.parseLong(r10);
        goto L54
    L49:
        r12 = true;
        goto L50
    L57:
        throw new JSONException("parse error");
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 2;
    }
}
