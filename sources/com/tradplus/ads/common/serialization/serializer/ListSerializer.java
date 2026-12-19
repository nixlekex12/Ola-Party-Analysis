package com.tradplus.ads.common.serialization.serializer;

import com.tradplus.ads.common.serialization.util.TypeUtils;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class ListSerializer implements ObjectSerializer {
    public static final ListSerializer instance = null;

    static {
        instance = new ListSerializer();
    }

    public ListSerializer() {
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public final void write(JSONSerializer r22, Object r23, Object r24, Type r25, int r26) {
        SerializeWriter r1 = r22.out;
        SerializerFeature r2 = SerializerFeature.WriteClassName;
        if (r1.isEnabled(r2) == false) goto L5;
    L8:
        boolean r9 = true;
    L9:
        SerializeWriter r10 = r22.out;
        Type r3 = null;
        if (r9 == false) goto L12;
        r3 = TypeUtils.getCollectionItemType(r25);
    L12:
        Type r11 = r3;
        if (r23 != null) goto L16;
        r10.writeNull(SerializerFeature.WriteNullListAsEmpty);
        return;
    L16:
        List r12 = (List) r23;
        if (r12.size() != 0) goto L20;
        r10.append("[]");
        return;
    L20:
        SerialContext r13 = r22.context;
        r22.setContext(r13, r23, r24, 0);
        char r15 = ',';
        if (r10.isEnabled(SerializerFeature.PrettyFormat) == false) goto L40;
        r10.append('[');     // Catch: Throwable -> L80
        r22.incrementIndent();     // Catch: Throwable -> L80
        Iterator r14 = r12.iterator();     // Catch: Throwable -> L80
        int r16 = 0;
    L25:
        if (r14.hasNext() == false) goto L37;
        Object r5 = r14.next();     // Catch: Throwable -> L80
        if (r16 == 0) goto L29;
        r10.append(r15);     // Catch: Throwable -> L80
    L29:
        r22.println();     // Catch: Throwable -> L80
        if (r5 != null) goto L32;
        r22.out.writeNull();     // Catch: Throwable -> L80
    L36:
        r16 = r16 + 1;     // Catch: Throwable -> L80
        r15 = ',';
        goto L25
    L32:
        if (r22.containsReference(r5) == false) goto L34;
        r22.writeReference(r5);     // Catch: Throwable -> L80
        goto L36
    L34:
        ObjectSerializer r17 = r22.getObjectWriter(r5.getClass());     // Catch: Throwable -> L80
        r22.context = new SerialContext(r13, r23, r24, 0, 0);     // Catch: Throwable -> L80
        r17.write(r22, r5, Integer.valueOf(r16), r11, r26);     // Catch: Throwable -> L80
        goto L36
    L37:
        r22.decrementIdent();     // Catch: Throwable -> L80
        r22.println();     // Catch: Throwable -> L80
        r10.append(']');     // Catch: Throwable -> L80
        r22.context = r13;
        return;
    L40:
        char r0 = ']';
        r10.append('[');     // Catch: Throwable -> L80
        int r18 = r12.size();     // Catch: Throwable -> L80
        int r6 = 0;
    L42:
        if (r6 >= r18) goto L77;
        Object r7 = r12.get(r6);     // Catch: Throwable -> L80
        if (r6 == 0) goto L47;
        r10.append(',');     // Catch: Throwable -> L80
    L47:
        if (r7 != null) goto L50;
        r10.append("null");     // Catch: Throwable -> L80
    L49:
        r6 = r6;
        r9 = r9;
    L76:
        r6 = r6 + 1;     // Catch: Throwable -> L80
        r9 = r9;
        r0 = ']';
        goto L42
    L50:
        Class<?> r4 = r7.getClass();     // Catch: Throwable -> L80
        if (r4 != Integer.class) goto L54;
        r10.writeInt(((Integer) r7).intValue());     // Catch: Throwable -> L80
        goto L49
    L54:
        if (r4 != Long.class) goto L60;
        long r8 = ((Long) r7).longValue();     // Catch: Throwable -> L80
        if (r9 == false) goto L58;
        r10.writeLong(r8);     // Catch: Throwable -> L80
        r10.write(76);     // Catch: Throwable -> L80
        goto L49
    L58:
        r10.writeLong(r8);     // Catch: Throwable -> L80
        goto L49
    L60:
        if ((SerializerFeature.DisableCircularReferenceDetect.mask & r26) == 0) goto L63;
        ObjectSerializer r19 = r22.getObjectWriter(r7.getClass());     // Catch: Throwable -> L80
        Integer r20 = Integer.valueOf(r6);     // Catch: Throwable -> L80
        r6 = r6;
        r9 = r9;
        r7 = r7;
    L75:
        r19.write(r22, r7, r20, r11, r26);     // Catch: Throwable -> L80
        goto L76
    L63:
        if (r10.disableCircularReferenceDetect == true) goto L67;
        r22.context = new SerialContext(r13, r23, r24, 0, 0);     // Catch: Throwable -> L80
    L67:
        if (r22.containsReference(r7) == false) goto L69;
        r22.writeReference(r7);     // Catch: Throwable -> L80
        goto L76
    L69:
        ObjectSerializer r21 = r22.getObjectWriter(r7.getClass());     // Catch: Throwable -> L80
        if ((SerializerFeature.WriteClassName.mask & r26) != 0) goto L72;
    L74:
        r20 = Integer.valueOf(r6);     // Catch: Throwable -> L80
        r19 = r21;
        goto L75
    L72:
        if ((r21 instanceof JavaBeanSerializer) == false) goto L74;
        ((JavaBeanSerializer) r21).writeNoneASM(r22, r7, Integer.valueOf(r6), r11, r26);     // Catch: Throwable -> L80
        goto L76
    L77:
        r10.append(r0);     // Catch: Throwable -> L80
        r22.context = r13;
        return;
    L80:
        th = move-exception;
        r22.context = r13;
        throw th;
    L5:
        if (SerializerFeature.isEnabled(r26, r2) == true) goto L8;
        r9 = false;
        goto L9
    }
}
