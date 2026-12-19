package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.Feature;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes4.dex */
public class NumberDeserializer implements ObjectDeserializer {
    public static final NumberDeserializer instance = null;

    static {
        instance = new NumberDeserializer();
    }

    public NumberDeserializer() {
    }

    /* JADX WARN: Type inference failed for: r9v24, types: [T, java.math.BigDecimal] */
    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r9, Type r10, Object r11) {
        JSONLexer r3 = r9.lexer;
        if (r3.token() != 2) goto L43;
        if (r10 == Double.TYPE) goto L40;
        if (r10 == Double.class) goto L40;
        long r6 = r3.longValue();
        r3.nextToken(16);
        if (r10 == Short.TYPE) goto L33;
        if (r10 == Short.class) goto L33;
        if (r10 == Byte.TYPE) goto L25;
        if (r10 == Byte.class) goto L25;
        if (r6 < (-2147483648L)) goto L23;
        if (r6 > 2147483647L) goto L23;
        return (T) Integer.valueOf((int) r6);
    L23:
        return (T) Long.valueOf(r6);
    L25:
        if (r6 > 127) goto L31;
        if (r6 < (-128)) goto L31;
        return (T) Byte.valueOf((byte) r6);
    L31:
        throw new JSONException("short overflow : " + r6);
    L33:
        if (r6 > 32767) goto L39;
        if (r6 < (-32768)) goto L39;
        return (T) Short.valueOf((short) r6);
    L39:
        throw new JSONException("short overflow : " + r6);
    L40:
        String r12 = r3.numberString();
        r3.nextToken(16);
        return (T) Double.valueOf(Double.parseDouble(r12));
    L43:
        if (r3.token() != 3) goto L68;
        if (r10 == Double.TYPE) goto L65;
        if (r10 == Double.class) goto L65;
        if (r10 == Short.TYPE) goto L63;
        if (r10 == Short.class) goto L63;
        if (r10 == Byte.TYPE) goto L61;
        if (r10 == Byte.class) goto L61;
        ?? r13 = (T) r3.decimalValue();
        r3.nextToken(16);
        if (r3.isEnabled(Feature.UseBigDecimal) == false) goto L60;
        return r13;
    L60:
        return (T) Double.valueOf(r13.doubleValue());
    L61:
        BigDecimal r14 = r3.decimalValue();
        r3.nextToken(16);
        return (T) Byte.valueOf(TypeUtils.byteValue(r14));
    L63:
        BigDecimal r15 = r3.decimalValue();
        r3.nextToken(16);
        return (T) Short.valueOf(TypeUtils.shortValue(r15));
    L65:
        String r16 = r3.numberString();
        r3.nextToken(16);
        return (T) Double.valueOf(Double.parseDouble(r16));
    L68:
        if (r3.token() == 18) goto L70;
    L78:
        Object r17 = r9.parse();
        if (r17 != null) goto L82;
        return null;
    L82:
        if (r10 == Double.TYPE) goto L114;
        if (r10 == Double.class) goto L114;
        if (r10 == Short.TYPE) goto L112;
        if (r10 == Short.class) goto L112;
        if (r10 == Byte.TYPE) goto L110;
        if (r10 == Byte.class) goto L110;
        return (T) TypeUtils.castToBigDecimal(r17);
    L110:
        return (T) TypeUtils.castToByte(r17);
    L97:
        e = move-exception;
        throw new JSONException("parseByte error, field : " + r11, e);
    L112:
        return (T) TypeUtils.castToShort(r17);
    L102:
        e = move-exception;
        throw new JSONException("parseShort error, field : " + r11, e);
    L114:
        return (T) TypeUtils.castToDouble(r17);
    L107:
        e = move-exception;
        throw new JSONException("parseDouble error, field : " + r11, e);
    L70:
        if ("NaN".equals(r3.stringVal()) == false) goto L78;
        r3.nextToken();
        if (r10 != Double.class) goto L75;
        return (T) Double.valueOf(Double.NaN);
    L75:
        if (r10 == Float.class) goto L77;
        return null;
    L77:
        return (T) Float.valueOf(Float.NaN);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 2;
    }
}
