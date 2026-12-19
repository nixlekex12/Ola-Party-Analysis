package com.bytedance.adsdk.lottie.NB;

import android.graphics.Color;
import android.graphics.PointF;
import android.util.JsonReader;
import android.util.JsonToken;
import com.bytedance.component.sdk.annotation.ColorInt;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
class zM {

    /* JADX INFO: renamed from: com.bytedance.adsdk.lottie.NB.zM$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] pvs = null;

        static {
            int[] r0 = new int[JsonToken.values().length];
            pvs = r0;
            r0[JsonToken.NUMBER.ordinal()] = 1;     // Catch: NoSuchFieldError -> L7
        L10:
            pvs[JsonToken.BEGIN_ARRAY.ordinal()] = 2;     // Catch: NoSuchFieldError -> L8
        L12:
            pvs[JsonToken.BEGIN_OBJECT.ordinal()] = 3;     // Catch: NoSuchFieldError -> L9
            return;
        }
    }

    private static PointF Jd(JsonReader r4, float r5) throws IOException {
        r4.beginArray();
        float r0 = (float) r4.nextDouble();
        float r1 = (float) r4.nextDouble();
    L4:
        if (r4.peek() == JsonToken.END_ARRAY) goto L6;
        r4.skipValue();
        goto L4
    L6:
        r4.endArray();
        return new PointF(r0 * r5, r1 * r5);
    }

    private static PointF NB(JsonReader r4, float r5) throws IOException {
        r4.beginObject();
        float r0 = 0.0f;
        float r1 = 0.0f;
    L4:
        if (r4.hasNext() == false) goto L12;
        String r2 = r4.nextName();
        r2.hashCode();
        if (r2.equals("x") == false) goto L8;
        r0 = icD(r4);
        goto L4
    L8:
        if (r2.equals("y") == false) goto L9;
        r1 = icD(r4);
        goto L4
    L9:
        r4.skipValue();
        goto L4
    L12:
        r4.endObject();
        return new PointF(r0 * r5, r1 * r5);
    }

    static float icD(JsonReader r3) throws IOException {
        JsonToken r0 = r3.peek();
        int r1 = AnonymousClass1.pvs[r0.ordinal()];
        if (r1 == 1) goto L15;
        if (r1 != 2) goto L13;
        r3.beginArray();
        float r2 = (float) r3.nextDouble();
    L8:
        if (r3.hasNext() == false) goto L10;
        r3.skipValue();
        goto L8
    L10:
        r3.endArray();
        return r2;
    L13:
        throw new IllegalArgumentException("Unknown value for token of type ".concat(String.valueOf(r0)));
    L15:
        return (float) r3.nextDouble();
    }

    static PointF icD(JsonReader r2, float r3) throws IOException {
        int r0 = AnonymousClass1.pvs[r2.peek().ordinal()];
        if (r0 == 1) goto L15;
        if (r0 == 2) goto L13;
        if (r0 != 3) goto L11;
        return NB(r2, r3);
    L11:
        throw new IllegalArgumentException("Unknown point starts with " + r2.peek());
    L13:
        return Jd(r2, r3);
    L15:
        return vG(r2, r3);
    }

    @ColorInt
    static int pvs(JsonReader r6) throws IOException {
        r6.beginArray();
        int r0 = (int) (r6.nextDouble() * 255.0d);
        int r1 = (int) (r6.nextDouble() * 255.0d);
        int r2 = (int) (r6.nextDouble() * 255.0d);
    L4:
        if (r6.hasNext() == false) goto L6;
        r6.skipValue();
        goto L4
    L6:
        r6.endArray();
        return Color.argb(255, r0, r1, r2);
    }

    static List<PointF> pvs(JsonReader r3, float r4) throws IOException {
        ArrayList r0 = new ArrayList();
        r3.beginArray();
    L4:
        if (r3.peek() != JsonToken.BEGIN_ARRAY) goto L6;
        r3.beginArray();
        r0.add(icD(r3, r4));
        r3.endArray();
        goto L4
    L6:
        r3.endArray();
        return r0;
    }

    private static PointF vG(JsonReader r3, float r4) throws IOException {
        float r0 = (float) r3.nextDouble();
        float r1 = (float) r3.nextDouble();
    L4:
        if (r3.hasNext() == false) goto L7;
        r3.skipValue();
        goto L4
    L7:
        return new PointF(r0 * r4, r1 * r4);
    }
}
