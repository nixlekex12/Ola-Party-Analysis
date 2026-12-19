package com.yy.hiyo.ktvtool.list.musiclibrary.ranking;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.base.utils.r;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class f extends PagerAdapter {
    private Context h;
    private List<a> i;

    public f(Context r1, List<a> r2) {
        this.h = r1;
        this.i = r2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NonNull ViewGroup r1, int r2, @NonNull Object r3) {
        r1.removeView((View) r3);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        if (r.f(this.i) == false) goto L5;
        return 0;
    L5:
        return this.i.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r2) {
        return this.i.get(r2).getPageTitle();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup r3, int r4) {
        View r0 = this.i.get(r4).getView();     // Catch: Exception -> L7
        if (r0.getParent() != null) goto L5;
    L4:
        r3.addView(r0);     // Catch: Exception -> L7
    L10:
        return this.i.get(r4);
    L5:
        ((ViewGroup) r0.getParent()).removeView(r0);     // Catch: Exception -> L7
    L7:
        e = move-exception;
        e.printStackTrace();
        goto L10
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(@NonNull View r1, @NonNull Object r2) {
        if (r1 != r2) goto L4;
        return true;
    L4:
        return false;
    }
}
