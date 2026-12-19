package com.yy.hiyo.module.homepage.main.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes8.dex */
public class HomeCardBgAnimatorView extends YYFrameLayout {
    private ImageView a;
    private ImageView b;
    private ImageView c;

    public HomeCardBgAnimatorView(Context r1, AttributeSet r2) {
        super(r1, r2);
        createView(r1);
    }

    public HomeCardBgAnimatorView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        createView(r1);
    }

    private void createView(Context r3) {
        LayoutInflater.from(r3).inflate(R.layout.layout_home_card_bg_animator, this, true);
        this.a = (ImageView) findViewById(R.id.animator_view_1);
        this.b = (ImageView) findViewById(R.id.animator_view_2);
        this.c = (ImageView) findViewById(R.id.animator_view_3);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }
}
