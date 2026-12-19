package com.yy.game.gamemodule.teamgame.teammatch.module.panel;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.viewpager.widget.PagerAdapter;
import com.yy.base.utils.r;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class a extends PagerAdapter {
    private List<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.e> h;

    public a(List<com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.e> r1) {
        this.h = r1;
    }

    public com.yy.game.gamemodule.teamgame.teammatch.module.panel.bean.e b(int r2) {
        if (r2 >= getCount()) goto L8;
        if (r2 >= 0) goto L7;
        return null;
    L7:
        return this.h.get(r2);
    L8:
        return null;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public void destroyItem(@NotNull ViewGroup r1, int r2, @NotNull Object r3) {
        r1.removeView(b(r2).a);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public int getCount() {
        return r.t(this.h);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @Nullable
    public CharSequence getPageTitle(int r1) {
        return b(r1).b;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NotNull
    public Object instantiateItem(ViewGroup r2, int r3) {
        View r4 = b(r3).a;
        if (r4.getParent() == null) goto L5;
        ((ViewGroup) r4.getParent()).removeView(r4);
    L5:
        r2.addView(r4);
        return r4;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public boolean isViewFromObject(View r1, Object r2) {
        if (r1 != r2) goto L4;
        return true;
    L4:
        return false;
    }
}
