package com.yy.im.module.room.game.panel;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes9.dex */
public final class b extends PagerAdapter {

    @NotNull
    private final List<View> h;

    /* JADX WARN: Multi-variable type inference failed */
    public b(@NotNull List<? extends View> r2) {
        Intrinsics.checkNotNullParameter(r2, "pages");
        this.h = r2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r4, "object");
        r2.removeView(this.h.get(r3));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "container");
        r2.addView(this.h.get(r3));
        return this.h.get(r3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "object");
        return Intrinsics.c(r2, r3);
    }
}
