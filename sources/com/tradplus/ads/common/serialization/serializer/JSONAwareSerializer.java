package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.JSONAware;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class JSONAwareSerializer implements ObjectSerializer {
    public static JSONAwareSerializer instance;

    static {
        instance = new JSONAwareSerializer();
    }

    public JSONAwareSerializer() {
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        SerializeWriter r6 = r1.out;
        if (r2 != null) goto L6;
        r6.writeNull();
        return;
    L6:
        r6.write(((JSONAware) r2).toJSONString());
    }
}
