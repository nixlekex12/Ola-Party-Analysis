package com.yy.hiyo.wallet.recharge.page;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.base.utils.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class c extends PagerAdapter {
    private final List<com.yy.hiyo.wallet.recharge.page.tab.b> h;

    public c() {
        this.h = new ArrayList(3);
    }

    @Nullable
    public View b(int r2) {
        if (r2 >= 0) goto L4;
        return null;
    L4:
        if (r2 < r.t(this.h)) goto L6;
        return null;
    L6:
        return this.h.get(r2).b;
    }

    public void c(List<com.yy.hiyo.wallet.recharge.page.tab.b> r2) {
        this.h.clear();
        if (r.f(r2) == true) goto L5;
        this.h.addAll(r2);
    L5:
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NonNull ViewGroup r1, int r2, @NonNull Object r3) {
        r1.removeView((View) r3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.h.get(r2).a;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup r2, int r3) {
        View r4 = this.h.get(r3).b;
        if (r4.getParent() == null) goto L5;
        ((ViewGroup) r4.getParent()).removeView(r4);
    L5:
        r2.addView(r4);
        return r4;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View r1, @NonNull Object r2) {
        if (r1 != r2) goto L4;
        return true;
    L4:
        return false;
    }
}
