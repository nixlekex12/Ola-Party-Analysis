package com.bytedance.adsdk.lottie.NB;

import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class Gp implements SE<PointF> {
    public static final Gp pvs = null;

    static {
        pvs = new Gp();
    }

    private Gp() {
    }

    @Override // com.bytedance.adsdk.lottie.NB.SE
    public /* synthetic */ PointF icD(JsonReader r1, float r2) throws IOException {
        return pvs(r1, r2);
    }

    public PointF pvs(JsonReader r5, float r6) throws IOException {
        JsonToken r0 = r5.peek();
        if (r0 != JsonToken.BEGIN_ARRAY) goto L7;
        return zM.icD(r5, r6);
    L7:
        if (r0 != JsonToken.BEGIN_OBJECT) goto L11;
        return zM.icD(r5, r6);
    L11:
        if (r0 != JsonToken.NUMBER) goto L18;
        PointF r1 = new PointF(((float) r5.nextDouble()) * r6, ((float) r5.nextDouble()) * r6);
    L14:
        if (r5.hasNext() == false) goto L16;
        r5.skipValue();
        goto L14
    L16:
        return r1;
    L18:
        throw new IllegalArgumentException("Cannot convert json to point. Next token is ".concat(String.valueOf(r0)));
    }
}
