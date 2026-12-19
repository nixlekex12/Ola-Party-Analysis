package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.parser.DefaultJSONParser;
import com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer;
import java.lang.ref.Reference;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public class ReferenceCodec implements ObjectSerializer, ObjectDeserializer {
    public static final ReferenceCodec instance = null;

    static {
        instance = new ReferenceCodec();
    }

    public ReferenceCodec() {
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public <T> T deserialze(DefaultJSONParser r2, Type r3, Object r4) {
        ParameterizedType r5 = (ParameterizedType) r3;
        Object r6 = r2.parseObject(r5.getActualTypeArguments()[0]);
        Type r7 = r5.getRawType();
        if (r7 != AtomicReference.class) goto L7;
        return (T) new AtomicReference(r6);
    L7:
        if (r7 != WeakReference.class) goto L11;
        return (T) new WeakReference(r6);
    L11:
        if (r7 != SoftReference.class) goto L15;
        return (T) new SoftReference(r6);
    L15:
        throw new UnsupportedOperationException(r7.toString());
    }

    @Override // com.tradplus.ads.common.serialization.parser.deserializer.ObjectDeserializer
    public int getFastMatchToken() {
        return 12;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        if ((r2 instanceof AtomicReference) == false) goto L5;
        Object r6 = ((AtomicReference) r2).get();
    L6:
        r1.write(r6);
        return;
    L5:
        r6 = ((Reference) r2).get();
        goto L6
    }
}
