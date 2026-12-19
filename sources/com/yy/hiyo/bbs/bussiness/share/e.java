package com.yy.hiyo.bbs.bussiness.share;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.yy.base.utils.r;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class e extends PagerAdapter {
    private List<f> h;

    public e(List<f> r1) {
        this.h = r1;
    }

    public void b(List<f> r2) {
        this.h.clear();
        this.h.addAll(r2);
        notifyDataSetChanged();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NonNull ViewGroup r1, int r2, @NonNull Object r3) {
        r1.removeView((View) r3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        if (r.f(this.h) == false) goto L5;
        return 0;
    L5:
        return this.h.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.h.get(r2).a();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup r2, int r3) {
        ((ViewPager) r2).addView(this.h.get(r3).b());
        return this.h.get(r3).b();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View r1, @NonNull Object r2) {
        if (r1 != r2) goto L4;
        return true;
    L4:
        return false;
    }
}
