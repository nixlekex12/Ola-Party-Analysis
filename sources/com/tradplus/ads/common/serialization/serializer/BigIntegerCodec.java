package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public class BigIntegerCodec implements ObjectSerializer, ObjectDeserializer {
    private static final BigInteger HIGH = null;
    private static final BigInteger LOW = null;
    public static final BigIntegerCodec instance = null;

    static {
        LOW = BigInteger.valueOf(-9007199254740991L);
        HIGH = BigInteger.valueOf(9007199254740991L);
        instance = new BigIntegerCodec();
    }

    public BigIntegerCodec() {
    }

    public static <T> T deserialze(DefaultJSONParser r3) {
        JSONLexer r0 = r3.lexer;
        if (r0.token() != 2) goto L10;
        String r4 = r0.numberString();
        r0.nextToken(16);
        if (r4.length() > 65535) goto L9;
        return (T) new BigInteger(r4);
    L9:
        throw new JSONException("decimal overflow");
    L10:
        Object r5 = r3.parse();
        if (r5 != null) goto L14;
        return null;
    L14:
        return (T) TypeUtils.castToBigInteger(r5);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r1, Type r2, Object r3) {
        return (T) deserialze(r1);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 2;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r2, Object r3, Object r4, Type r5, int r6) {
        SerializeWriter r7 = r2.out;
        if (r3 != null) goto L6;
        r7.writeNull(SerializerFeature.WriteNullNumberAsZero);
        return;
    L6:
        BigInteger r8 = (BigInteger) r3;
        String r9 = r8.toString();
        if (r9.length() >= 16) goto L9;
    L16:
        r7.write(r9);
        return;
    L9:
        if (SerializerFeature.isEnabled(r6, r7.features, SerializerFeature.BrowserCompatible) == false) goto L16;
        if (r8.compareTo(LOW) >= 0) goto L13;
    L14:
        r7.writeString(r9);
        return;
    L13:
        if (r8.compareTo(HIGH) <= 0) goto L16;
        goto L14
    }
}
