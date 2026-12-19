package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSONArray;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

/* JADX INFO: loaded from: classes4.dex */
public class AtomicCodec implements ObjectSerializer, ObjectDeserializer {
    public static final AtomicCodec instance = null;

    static {
        instance = new AtomicCodec();
    }

    public AtomicCodec() {
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [T, java.util.concurrent.atomic.AtomicLongArray] */
    /* JADX WARN: Type inference failed for: r4v3, types: [T, java.util.concurrent.atomic.AtomicIntegerArray] */
    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r4, Type r5, Object r6) {
        if (r4.lexer.token() != 8) goto L6;
        r4.lexer.nextToken(16);
        return null;
    L6:
        JSONArray r7 = new JSONArray();
        r4.parseArray(r7);
        int r0 = 0;
        if (r5 != AtomicIntegerArray.class) goto L13;
        ?? r8 = (T) new AtomicIntegerArray(r7.size());
    L10:
        if (r0 >= r7.size()) goto L12;
        r8.set(r0, r7.getInteger(r0).intValue());
        r0 = r0 + 1;
        goto L10
    L12:
        return r8;
    L13:
        ?? r9 = (T) new AtomicLongArray(r7.size());
    L15:
        if (r0 >= r7.size()) goto L17;
        r9.set(r0, r7.getLong(r0).longValue());
        r0 = r0 + 1;
        goto L15
    L17:
        return r9;
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 14;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r4, Object r5, Object r6, Type r7, int r8) {
        SerializeWriter r9 = r4.out;
        if ((r5 instanceof AtomicInteger) == false) goto L7;
        r9.writeInt(((AtomicInteger) r5).get());
        return;
    L7:
        if ((r5 instanceof AtomicLong) == false) goto L11;
        r9.writeLong(((AtomicLong) r5).get());
        return;
    L11:
        if ((r5 instanceof AtomicBoolean) == true) goto L13;
        if (r5 != null) goto L21;
        r9.writeNull(SerializerFeature.WriteNullListAsEmpty);
        return;
    L21:
        int r0 = 0;
        if ((r5 instanceof AtomicIntegerArray) == false) goto L31;
        AtomicIntegerArray r10 = (AtomicIntegerArray) r5;
        int r11 = r10.length();
        r9.write(91);
    L24:
        if (r0 >= r11) goto L29;
        int r1 = r10.get(r0);
        if (r0 == 0) goto L28;
        r9.write(44);
    L28:
        r9.writeInt(r1);
        r0 = r0 + 1;
        goto L24
    L29:
        r9.write(93);
        return;
    L31:
        AtomicLongArray r12 = (AtomicLongArray) r5;
        int r13 = r12.length();
        r9.write(91);
    L32:
        if (r0 >= r13) goto L37;
        long r2 = r12.get(r0);
        if (r0 == 0) goto L36;
        r9.write(44);
    L36:
        r9.writeLong(r2);
        r0 = r0 + 1;
        goto L32
    L37:
        r9.write(93);
        return;
    L13:
        if (((AtomicBoolean) r5).get() == false) goto L15;
        String r14 = "true";
    L16:
        r9.append(r14);
        return;
    L15:
        r14 = "false";
        goto L16
    }
}
