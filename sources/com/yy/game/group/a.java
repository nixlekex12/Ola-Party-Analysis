package com.yy.game.group;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.hiyo.game.base.bean.GameGroupEnterParams;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends PagerAdapter {

    @NotNull
    private GameGroupEnterParams h;

    @NotNull
    private WeakReference<com.yy.hiyo.mvp.base.h> i;

    public a(@NotNull GameGroupEnterParams r2, @Nullable com.yy.hiyo.mvp.base.h r3) {
        Intrinsics.checkNotNullParameter(r2, "params");
        this.h = r2;
        this.i = new WeakReference(r3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r3, "object");
        if ((r3 instanceof View) == false) goto L6;
        r1.removeView((View) r3);
        return;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return 2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "container");
        GameGroupEnterParams r1 = this.h;
        com.yy.hiyo.mvp.base.h r2 = this.i.get();
        if (r5 != 0) goto L5;
        boolean r6 = true;
    L6:
        l r0 = new l(r1, r2, r6);
        r4.addView(r0, -1, -1);
        return r0;
    L5:
        r6 = false;
        goto L6
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        Intrinsics.checkNotNullParameter(r3, "p1");
        return Intrinsics.c(r2, r3);
    }
}
