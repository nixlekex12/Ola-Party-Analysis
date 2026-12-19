package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class StringCodec implements ObjectSerializer, ObjectDeserializer {
    public static StringCodec instance;

    static {
        instance = new StringCodec();
    }

    public StringCodec() {
    }

    public static <T> T deserialze(DefaultJSONParser r4) {
        JSONLexer r0 = r4.getLexer();
        if (r0.token() != 4) goto L8;
        T r5 = (T) r0.stringVal();
    L5:
        r0.nextToken(16);
        return r5;
    L8:
        if (r0.token() != 2) goto L10;
        r5 = (T) r0.numberString();
        goto L5
    L10:
        Object r6 = r4.parse();
        if (r6 != null) goto L15;
        return null;
    L15:
        return (T) r6.toString();
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r4, Type r5, Object r6) {
        if (r5 != StringBuffer.class) goto L14;
        JSONLexer r7 = r4.lexer;
        if (r7.token() != 4) goto L8;
        String r8 = r7.stringVal();
        r7.nextToken(16);
        return (T) new StringBuffer(r8);
    L8:
        Object r9 = r4.parse();
        if (r9 != null) goto L12;
        return null;
    L12:
        return (T) new StringBuffer(r9.toString());
    L14:
        if (r5 != StringBuilder.class) goto L25;
        JSONLexer r10 = r4.lexer;
        if (r10.token() != 4) goto L19;
        String r11 = r10.stringVal();
        r10.nextToken(16);
        return (T) new StringBuilder(r11);
    L19:
        Object r12 = r4.parse();
        if (r12 != null) goto L23;
        return null;
    L23:
        return (T) new StringBuilder(r12.toString());
    L25:
        return (T) deserialze(r4);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 4;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        write(r1, (String) r2);
    }

    public void write(JSONSerializer r1, String r2) {
        SerializeWriter r3 = r1.out;
        if (r2 != null) goto L6;
        r3.writeNull(SerializerFeature.WriteNullStringAsEmpty);
        return;
    L6:
        r3.writeString(r2);
    }
}
