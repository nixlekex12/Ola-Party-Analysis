package com.inmobi.media;

import android.graphics.Point;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class ne {
    @JvmStatic
    @Nullable
    public static final oe a(@NotNull t9 r26, @NotNull o8 r27) {
        Intrinsics.checkNotNullParameter(r26, "videoAsset");
        Intrinsics.checkNotNullParameter(r27, "asset");
        ve r1 = r26.b();
        Point r0 = r27.d.a;
        oe r2 = null;
        if (r1 != null) goto L5;
        List<oe> r3 = null;
    L6:
        float r4 = w3.a.d().c;
        double r5 = r0.y / r4;
        double r6 = r0.x / r4;
        double r8 = r6 / r5;
        double r10 = r6 * r5;
        double r12 = -1.0d;
        double r14 = 0.0d;
        if (r3 == null) goto L46;
        Iterator r7 = r3.iterator();
    L11:
        if (r7.hasNext() == false) goto L46;
        oe r9 = (oe) r7.next();
        int r11 = r9.b;
        r7 = r7;
        double r13 = r9.a;
        oe r16 = r2;
        double r15 = r11;
        if (r8 <= (r13 / r15)) goto L15;
        double r19 = (r5 / r15) * r13;
        double r17 = r5;
    L17:
        if (r15 < (r17 * 0.33d)) goto L18;
        if (r13 < (0.33d * r19)) goto L18;
        double r18 = r19 * r17;
        if (r18 <= (0.5d * r10)) goto L18;
        if (r18 <= r12) goto L29;
        r14 = r15 / r17;
        r2 = r9;
        r12 = r18;
        goto L11
    L29:
        if (r18 != r12) goto L31;
        boolean r20 = true;
    L32:
        if (r20 == false) goto L18;
        float r21 = w3.a.d().c;
        double r22 = r15 / r17;
        double r110 = r5;
        if (r22 > r14) goto L36;
    L37:
        double r23 = r21;
        if (r14 <= r23) goto L44;
        if (r22 >= r14) goto L44;
        if (r22 <= r23) goto L44;
    L43:
        r14 = r22;
        r5 = r110;
        r2 = r9;
    L44:
        r2 = r16;
        r5 = r110;
        goto L11
    L36:
        if (r14 < r21) goto L43;
    L31:
        r20 = false;
    L18:
        r110 = r5;
        goto L44
    L15:
        r17 = (r6 / r13) * r15;
        r19 = r6;
    L46:
        return r2;
    L5:
        r3 = r1.b();
        goto L6
    }
}
