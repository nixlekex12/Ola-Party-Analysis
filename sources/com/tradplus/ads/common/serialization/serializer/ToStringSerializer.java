package com.tradplus.ads.common.serialization.serializer;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class ToStringSerializer implements ObjectSerializer {
    public static final ToStringSerializer instance = null;

    static {
        instance = new ToStringSerializer();
    }

    public ToStringSerializer() {
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        SerializeWriter r6 = r1.out;
        if (r2 != null) goto L6;
        r6.writeNull();
        return;
    L6:
        r6.writeString(r2.toString());
    }
}
