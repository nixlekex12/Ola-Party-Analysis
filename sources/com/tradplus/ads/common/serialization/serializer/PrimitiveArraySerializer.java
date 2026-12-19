package com.tradplus.ads.common.serialization.serializer;

import java.lang.reflect.Type;

/* JADX INFO: loaded from: classes4.dex */
public class PrimitiveArraySerializer implements ObjectSerializer {
    public static PrimitiveArraySerializer instance;

    static {
        instance = new PrimitiveArraySerializer();
    }

    public PrimitiveArraySerializer() {
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public final void write(JSONSerializer r4, Object r5, Object r6, Type r7, int r8) {
        SerializeWriter r9 = r4.out;
        if (r5 != null) goto L6;
        r9.writeNull(SerializerFeature.WriteNullListAsEmpty);
        return;
    L6:
        int r0 = 0;
        if ((r5 instanceof int[]) == false) goto L17;
        int[] r10 = (int[]) r5;
        r9.write(91);
    L10:
        if (r0 >= r10.length) goto L14;
        if (r0 == 0) goto L13;
        r9.write(44);
    L13:
        r9.writeInt(r10[r0]);
        r0 = r0 + 1;
        goto L10
    L14:
        r9.write(93);
        return;
    L17:
        if ((r5 instanceof short[]) == false) goto L27;
        short[] r11 = (short[]) r5;
        r9.write(91);
    L20:
        if (r0 >= r11.length) goto L24;
        if (r0 == 0) goto L23;
        r9.write(44);
    L23:
        r9.writeInt(r11[r0]);
        r0 = r0 + 1;
        goto L20
    L24:
        r9.write(93);
        return;
    L27:
        if ((r5 instanceof long[]) == false) goto L37;
        long[] r12 = (long[]) r5;
        r9.write(91);
    L30:
        if (r0 >= r12.length) goto L34;
        if (r0 == 0) goto L33;
        r9.write(44);
    L33:
        r9.writeLong(r12[r0]);
        r0 = r0 + 1;
        goto L30
    L34:
        r9.write(93);
        return;
    L37:
        if ((r5 instanceof boolean[]) == false) goto L47;
        boolean[] r13 = (boolean[]) r5;
        r9.write(91);
    L40:
        if (r0 >= r13.length) goto L44;
        if (r0 == 0) goto L43;
        r9.write(44);
    L43:
        r9.write(r13[r0]);
        r0 = r0 + 1;
        goto L40
    L44:
        r9.write(93);
        return;
    L47:
        if ((r5 instanceof float[]) == false) goto L61;
        float[] r14 = (float[]) r5;
        r9.write(91);
    L50:
        if (r0 >= r14.length) goto L58;
        if (r0 == 0) goto L53;
        r9.write(44);
    L53:
        float r15 = r14[r0];
        if (Float.isNaN(r15) == false) goto L56;
        r9.writeNull();
    L57:
        r0 = r0 + 1;
        goto L50
    L56:
        r9.append(Float.toString(r15));
        goto L57
    L58:
        r9.write(93);
        return;
    L61:
        if ((r5 instanceof double[]) == false) goto L75;
        double[] r16 = (double[]) r5;
        r9.write(91);
    L64:
        if (r0 >= r16.length) goto L72;
        if (r0 == 0) goto L67;
        r9.write(44);
    L67:
        double r1 = r16[r0];
        if (Double.isNaN(r1) == false) goto L70;
        r9.writeNull();
    L71:
        r0 = r0 + 1;
        goto L64
    L70:
        r9.append(Double.toString(r1));
        goto L71
    L72:
        r9.write(93);
        return;
    L75:
        if ((r5 instanceof byte[]) == false) goto L78;
        r9.writeByteArray((byte[]) r5);
        return;
    L78:
        r9.writeString((char[]) r5);
    }
}
