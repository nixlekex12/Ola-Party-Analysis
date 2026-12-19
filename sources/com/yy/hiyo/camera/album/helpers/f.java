package com.yy.hiyo.camera.album.helpers;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements ViewPager.PageTransformer {
    public f() {
    }

    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    public void transformPage(@NotNull View r4, float r5) {
        Intrinsics.checkNotNullParameter(r4, "view");
        r4.setTranslationX(r4.getWidth() * (-r5));
        float r0 = 0.0f;
        if (r5 > (-1.0f)) goto L5;
    L14:
        r4.setAlpha(r0);
        return;
    L5:
        if (r5 >= 1.0f) goto L14;
        if (r5 != 0.0f) goto L10;
        boolean r1 = true;
    L11:
        if (r1 == false) goto L13;
        r0 = 1.0f;
        goto L14
    L13:
        r0 = 1.0f - Math.abs(r5);
        goto L14
    L10:
        r1 = false;
        goto L11
    }
}
