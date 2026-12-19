package com.yy.hiyo.channel.plugins.party3d.threedguide;

import android.view.View;
import androidx.viewpager.widget.ViewPager;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements ViewPager.PageTransformer {

    @NotNull
    public static final a a = null;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(DefaultConstructorMarker r1) {
            this();
        }
    }

    static {
        a = new a(null);
    }

    public f() {
    }

    @Override // androidx.viewpager.widget.ViewPager.PageTransformer
    public void transformPage(@NotNull View r4, float r5) {
        Intrinsics.checkNotNullParameter(r4, "page");
        if (r5 >= (-1.0f)) goto L6;
        r5 = -1.0f;
    L8:
        float r0 = 1;
        r4.setScaleX(r0 - (Math.abs(r5) * 0.17500001f));
        r4.setScaleY(r0 - (Math.abs(r5) * 0.17500001f));
        r4.setAlpha(r0 - (Math.abs(r5) * 0.5f));
        return;
    L6:
        if (r5 <= 1.0f) goto L8;
        r5 = 1.0f;
        goto L8
    }
}
