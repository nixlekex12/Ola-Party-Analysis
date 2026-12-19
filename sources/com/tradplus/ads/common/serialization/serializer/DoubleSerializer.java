package com.tradplus.ads.common.serialization.serializer;

import java.lang.reflect.Type;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes4.dex */
public class DoubleSerializer implements ObjectSerializer {
    public static final DoubleSerializer instance = null;
    private DecimalFormat decimalFormat;

    static {
        instance = new DoubleSerializer();
    }

    public DoubleSerializer() {
        this.decimalFormat = null;
    }

    public DoubleSerializer(String r2) {
        this(new DecimalFormat(r2));
    }

    public DoubleSerializer(DecimalFormat r1) {
        this.decimalFormat = r1;
    }

    @Override // com.tradplus.ads.common.serialization.serializer.ObjectSerializer
    public void write(JSONSerializer r1, Object r2, Object r3, Type r4, int r5) {
        SerializeWriter r6 = r1.out;
        if (r2 != null) goto L6;
        r6.writeNull(SerializerFeature.WriteNullNumberAsZero);
        return;
    L6:
        double r7 = ((Double) r2).doubleValue();
        if (Double.isNaN(r7) == false) goto L9;
    L15:
        r6.writeNull();
        return;
    L9:
        if (Double.isInfinite(r7) == true) goto L15;
        DecimalFormat r8 = this.decimalFormat;
        if (r8 != null) goto L14;
        r6.writeDouble(r7, true);
        return;
    L14:
        r6.write(r8.format(r7));
    }
}
