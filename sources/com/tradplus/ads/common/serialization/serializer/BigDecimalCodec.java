package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.math.BigDecimal;

/* JADX INFO: loaded from: classes4.dex */
public class BigDecimalCodec implements ObjectSerializer, ObjectDeserializer {
    static final BigDecimal HIGH = null;
    static final BigDecimal LOW = null;
    public static final BigDecimalCodec instance = null;

    static {
        LOW = BigDecimal.valueOf(-9007199254740991L);
        HIGH = BigDecimal.valueOf(9007199254740991L);
        instance = new BigDecimalCodec();
    }

    public BigDecimalCodec() {
    }

    public static <T> T deserialze(DefaultJSONParser r4) {
        JSONLexer r0 = r4.lexer;
        if (r0.token() != 2) goto L7;
    L4:
        T r5 = (T) r0.decimalValue();
        r0.nextToken(16);
        return r5;
    L7:
        if (r0.token() == 3) goto L4;
        Object r6 = r4.parse();
        if (r6 != null) goto L13;
        return null;
    L13:
        return (T) TypeUtils.castToBigDecimal(r6);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r3, Type r4, Object r5) {
        return (T) deserialze(r3);
    L4:
        e = move-exception;
        throw new JSONException("parseDecimal error, field : " + r5, e);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 2;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r3, Object r4, Object r5, Type r6, int r7) {
        SerializeWriter r8 = r3.out;
        if (r4 != null) goto L5;
        r8.writeNull(SerializerFeature.WriteNullNumberAsZero);
        return;
    L5:
        BigDecimal r9 = (BigDecimal) r4;
        int r10 = r9.scale();
        if (SerializerFeature.isEnabled(r7, r8.features, SerializerFeature.WriteBigDecimalAsPlain) == true) goto L8;
    L12:
        String r0 = r9.toString();
    L13:
        if (r10 == 0) goto L15;
    L24:
        r8.write(r0);
        if (r8.isEnabled(SerializerFeature.WriteClassName) == true) goto L27;
        return;
    L27:
        if (r6 != BigDecimal.class) goto L29;
        return;
    L29:
        if (r9.scale() != 0) goto L35;
        r8.write(46);
        return;
    L35:
        return;
    L15:
        if (r0.length() < 16) goto L24;
        if (SerializerFeature.isEnabled(r7, r8.features, SerializerFeature.BrowserCompatible) == false) goto L24;
        if (r9.compareTo(LOW) >= 0) goto L21;
    L22:
        r8.writeString(r0);
        return;
    L21:
        if (r9.compareTo(HIGH) <= 0) goto L24;
    L8:
        if (r10 < (-100)) goto L12;
        if (r10 >= 100) goto L12;
        r0 = r9.toPlainString();
        goto L13
    }
}
