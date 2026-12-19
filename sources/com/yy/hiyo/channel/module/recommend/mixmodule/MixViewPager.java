package com.yy.hiyo.channel.module.recommend.mixmodule;

import android.content.Context;
import android.util.AttributeSet;
import com.yy.base.memoryrecycle.views.e;
import com.yy.weight.viewpager.YYViewPager;
import com.yy.yylite.commonbase.hiido.i;

/* JADX INFO: loaded from: classes7.dex */
public class MixViewPager extends YYViewPager {
    public static int k;
    public static boolean l;

    static {
    }

    public MixViewPager(Context r1, AttributeSet r2) {
        super(r1, r2);
    }

    private void q(int r3) {
        k = r3;
        if (r3 != 0) goto L5;
        String r4 = "my_channl_pg_show";
    L12:
        i.O(com.yy.yylite.commonbase.hiido.a.o().d("20028823").p("function_id", r4));
        return;
    L5:
        if (r3 != 1) goto L7;
        r4 = "recently_visit_pg_show";
        goto L12
    L7:
        if (r3 == 2) goto L9;
        r4 = "";
        goto L12
    L9:
        r4 = "my_good_post_show";
        goto L12
    }

    @Override // com.yy.weight.viewpager.YYViewPager, com.yy.weight.viewpager.ViewPagerFixed, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // com.yy.weight.viewpager.YYViewPager, androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int r1) {
        super.setCurrentItem(r1);
        q(r1);
    }

    @Override // com.yy.weight.viewpager.YYViewPager, androidx.viewpager.widget.ViewPager
    public void setCurrentItem(int r1, boolean r2) {
        super.setCurrentItem(r1, r2);
        q(r1);
    }
}
