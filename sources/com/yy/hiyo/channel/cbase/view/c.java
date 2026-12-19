package com.yy.hiyo.channel.cbase.view;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements d {
    public c() {
    }

    @Override // com.yy.hiyo.channel.cbase.view.d
    public void a(@NotNull View r5, float r6, boolean r7) {
        Intrinsics.checkNotNullParameter(r5, "page");
        int r0 = r5.getHeight();
        if (r6 > (-1.0f)) goto L6;
    L4:
        r5.setScrollY(0);
        r5.setTranslationY(0.0f);
        return;
    L6:
        if (r6 > 0.0f) goto L11;
        if (r7 == true) goto L4;
        r5.setTranslationY((-r6) * r0);
        r5.setScrollY(0);
        return;
    L11:
        if (r6 >= 1.0f) goto L4;
        if (r7 == false) goto L4;
        r5.setScrollY((int) (r0 * r6));
        r5.setTranslationY(0.0f);
        r5.invalidate();
    }

    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    public void transformPage(@NotNull View r1, float r2) {
        Intrinsics.checkNotNullParameter(r1, "page");
    }
}
