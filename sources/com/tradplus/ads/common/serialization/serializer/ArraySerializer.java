package com.tradplus.ads.common.serialization.serializer;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class ArraySerializer implements ObjectSerializer {
    private final ObjectSerializer compObjectSerializer;
    private final Class<?> componentType;

    public ArraySerializer(Class<?> r1, ObjectSerializer r2) {
        this.componentType = r1;
        this.compObjectSerializer = r2;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public final void write(JSONSerializer r10, Object r11, Object r12, Type r13, int r14) {
        SerializeWriter r15 = r10.out;
        if (r11 != null) goto L6;
        r15.writeNull(SerializerFeature.WriteNullListAsEmpty);
        return;
    L6:
        Object[] r16 = (Object[]) r11;
        int r0 = r16.length;
        SerialContext r1 = r10.context;
        int r2 = 0;
        r10.setContext(r1, r11, r12, 0);
        r15.append('[');     // Catch: Throwable -> L29
    L8:
        if (r2 >= r0) goto L26;
        if (r2 == 0) goto L11;
        r15.append(',');     // Catch: Throwable -> L29
    L11:
        Object r5 = r16[r2];     // Catch: Throwable -> L29
        if (r5 != null) goto L20;
        if (r15.isEnabled(SerializerFeature.WriteNullStringAsEmpty) == true) goto L16;
    L18:
        r15.append("null");     // Catch: Throwable -> L29
    L25:
        r2 = r2 + 1;     // Catch: Throwable -> L29
        goto L8
    L16:
        if ((r11 instanceof String[]) == false) goto L18;
        r15.writeString("");     // Catch: Throwable -> L29
        goto L25
    L20:
        if (r5.getClass() != this.componentType) goto L23;
        ObjectSerializer r17 = this.compObjectSerializer;     // Catch: Throwable -> L29
    L24:
        r17.write(r10, r5, Integer.valueOf(r2), null, 0);     // Catch: Throwable -> L29
        goto L25
    L23:
        r17 = r10.getObjectWriter(r5.getClass());     // Catch: Throwable -> L29
        goto L24
    L26:
        r15.append(']');     // Catch: Throwable -> L29
        r10.context = r1;
        return;
    L29:
        th = move-exception;
        r10.context = r1;
        throw th;
    }
}
