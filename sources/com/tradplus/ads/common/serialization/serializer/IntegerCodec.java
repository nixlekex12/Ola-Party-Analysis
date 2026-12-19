package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.JSONObject;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class IntegerCodec implements ObjectSerializer, ObjectDeserializer {
    public static IntegerCodec instance;

    static {
        instance = new IntegerCodec();
    }

    public IntegerCodec() {
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r5, Type r6, Object r7) {
        JSONLexer r0 = r5.lexer;
        int r1 = r0.token();
        if (r1 != 8) goto L28;
        r0.nextToken(16);
        return null;
    L28:
        if (r1 != 2) goto L12;
        int r8 = r0.intValue();     // Catch: Exception -> L9
        r0.nextToken(16);     // Catch: Exception -> L9
        Object r9 = (T) Integer.valueOf(r8);
    L18:
        r7 = AtomicInteger.class;
        if (r6 == r7) goto L21;
        return (T) r9;
    L21:
        return (T) new AtomicInteger(((Integer) r9).intValue());
    L12:
        if (r1 != 3) goto L15;
        r9 = (T) Integer.valueOf(TypeUtils.intValue(r0.decimalValue()));
        r0.nextToken(16);     // Catch: Exception -> L9
        goto L18
    L15:
        if (r1 != 12) goto L17;
        JSONObject r2 = new JSONObject(true);     // Catch: Exception -> L9
        r5.parseObject(r2);     // Catch: Exception -> L9
        r9 = (T) TypeUtils.castToInt(r2);
        goto L18
    L17:
        r9 = (T) TypeUtils.castToInt(r5.parse());
    L9:
        e = move-exception;
        String r10 = "parseInt error";
        if (r7 == null) goto L27;
        r10 = "parseInt error, field : " + r7;
    L27:
        throw new JSONException(r10, e);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 2;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        SerializeWriter r6 = r1.out;
        Number r7 = (Number) r2;
        if (r7 != null) goto L7;
        r6.writeNull(SerializerFeature.WriteNullNumberAsZero);
        return;
    L7:
        if ((r2 instanceof Long) == false) goto L9;
        r6.writeLong(r7.longValue());
    L11:
        if (r6.isEnabled(SerializerFeature.WriteClassName) == false) goto L19;
        Class<?> r8 = r7.getClass();
        if (r8 != Byte.class) goto L17;
        int r9 = 66;
    L15:
        r6.write(r9);
        return;
    L17:
        if (r8 != Short.class) goto L21;
        r9 = 83;
        goto L15
    L21:
        return;
    L19:
        return;
    L9:
        r6.writeInt(r7.intValue());
        goto L11
    }
}
