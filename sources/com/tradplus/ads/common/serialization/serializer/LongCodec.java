package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.JSONObject;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes4.dex */
public class LongCodec implements ObjectSerializer, ObjectDeserializer {
    public static LongCodec instance;

    static {
        instance = new LongCodec();
    }

    public LongCodec() {
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r5, Type r6, Object r7) {
        JSONLexer r0 = r5.lexer;
        int r1 = r0.token();     // Catch: Exception -> L20
        if (r1 != 2) goto L7;
        long r2 = r0.longValue();     // Catch: Exception -> L20
        r0.nextToken(16);     // Catch: Exception -> L20
        Object r8 = (T) Long.valueOf(r2);
    L17:
        if (r6 == AtomicLong.class) goto L19;
        return (T) r8;
    L19:
        return (T) new AtomicLong(((Long) r8).longValue());
    L7:
        if (r1 != 3) goto L10;
        r8 = (T) Long.valueOf(TypeUtils.longValue(r0.decimalValue()));
        r0.nextToken(16);     // Catch: Exception -> L20
        goto L17
    L10:
        if (r1 != 12) goto L12;
        JSONObject r3 = new JSONObject(true);     // Catch: Exception -> L20
        r5.parseObject(r3);     // Catch: Exception -> L20
        r8 = (T) TypeUtils.castToLong(r3);
    L13:
        if (r8 != null) goto L17;
        return null;
    L12:
        r8 = TypeUtils.castToLong(r5.parse());     // Catch: Exception -> L20
    L20:
        e = move-exception;
        throw new JSONException("parseLong error, field : " + r7, e);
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
        long r9 = ((Long) r4).longValue();
        r8.writeLong(r9);
        if (r8.isEnabled(SerializerFeature.WriteClassName) == true) goto L8;
        return;
    L8:
        if (r9 <= 2147483647L) goto L10;
        return;
    L10:
        if (r9 >= (-2147483648L)) goto L12;
        return;
    L12:
        if (r6 != Long.class) goto L14;
        return;
    L14:
        if (r6 == Long.TYPE) goto L22;
        r8.write(76);
        return;
    }
}
