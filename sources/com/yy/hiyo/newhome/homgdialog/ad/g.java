package com.yy.hiyo.newhome.homgdialog.ad;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.yy.base.utils.a1;
import com.yy.base.utils.e0;
import com.yy.base.utils.w0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class g {

    @NotNull
    public static final g a = null;

    static {
        a = new g();
    }

    private g() {
    }

    @NotNull
    public final AnimatorSet a(@NotNull View r10, float r11, float r12) {
        Intrinsics.checkNotNullParameter(r10, "view");
        int[] r1 = new int[2];
        r10.getLocationOnScreen(r1);
        int r2 = (r10.getWidth() / 2) + r1[0];
        int r4 = (r10.getHeight() / 2) + r1[1];
        float r3 = 30;
        float r5 = r2;
        float r6 = ((w0.d(r3) / 2) + r11) - r5;
        if (e0.i() == false) goto L5;
        r6 = -(a1.f().m() - ((r11 + (w0.d(r3) / 2)) + r5));
    L5:
        float r13 = (r12 + (w0.d(r3) / 2)) - r4;
        AnimatorSet r14 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r14, r10, "");
        AnimatorSet r7 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r7, r10, "");
        r7.setDuration(450);
        r7.setInterpolator(new AccelerateDecelerateInterpolator());
        ObjectAnimator r8 = com.yy.base.ani.g.b(r10, "translationX", new float[]{r6});
        ObjectAnimator r15 = com.yy.base.ani.g.b(r10, "translationY", new float[]{r13});
        r7.play(r8).with(r15).with(com.yy.base.ani.g.b(r10, "scaleX", new float[]{1.0f, 0.1f})).with(com.yy.base.ani.g.b(r10, "scaleY", new float[]{1.0f, 0.1f}));
        AnimatorSet r16 = com.yy.base.ani.f.a();
        com.yy.base.ani.a.c(r16, r10, "");
        r16.setDuration(200);
        r16.play(com.yy.base.ani.g.b(r10, "scaleX", new float[]{0.1f, 0.0f})).with(com.yy.base.ani.g.b(r10, "scaleY", new float[]{0.1f, 0.0f}));
        Intrinsics.e(r14);
        r14.play(r16).after(r7);
        return r14;
    }
}
