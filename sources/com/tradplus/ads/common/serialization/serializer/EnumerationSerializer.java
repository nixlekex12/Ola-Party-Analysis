package com.tradplus.ads.common.serialization.serializer;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes4.dex */
public class EnumerationSerializer implements ObjectSerializer {
    public static EnumerationSerializer instance;

    static {
        instance = new EnumerationSerializer();
    }

    public EnumerationSerializer() {
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r10, Object r11, Object r12, Type r13, int r14) {
        SerializeWriter r15 = r10.out;
        if (r11 != null) goto L6;
        r15.writeNull(SerializerFeature.WriteNullListAsEmpty);
        return;
    L6:
        Type r0 = null;
        int r2 = 0;
        if (r15.isEnabled(SerializerFeature.WriteClassName) == true) goto L9;
    L11:
        Enumeration r16 = (Enumeration) r11;
        SerialContext r1 = r10.context;
        r10.setContext(r1, r11, r12, 0);
        r15.append('[');     // Catch: Throwable -> L25
    L14:
        if (r16.hasMoreElements() == false) goto L22;
        Object r5 = r16.nextElement();     // Catch: Throwable -> L25
        int r17 = r2 + 1;     // Catch: Throwable -> L25
        if (r2 == 0) goto L18;
        r15.append(',');     // Catch: Throwable -> L25
    L18:
        if (r5 != null) goto L20;
        r15.writeNull();     // Catch: Throwable -> L25
    L21:
        r2 = r17;
        goto L14
    L20:
        r10.getObjectWriter(r5.getClass()).write(r10, r5, Integer.valueOf(r17 - 1), r0, 0);     // Catch: Throwable -> L25
        goto L21
    L22:
        r15.append(']');     // Catch: Throwable -> L25
        r10.context = r1;
        return;
    L25:
        th = move-exception;
        r10.context = r1;
        throw th;
    L9:
        if ((r13 instanceof ParameterizedType) == false) goto L11;
        r0 = ((ParameterizedType) r13).getActualTypeArguments()[0];
        goto L11
    }
}
