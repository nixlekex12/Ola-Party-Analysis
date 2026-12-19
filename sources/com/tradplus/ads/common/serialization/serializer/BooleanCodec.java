package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class BooleanCodec implements ObjectSerializer, ObjectDeserializer {
    public static final BooleanCodec instance = null;

    static {
        instance = new BooleanCodec();
    }

    public BooleanCodec() {
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r5, Type r6, Object r7) {
        JSONLexer r0 = r5.lexer;
    L25:
        e = move-exception;
        throw new JSONException("parseBoolean error, field : " + r7, e);
    L4:
        if (r0.token() != 6) goto L7;
        r0.nextToken(16);     // Catch: Exception -> L25
    L13:
        Object r8 = (T) Boolean.TRUE;
    L21:
        if (r6 == AtomicBoolean.class) goto L23;
        return (T) r8;
    L23:
        return (T) new AtomicBoolean(((Boolean) r8).booleanValue());
    L7:
        if (r0.token() != 7) goto L10;
        r0.nextToken(16);     // Catch: Exception -> L25
    L14:
        r8 = (T) Boolean.FALSE;
        goto L21
    L10:
        if (r0.token() != 2) goto L15;
        int r9 = r0.intValue();     // Catch: Exception -> L25
        r0.nextToken(16);     // Catch: Exception -> L25
        if (r9 != 1) goto L14;
    L15:
        Object r10 = r5.parse();     // Catch: Exception -> L25
        if (r10 != null) goto L19;
        return null;
    L19:
        r8 = (T) TypeUtils.castToBoolean(r10);
        goto L21
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 6;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        SerializeWriter r6 = r1.out;
        Boolean r7 = (Boolean) r2;
        if (r7 != null) goto L7;
        r6.writeNull(SerializerFeature.WriteNullBooleanAsFalse);
        return;
    L7:
        if (r7.booleanValue() == false) goto L9;
        String r8 = "true";
    L10:
        r6.write(r8);
        return;
    L9:
        r8 = "false";
        goto L10
    }
}
