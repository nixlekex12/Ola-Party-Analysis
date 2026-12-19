package com.yy.hiyo.newhome.v5;

import android.view.View;
import android.view.ViewGroup;
import androidx.viewpager.widget.PagerAdapter;
import com.live.party.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
final class e extends PagerAdapter {

    @NotNull
    private final List<IHomeTabModule> h;

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull List<? extends IHomeTabModule> r2) {
        Intrinsics.checkNotNullParameter(r2, "list");
        this.h = r2;
    }

    @NotNull
    public Integer b(@NotNull ViewGroup r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "container");
        return Integer.valueOf(r3);
    }

    public final void c(@NotNull View r2, int r3) {
        Intrinsics.checkNotNullParameter(r2, "contentView");
        r2.setTag(R.id.home_tab_inner_tag_id, Integer.valueOf(r3));
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r1, "container");
        Intrinsics.checkNotNullParameter(r3, "target");
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public /* bridge */ /* synthetic */ Object instantiateItem(ViewGroup r1, int r2) {
        return b(r1, r2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "view");
        Intrinsics.checkNotNullParameter(r3, "target");
        return Intrinsics.c(r2.getTag(R.id.home_tab_inner_tag_id), r3);
    }
}
