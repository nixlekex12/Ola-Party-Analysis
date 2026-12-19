package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSON;
import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.JSONScanner;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractDateDeserializer extends ContextObjectDeserializer {
    public AbstractDateDeserializer() {
    }

    protected abstract <T> T cast(DefaultJSONParser r1, Type r2, Object r3, Object r4);

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ContextObjectDeserializer, com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r7, Type r8, Object r9) {
        return (T) deserialze(r7, r8, r9, null, 0);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ContextObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r10, Type r11, Object r12, String r13, int r14) {
        JSONLexer r1 = r10.lexer;
        Object r5 = null;
        if (r1.token() != 2) goto L9;
        long r4 = r1.longValue();
        r1.nextToken(16);
        if ("unixtime".equals(r13) == false) goto L7;
        r4 = r4 * 1000;
    L7:
        r5 = Long.valueOf(r4);
    L104:
        return (T) cast(r10, r11, r12, r5);
    L9:
        if (r1.token() != 4) goto L71;
        String r2 = r1.stringVal();
        if (r13 != null) goto L13;
    L61:
        if (r5 != null) goto L104;
        r1.nextToken(16);
        if (r1.isEnabled(Feature.AllowISO8601DateFormat) == false) goto L69;
        JSONScanner r15 = new JSONScanner(r2);
        if (r15.scanISO8601DateIfMatch() == false) goto L67;
        r5 = r15.getCalendar().getTime();
    L68:
        r15.close();
        goto L104
    L67:
        r5 = r2;
        goto L68
    L69:
        r5 = r2;
        goto L104
    L13:
        if ("yyyy-MM-dd HH:mm:ss.SSSSSSSSS".equals(r13) == true) goto L15;
    L105:
        SimpleDateFormat r6 = new SimpleDateFormat(r13, r10.lexer.getLocale());     // Catch: IllegalArgumentException -> L22
    L31:
        if (JSON.defaultTimeZone == null) goto L117;
        r6.setTimeZone(r10.lexer.getTimeZone());
    L117:
        Object r7 = r6.parse(r2);     // Catch: ParseException -> L35
    L36:
        if (r7 == null) goto L38;
    L52:
        if (r7 == null) goto L54;
        r5 = r7;
        goto L61
    L54:
        if (r13.equals("yyyy-MM-dd'T'HH:mm:ss.SSS") == false) goto L61;
        if (r2.length() != 19) goto L61;
        SimpleDateFormat r16 = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", JSON.defaultLocale);     // Catch: ParseException -> L59
        r16.setTimeZone(JSON.defaultTimeZone);     // Catch: ParseException -> L59
        r5 = r16.parse(r2);     // Catch: ParseException -> L59
        goto L61
    L38:
        if (JSON.defaultLocale != Locale.CHINA) goto L52;
        r6 = new SimpleDateFormat(r13, Locale.US);     // Catch: IllegalArgumentException -> L41
    L48:
        r6.setTimeZone(r10.lexer.getTimeZone());
        r7 = r6.parse(r2);     // Catch: ParseException -> L51
    L51:
        r7 = null;
    L41:
        e = move-exception;
        if (r13.contains("T") == false) goto L48;
        r6 = new SimpleDateFormat(r13.replaceAll("T", "'T'"), r10.lexer.getLocale());     // Catch: IllegalArgumentException -> L47
    L47:
        throw e;
    L35:
        r7 = null;
    L22:
        e = move-exception;
        if (r13.contains("T") == true) goto L111;
        r6 = null;
        goto L31
    L111:
        r6 = new SimpleDateFormat(r13.replaceAll("T", "'T'"), r10.lexer.getLocale());     // Catch: IllegalArgumentException -> L28
    L28:
        throw e;
    L15:
        if ((r11 instanceof Class) == false) goto L105;
        if (((Class) r11).getName().equals("java.sql.Timestamp") == false) goto L105;
        return (T) TypeUtils.castToTimestamp(r2);
    L71:
        if (r1.token() != 8) goto L74;
        r1.nextToken();
        goto L104
    L74:
        if (r1.token() != 12) goto L91;
        r1.nextToken();
        if (r1.token() != 4) goto L89;
        if (JSON.DEFAULT_TYPE_KEY.equals(r1.stringVal()) == false) goto L83;
        r1.nextToken();
        r10.accept(17);
        Type r17 = r10.getConfig().checkAutoType(r1.stringVal(), null, r1.getFeatures());
        if (r17 == null) goto L82;
        r11 = r17;
    L82:
        r10.accept(4);
        r10.accept(16);
    L83:
        r1.nextTokenWithColon(2);
        if (r1.token() != 2) goto L87;
        long r18 = r1.longValue();
        r1.nextToken();
        r5 = Long.valueOf(r18);
    L97:
        r10.accept(13);
        goto L104
    L87:
        throw new JSONException("syntax error : " + r1.tokenName());
    L89:
        throw new JSONException("syntax error");
    L91:
        if (r10.getResolveStatus() != 2) goto L102;
        r10.setResolveStatus(0);
        r10.accept(16);
        if (r1.token() != 4) goto L101;
        if ("val".equals(r1.stringVal()) == false) goto L99;
        r1.nextToken();
        r10.accept(17);
        r5 = r10.parse();
        goto L97
    L99:
        throw new JSONException("syntax error");
    L101:
        throw new JSONException("syntax error");
    L102:
        r5 = r10.parse();
        goto L104
    }
}
