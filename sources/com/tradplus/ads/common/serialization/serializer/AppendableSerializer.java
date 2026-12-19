package com.tradplus.ads.common.serialization.serializer;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class AppendableSerializer implements ObjectSerializer {
    public static final AppendableSerializer instance = null;

    static {
        instance = new AppendableSerializer();
    }

    public AppendableSerializer() {
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        if (r2 != null) goto L5;
        r1.out.writeNull(SerializerFeature.WriteNullStringAsEmpty);
        return;
    L5:
        r1.write(r2.toString());
    }
}
