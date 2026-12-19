package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ContextObjectDeserializer implements ObjectDeserializer {
    public ContextObjectDeserializer() {
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r7, Type r8, Object r9) {
        return (T) deserialze(r7, r8, r9, null, 0);
    }

    public abstract <T> T deserialze(DefaultJSONParser r1, Type r2, Object r3, String r4, int r5);
}
