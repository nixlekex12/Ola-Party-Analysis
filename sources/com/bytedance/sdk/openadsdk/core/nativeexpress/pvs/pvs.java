package com.bytedance.sdk.openadsdk.core.nativeexpress.pvs;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.Pj;

/* JADX INFO: loaded from: classes2.dex */
public class pvs {
    public static float icD(Context r1) {
        return Pj.vG(r1, Pj.Wyp(r1));
    }

    public static float pvs(Context r1) {
        return Pj.vG(r1, Pj.Mxy(r1));
    }

    @NonNull
    public static Pair<Float, Float> pvs(Window r6, int r7) {
        View r2 = r6.getDecorView();
        float[] r1 = {r2.getWidth() - (r2.getPaddingLeft() * 2), r2.getHeight() - (r2.getPaddingTop() * 2)};
        r1[0] = Pj.vG(r6.getContext(), r1[0]);
        float r0 = Pj.vG(r6.getContext(), r1[1]);
        r1[1] = r0;
        if (r1[0] >= 10.0f) goto L5;
    L6:
        r1 = pvs(r6.getContext(), Pj.vG(r6.getContext(), Pj.pvs()), r7);
    L7:
        float r8 = Math.max(r1[0], r1[1]);
        float r3 = Math.min(r1[0], r1[1]);
        if (r7 != 1) goto L10;
        r1[0] = r3;
        r1[1] = r8;
    L12:
        return new Pair(Float.valueOf(r1[0]), Float.valueOf(r1[1]));
    L10:
        r1[0] = r8;
        r1[1] = r3;
        goto L12
    L5:
        if (r0 >= 10.0f) goto L7;
        goto L6
    }

    private static float[] pvs(Context r5, int r6, int r7) {
        float r0 = pvs(r5);
        float r8 = icD(r5);
        if (r7 != 1) goto L5;
        boolean r3 = true;
    L7:
        if (r0 <= r8) goto L9;
        boolean r4 = true;
    L10:
        if (r3 == r4) goto L12;
        float r1 = r0 + r8;
        r8 = r1 - r8;
        r0 = r1 - r8;
    L12:
        float r9 = r6;
        if (r7 != 1) goto L15;
        r0 = r0 - r9;
    L17:
        return new float[]{r8, r0};
    L15:
        r8 = r8 - r9;
        goto L17
    L9:
        r4 = false;
        goto L10
    L5:
        r3 = false;
        goto L7
    }
}
