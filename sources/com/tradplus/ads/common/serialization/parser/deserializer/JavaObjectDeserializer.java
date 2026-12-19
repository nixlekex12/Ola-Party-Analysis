package com.tradplus.ads.common.serialization.parser.deserializer;

import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.io.Closeable;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class JavaObjectDeserializer implements ObjectDeserializer {
    public static final JavaObjectDeserializer instance = null;

    static {
        instance = new JavaObjectDeserializer();
    }

    public JavaObjectDeserializer() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r2, Type r3, Object r4) {
        if ((r3 instanceof GenericArrayType) == false) goto L10;
        Type r5 = ((GenericArrayType) r3).getGenericComponentType();
        if ((r5 instanceof TypeVariable) == false) goto L7;
        r5 = ((TypeVariable) r5).getBounds()[0];
    L7:
        ArrayList r6 = new ArrayList();
        r2.parseArray(r5, r6);
        T r7 = (T) ((Object[]) Array.newInstance(TypeUtils.getRawClass(r5), r6.size()));
        r6.toArray(r7);
        return r7;
    L10:
        if ((r3 instanceof Class) == false) goto L24;
        if (r3 == Object.class) goto L24;
        if (r3 == Serializable.class) goto L24;
        if (r3 == Cloneable.class) goto L24;
        if (r3 == Closeable.class) goto L24;
        if (r3 == Comparable.class) goto L24;
        return (T) r2.parseObject(r3);
    L24:
        return (T) r2.parse(r4);
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }
}
