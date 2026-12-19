package com.inmobi.media;

import android.graphics.Camera;
import android.graphics.Matrix;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.Transformation;
import com.inmobi.ads.InMobiBanner;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class s0 {

    public static final class a extends Animation {
        public final float a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public final boolean f;

        @Nullable
        public Camera g;

        public a(float r1, float r2, float r3, float r4, float r5, boolean r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float r8, @NotNull Transformation r9) {
            Intrinsics.checkNotNullParameter(r9, "t");
            float r0 = this.a;
            float r1 = r0 + ((this.b - r0) * r8);
            float r2 = this.c;
            float r3 = this.d;
            Camera r4 = this.g;
            Matrix r10 = r9.getMatrix();
            if (r4 == null) goto L10;
            r4.save();
            if (this.f == false) goto L8;
            float r5 = this.e * r8;
        L9:
            r4.translate(0.0f, 0.0f, r5);
            r4.rotateX(r1);
            r4.getMatrix(r10);
            r4.restore();
            goto L10
        L8:
            r5 = this.e * (1.0f - r8);
        L10:
            r10.preTranslate(-r2, -r3);
            r10.postTranslate(r2, r3);
        }

        @Override // android.view.animation.Animation
        public void initialize(int r1, int r2, int r3, int r4) {
            super.initialize(r1, r2, r3, r4);
            this.g = new Camera();
        }
    }

    public static final class b extends Animation {
        public final float a;
        public final float b;
        public final float c;
        public final float d;
        public final float e;
        public final boolean f;

        @Nullable
        public Camera g;

        public b(float r1, float r2, float r3, float r4, float r5, boolean r6) {
            this.a = r1;
            this.b = r2;
            this.c = r3;
            this.d = r4;
            this.e = r5;
            this.f = r6;
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float r8, @NotNull Transformation r9) {
            Intrinsics.checkNotNullParameter(r9, "t");
            float r0 = this.a;
            float r1 = r0 + ((this.b - r0) * r8);
            float r2 = this.c;
            float r3 = this.d;
            Camera r4 = this.g;
            Matrix r10 = r9.getMatrix();
            if (r4 == null) goto L10;
            r4.save();
            if (this.f == false) goto L8;
            float r5 = this.e * r8;
        L9:
            r4.translate(0.0f, 0.0f, r5);
            r4.rotateY(r1);
            r4.getMatrix(r10);
            r4.restore();
            goto L10
        L8:
            r5 = this.e * (1.0f - r8);
        L10:
            r10.preTranslate(-r2, -r3);
            r10.postTranslate(r2, r3);
        }

        @Override // android.view.animation.Animation
        public void initialize(int r1, int r2, int r3, int r4) {
            super.initialize(r1, r2, r3, r4);
            this.g = new Camera();
        }
    }

    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a = null;

        static {
            int[] r0 = new int[InMobiBanner.AnimationType.values().length];
            r0[InMobiBanner.AnimationType.ANIMATION_ALPHA.ordinal()] = 1;
            r0[InMobiBanner.AnimationType.ROTATE_HORIZONTAL_AXIS.ordinal()] = 2;
            r0[InMobiBanner.AnimationType.ROTATE_VERTICAL_AXIS.ordinal()] = 3;
            a = r0;
        }
    }

    @JvmStatic
    @Nullable
    public static final Animation a(@NotNull InMobiBanner.AnimationType r11, float r12, float r13) {
        Intrinsics.checkNotNullParameter(r11, "animationType");
        int r14 = c.a[r11.ordinal()];
        if (r14 != 1) goto L5;
        Animation r15 = new AlphaAnimation(0.0f, 0.5f);
        r15.setDuration(1000);
        r15.setFillAfter(false);
        Interpolator r16 = new DecelerateInterpolator();
    L12:
        r15.setInterpolator(r16);
        return r15;
    L5:
        if (r14 != 2) goto L7;
        r15 = new a(0.0f, 90.0f, r12 / 2.0f, r13 / 2.0f, 0.0f, true);
        r15.setDuration(500);
        r15.setFillAfter(false);
        r16 = new AccelerateInterpolator();
        goto L12
    L7:
        if (r14 == 3) goto L9;
        return null;
    L9:
        r15 = new b(0.0f, 90.0f, r12 / 2.0f, r13 / 2.0f, 0.0f, true);
        r15.setDuration(500);
        r15.setFillAfter(false);
        r16 = new AccelerateInterpolator();
        goto L12
    }
}
