package com.yy.game.gamemodule.pkgame.gameresult.ui.withgallery;

import androidx.viewpager.widget.ViewPager;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes5.dex */
public final class a implements ViewPager.OnPageChangeListener {
    final /* synthetic */ GameResultGalleryLayout a;

    a(GameResultGalleryLayout r1) {
        this.a = r1;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrollStateChanged(int r1) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageScrolled(int r1, float r2, int r3) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public void onPageSelected(int r3) {
        YYTextView r0 = this.a.getBinding().g;
        StringBuilder r1 = new StringBuilder();
        r1.append(r3 + 1);
        r1.append('/');
        r1.append(GameResultGalleryLayout.r3(this.a).getCount());
        r0.setText(r1.toString());
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("60128938").p("function_id", "avatar_slide"));
    }
}
