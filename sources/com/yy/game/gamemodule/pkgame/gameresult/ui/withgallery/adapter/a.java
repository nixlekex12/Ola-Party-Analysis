package com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery.adapter;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.viewpager.widget.PagerAdapter;
import com.live.party.R;
import com.yy.appbase.extensions.CommonExtensionsKt;
import com.yy.base.imageloader.g;
import com.yy.weight.image.RoundImageView;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public final class a extends PagerAdapter {

    @NotNull
    private final ArrayList<String> h;

    public a() {
        this.h = new ArrayList();
    }

    public final void b(@NotNull ArrayList<String> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.h.clear();
        this.h.addAll(r2);
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r3, "obj");
        if ((r3 instanceof View) == false) goto L6;
        r1.removeView((View) r3);
        return;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r3, int r4) {
        Intrinsics.checkNotNullParameter(r3, "container");
        RoundImageView r0 = new RoundImageView(r3.getContext());
        r3.addView(r0);
        r0.setScaleType(ImageView.ScaleType.CENTER_CROP);
        r0.setBorderRadius(CommonExtensionsKt.d(8).intValue());
        r0.r(true, true, false, false);
        g.R(r0, this.h.get(r4), R.drawable.game_result_gallery_default_img);
        return r0;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "obj");
        return Intrinsics.c(r2, r3);
    }
}
