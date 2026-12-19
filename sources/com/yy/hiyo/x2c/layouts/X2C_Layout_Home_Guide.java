package com.yy.hiyo.x2c.layouts;

import android.content.Context;
import android.content.res.Resources;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.live.party.R;
import com.yy.hiyo.gamelist.home.guide.HomeGuideViewContainer;
import com.yy.hiyo.x2c.IViewGenerator;

/* JADX INFO: loaded from: classes9.dex */
public class X2C_Layout_Home_Guide implements IViewGenerator {
    public X2C_Layout_Home_Guide() {
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public View createView(Context r6, ViewGroup r7) {
        Resources r0 = r6.getResources();
        HomeGuideViewContainer r8 = (HomeGuideViewContainer) r7;
        r8.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewStub r1 = new ViewStub(r6);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-1, -1);
        r1.setId(R.id.game_guide_view_stub);
        r1.setLayoutResource(R.layout.stub_game_guide_view);
        r1.setLayoutParams(r3);
        r8.addView(r1);
        ViewStub r2 = new ViewStub(r6);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-1, -1);
        r2.setId(R.id.gold_coins_view_stub);
        r2.setLayoutParams(r4);
        r8.addView(r2);
        ViewStub r5 = new ViewStub(r6);
        FrameLayout.LayoutParams r9 = new FrameLayout.LayoutParams((int) TypedValue.applyDimension(1, 205.0f, r0.getDisplayMetrics()), (int) TypedValue.applyDimension(1, 62.0f, r0.getDisplayMetrics()));
        r5.setId(R.id.rec_room_guide);
        r5.setLayoutResource(R.layout.stub_home_recom_guide_view);
        r5.setLayoutParams(r9);
        r8.addView(r5);
        return r8;
    }

    @Override // com.yy.hiyo.x2c.IViewGenerator
    public boolean needAboveAPI21() {
        return false;
    }
}
