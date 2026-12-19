package com.yy.hiyo.camera.album.gestures;

import android.graphics.Matrix;
import androidx.annotation.Size;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    @NotNull
    public static final e a = null;

    @NotNull
    private static final Matrix b = null;

    @NotNull
    private static final Matrix c = null;

    static {
        a = new e();
        b = new Matrix();
        c = new Matrix();
    }

    private e() {
    }

    private final float b(float r1, float r2, float r3) {
        return r1 + ((r2 - r1) * r3);
    }

    public final void a(@Size @NotNull float[] r2, @NotNull j r3, @NotNull j r4) {
        Intrinsics.checkNotNullParameter(r2, "point");
        Intrinsics.checkNotNullParameter(r3, "initialState");
        Intrinsics.checkNotNullParameter(r4, "finalState");
        Matrix r0 = b;
        r3.b(r0);
        Matrix r5 = c;
        r0.invert(r5);
        r5.mapPoints(r2);
        r4.b(r0);
        r0.mapPoints(r2);
    }

    public final void c(@NotNull j r6, @NotNull j r7, float r8, float r9, @NotNull j r10, float r11, float r12, float r13) {
        Intrinsics.checkNotNullParameter(r6, "out");
        Intrinsics.checkNotNullParameter(r7, "start");
        Intrinsics.checkNotNullParameter(r10, "end");
        r6.j(r7);
        j.a r0 = j.g;
        if (r0.b(r7.f(), r10.f()) == true) goto L5;
        r6.o(b(r7.f(), r10.f(), r13), r8, r9);
    L5:
        float r14 = r7.c();
        float r15 = r10.c();
        float r1 = Float.NaN;
        if (Math.abs(r14 - r15) > 180.0f) goto L11;
        if (r0.b(r14, r15) == true) goto L20;
    L9:
        r1 = b(r14, r15, r13);
    L20:
        if (Float.isNaN(r1) == true) goto L22;
        r6.h(r1, r8, r9);
    L22:
        r6.k(b(0.0f, r11 - r8, r13), b(0.0f, r12 - r9, r13));
        return;
    L11:
        if (r14 >= 0.0f) goto L14;
        r14 = r14 + 360.0f;
    L14:
        if (r15 >= 0.0f) goto L17;
        r15 = r15 + 360.0f;
    L17:
        if (r0.b(r14, r15) == true) goto L20;
        goto L9
    }

    public final void d(@NotNull j r11, @NotNull j r12, @NotNull j r13, float r14) {
        Intrinsics.checkNotNullParameter(r11, "out");
        Intrinsics.checkNotNullParameter(r12, "start");
        Intrinsics.checkNotNullParameter(r13, "end");
        c(r11, r12, r12.d(), r12.e(), r13, r13.d(), r13.e(), r14);
    }

    public final float e(float r1, float r2, float r3) {
        return Math.max(r2, Math.min(r1, r3));
    }
}
