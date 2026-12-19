package com.tradplus.ads.common.serialization.serializer;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class JSONObjectCodec implements ObjectSerializer {
    public static final JSONObjectCodec instance = null;

    static {
        instance = new JSONObjectCodec();
    }

    public JSONObjectCodec() {
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r8, Object r9, Object r10, Type r11, int r12) {
        SerializeWriter r0 = r8.out;
        MapSerializer r1 = MapSerializer.instance;
        Field r2 = r9.getClass().getDeclaredField("map");     // Catch: Exception -> L8
        if (Modifier.isPrivate(r2.getModifiers()) == false) goto L6;
        r2.setAccessible(true);     // Catch: Exception -> L8
    L6:
        r1.write(r8, r2.get(r9), r10, r11, r12);     // Catch: Exception -> L8
        return;
    L8:
        r0.writeNull();
    }
}
