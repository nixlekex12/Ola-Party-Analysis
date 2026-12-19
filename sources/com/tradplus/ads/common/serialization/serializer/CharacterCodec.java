package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class CharacterCodec implements ObjectSerializer, ObjectDeserializer {
    public static final CharacterCodec instance = null;

    static {
        instance = new CharacterCodec();
    }

    public CharacterCodec() {
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r1, Type r2, Object r3) {
        Object r4 = r1.parse();
        if (r4 != null) goto L6;
        return null;
    L6:
        return (T) TypeUtils.castToChar(r4);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 4;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        SerializeWriter r6 = r1.out;
        Character r7 = (Character) r2;
        if (r7 != null) goto L7;
        r6.writeString("");
        return;
    L7:
        if (r7.charValue() != 0) goto L9;
        String r8 = "\u0000";
    L10:
        r6.writeString(r8);
        return;
    L9:
        r8 = r7.toString();
        goto L10
    }
}
