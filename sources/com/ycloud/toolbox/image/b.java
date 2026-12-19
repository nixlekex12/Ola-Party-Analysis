package com.ycloud.toolbox.image;

import android.graphics.Rect;
import com.ycloud.api.config.AspectRatioType;

/* JADX INFO: loaded from: classes5.dex */
public class b {

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[AspectRatioType.values().length];
            a = r0;
            r0[AspectRatioType.ASPECT_RATIO_4_3.ordinal()] = 1;     // Catch: NoSuchFieldError -> L8
        L12:
            a[AspectRatioType.ASPECT_RATIO_16_9.ordinal()] = 2;     // Catch: NoSuchFieldError -> L9
        L14:
            a[AspectRatioType.ASPECT_RATIO_1_1.ordinal()] = 3;     // Catch: NoSuchFieldError -> L10
        L18:
            a[AspectRatioType.ASPECT_RATIO_OTHER.ordinal()] = 4;     // Catch: NoSuchFieldError -> L11
            return;
        }
    }

    public static Rect a(int r13, int r14, AspectRatioType r15) {
        Rect r0 = new Rect(0, 0, r13, r14);
        float r2 = r13;
        float r3 = r14;
        float r4 = r2 / r3;
        if (r13 <= r14) goto L19;
        int r16 = a.a[r15.ordinal()];
        if (r16 == 1) goto L17;
        if (r16 == 2) goto L14;
        if (r16 == 3) goto L11;
        if (r16 != 4) goto L39;
    L25:
        r0.left = 0;
        r0.top = 0;
        r0.right = r13;
        r0.bottom = r14;
    L39:
        return r0;
    L11:
        if (Float.compare(r4, 1.0f) == 0) goto L39;
    L33:
        int r17 = (r13 - r14) / 2;
        r0.left += r17;
        r0.right -= r17;
        goto L39
    L14:
        if (Float.compare(r4, 1.7777778f) == 0) goto L39;
        float r5 = r2 / 1.7777778f;
    L37:
        r13 = (int) r5;
    L38:
        int r18 = (r14 - r13) / 2;
        r0.top += r18;
        r0.bottom -= r18;
        goto L39
    L17:
        if (Float.compare(r4, 1.3333334f) == 0) goto L39;
        float r6 = r3 * 1.3333334f;
    L32:
        r14 = (int) r6;
        goto L33
    L19:
        int r19 = a.a[r15.ordinal()];
        if (r19 == 1) goto L35;
        if (r19 == 2) goto L30;
        if (r19 == 3) goto L27;
        if (r19 == 4) goto L25;
    L27:
        if (Float.compare(r4, 1.0f) == 0) goto L39;
    L30:
        if (Float.compare(r4, 0.5625f) == 0) goto L39;
        r6 = r3 * 0.5625f;
        goto L32
    L35:
        if (Float.compare(r4, 0.75f) == 0) goto L39;
        r5 = r2 / 0.75f;
        goto L37
    }
}
