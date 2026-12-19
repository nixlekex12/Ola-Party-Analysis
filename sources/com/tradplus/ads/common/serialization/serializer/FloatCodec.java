package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.JSONLexer;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.text.DecimalFormat;
import java.text.NumberFormat;

/* JADX INFO: loaded from: classes4.dex */
public class FloatCodec implements ObjectSerializer, ObjectDeserializer {
    public static FloatCodec instance;
    private NumberFormat decimalFormat;

    static {
        instance = new FloatCodec();
    }

    public FloatCodec() {
    }

    public FloatCodec(String r2) {
        this(new DecimalFormat(r2));
    }

    public FloatCodec(DecimalFormat r1) {
        this.decimalFormat = r1;
    }

    public static <T> T deserialze(DefaultJSONParser r4) {
        JSONLexer r0 = r4.lexer;
        if (r0.token() != 2) goto L8;
        String r5 = r0.numberString();
        r0.nextToken(16);
        float r6 = Float.parseFloat(r5);
    L6:
        return (T) Float.valueOf(r6);
    L8:
        if (r0.token() != 3) goto L10;
        r6 = r0.floatValue();
        r0.nextToken(16);
        goto L6
    L10:
        Object r7 = r4.parse();
        if (r7 != null) goto L15;
        return null;
    L15:
        return (T) TypeUtils.castToFloat(r7);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r3, Type r4, Object r5) {
        return (T) deserialze(r3);
    L4:
        e = move-exception;
        throw new JSONException("parseLong error, field : " + r5, e);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 2;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        SerializeWriter r6 = r1.out;
        if (r2 != null) goto L6;
        r6.writeNull(SerializerFeature.WriteNullNumberAsZero);
        return;
    L6:
        float r7 = ((Float) r2).floatValue();
        NumberFormat r8 = this.decimalFormat;
        if (r8 == null) goto L9;
        r6.write(r8.format(r7));
        return;
    L9:
        r6.writeFloat(r7, true);
    }
}
