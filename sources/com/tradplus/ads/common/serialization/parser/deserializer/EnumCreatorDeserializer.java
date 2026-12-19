package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.JSONException;
import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class EnumCreatorDeserializer implements ObjectDeserializer {
    private final Method creator;
    private final Class paramType;

    public EnumCreatorDeserializer(Method r2) {
        this.creator = r2;
        this.paramType = r2.getParameterTypes()[0];
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r4, Type r5, Object r6) {
        Object r7 = r4.parseObject(this.paramType);
        return (T) this.creator.invoke(null, new Object[]{r7});
    L8:
        e = move-exception;
        throw new JSONException("parse enum error", e);
    L5:
        e = move-exception;
        throw new JSONException("parse enum error", e);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 0;
    }
}
