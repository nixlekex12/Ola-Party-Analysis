package com.bytedance.adsdk.lottie.NB;

import android.graphics.Color;
import android.util.JsonReader;
import android.util.JsonToken;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class yiw implements SE<Integer> {
    public static final yiw pvs = null;

    static {
        pvs = new yiw();
    }

    private yiw() {
    }

    @Override // com.bytedance.adsdk.lottie.NB.SE
    public /* synthetic */ Integer icD(JsonReader r1, float r2) throws IOException {
        return pvs(r1, r2);
    }

    public Integer pvs(JsonReader r12, float r13) throws IOException {
        if (r12.peek() != JsonToken.BEGIN_ARRAY) goto L5;
        boolean r14 = true;
    L6:
        if (r14 == false) goto L8;
        r12.beginArray();
    L8:
        double r0 = r12.nextDouble();
        double r2 = r12.nextDouble();
        double r4 = r12.nextDouble();
        if (r12.peek() != JsonToken.NUMBER) goto L11;
        double r6 = r12.nextDouble();
    L12:
        if (r14 == false) goto L15;
        r12.endArray();
    L15:
        if (r0 > 1.0d) goto L24;
        if (r2 > 1.0d) goto L24;
        if (r4 > 1.0d) goto L24;
        r0 = r0 * 255.0d;
        r2 = r2 * 255.0d;
        r4 = r4 * 255.0d;
        if (r6 > 1.0d) goto L24;
        r6 = r6 * 255.0d;
    L24:
        return Integer.valueOf(Color.argb((int) r6, (int) r0, (int) r2, (int) r4));
    L11:
        r6 = 1.0d;
        goto L12
    L5:
        r14 = false;
        goto L6
    }
}
