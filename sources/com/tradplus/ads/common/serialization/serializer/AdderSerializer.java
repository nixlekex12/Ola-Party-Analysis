package com.tradplus.ads.common.serialization.serializer;

import java.lang.reflect.Type;
import java.util.concurrent.atomic.DoubleAdder;
import java.util.concurrent.atomic.LongAdder;

/* JADX INFO: loaded from: classes4.dex */
public class AdderSerializer implements ObjectSerializer {
    public static final AdderSerializer instance = null;

    static {
        instance = new AdderSerializer();
    }

    public AdderSerializer() {
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r2, Object r3, Object r4, Type r5, int r6) {
        SerializeWriter r7 = r2.out;
        if ((r3 instanceof LongAdder) == false) goto L7;
        r7.writeFieldValue('{', "value", a.a((LongAdder) r3));
    L5:
        r7.write(125);
        return;
    L7:
        if ((r3 instanceof DoubleAdder) == false) goto L10;
        r7.writeFieldValue('{', "value", b.a((DoubleAdder) r3));
        goto L5
    }
}
