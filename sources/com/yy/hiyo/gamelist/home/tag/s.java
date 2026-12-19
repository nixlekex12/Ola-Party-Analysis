package com.yy.hiyo.gamelist.home.tag;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
final class s extends PagerAdapter {

    @NotNull
    private final List<PageInfo> h;

    @NotNull
    private final ViewPager i;

    @NotNull
    private final com.yy.hiyo.gamelist.base.bean.f j;

    @NotNull
    private final RecyclerView.r k;

    public s(@NotNull List<PageInfo> r2, @NotNull ViewPager r3, @NotNull com.yy.hiyo.gamelist.base.bean.f r4) {
        Intrinsics.checkNotNullParameter(r2, "pages");
        Intrinsics.checkNotNullParameter(r3, "viewPager");
        Intrinsics.checkNotNullParameter(r4, RemoteMessageConst.MessageBody.PARAM);
        this.h = r2;
        this.i = r3;
        this.j = r4;
        RecyclerView.r r5 = new RecyclerView.r();
        r5.k(20005, 50);
        this.k = r5;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r2, int r3, @NotNull Object r4) {
        Intrinsics.checkNotNullParameter(r2, "container");
        Intrinsics.checkNotNullParameter(r4, "view");
        this.h.get(r3).e(r2);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.h.get(r2).c().b();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(@NotNull ViewGroup r4, int r5) {
        Intrinsics.checkNotNullParameter(r4, "container");
        PageInfo r0 = this.h.get(r5);
        View r6 = r0.d(r4, this.k, this.j);
        if (this.i.getCurrentItem() != r5) goto L5;
        r0.g();
    L5:
        return r6;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NotNull View r2, @NotNull Object r3) {
        Intrinsics.checkNotNullParameter(r2, "p0");
        Intrinsics.checkNotNullParameter(r3, "p1");
        if (r2 != r3) goto L5;
        return true;
    L5:
        return false;
    }
}
