package com.yy.hiyo.channel.plugins.chat.theme.panel.tab.transformer;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class a implements ViewPager.PageTransformer {
    private float a;
    private final int b;

    public a(float r1, int r2) {
        this.a = r1;
        this.b = r2;
    }

    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    public void transformPage(@NotNull View r8, float r9) {
        Intrinsics.checkNotNullParameter(r8, "page");
        int r0 = r8.getWidth();
        r8.setPivotY(r8.getHeight() * 0.5f);
        float r1 = r0;
        r8.setPivotX(r1 * 0.5f);
        if ((-1.0f) <= r9) goto L5;
    L14:
        r8.setPivotX(0.0f);
        r8.setScaleX(this.a);
        r8.setScaleY(this.a);
        return;
    L5:
        if (r9 > 1.0f) goto L14;
        float r4 = 1;
        float r3 = this.a + ((r4 - Math.abs(r9)) * (r4 - this.a));
        r8.setScaleX(r3);
        r8.setScaleY(r3);
        if (r9 >= 0.0f) goto L11;
        float r2 = (r1 * (((-r9) * 0.5f) + 0.5f)) + this.b;
    L9:
        r8.setPivotX(r2);
        return;
    L11:
        if (r9 <= 0.0f) goto L13;
        r2 = (r1 * ((r4 - r9) * 0.5f)) - this.b;
        goto L9
    L13:
        r8.setPivotX(0.0f);
    }
}
