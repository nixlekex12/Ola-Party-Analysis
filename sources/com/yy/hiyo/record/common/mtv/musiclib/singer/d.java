package com.yy.hiyo.record.common.mtv.musiclib.singer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import com.live.party.R;
import com.yy.base.utils.r;
import com.yy.base.utils.x0;
import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
public class d extends PagerAdapter {
    private Context h;
    private List<MusicLibSingersPage> i;
    private String[] j;

    public d(Context r2, List<MusicLibSingersPage> r3) {
        this.h = r2;
        this.i = r3;
        this.j = new String[]{x0.k(R.string.btn_ktv_singers_tab1), x0.k(R.string.btn_ktv_singers_tab2), x0.k(R.string.btn_ktv_singers_tab3), x0.k(R.string.btn_ktv_singers_tab4)};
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
        return this.j[r2];
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public Object instantiateItem(@NonNull ViewGroup r3, int r4) {
        MusicLibSingersPage r0 = this.i.get(r4);     // Catch: Exception -> L7
        if (r0.getParent() != null) goto L5;
    L4:
        r3.addView(r0);     // Catch: Exception -> L7
    L10:
        return this.i.get(r4);
    L5:
        ((ViewGroup) this.i.get(r4).getParent()).removeView(this.i.get(r4));     // Catch: Exception -> L7
        r0 = this.i.get(r4);     // Catch: Exception -> L7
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
