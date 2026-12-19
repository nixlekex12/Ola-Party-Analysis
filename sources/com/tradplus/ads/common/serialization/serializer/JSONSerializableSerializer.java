package com.tradplus.ads.common.serialization.serializer;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class JSONSerializableSerializer implements ObjectSerializer {
    public static JSONSerializableSerializer instance;

    static {
        instance = new JSONSerializableSerializer();
    }

    public JSONSerializableSerializer() {
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        JSONSerializable r6 = (JSONSerializable) r2;
        if (r6 != null) goto L6;
        r1.writeNull();
        return;
    L6:
        r6.write(r1, r3, r4, r5);
    }
}
