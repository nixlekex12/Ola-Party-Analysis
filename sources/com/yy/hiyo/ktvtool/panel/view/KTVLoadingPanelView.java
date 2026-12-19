package com.yy.hiyo.ktvtool.panel.view;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Point;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;

/* JADX INFO: loaded from: classes8.dex */
public class KTVLoadingPanelView extends YYFrameLayout implements com.yy.hiyo.ktvtool.panel.view.a {
    private ImageView a;
    private YYImageView b;
    private ObjectAnimator c;
    private a d;
    private boolean f;

    public interface a extends b {
        void f(View r1);
    }

    public KTVLoadingPanelView(Context r2) {
        this(r2, null);
    }

    public KTVLoadingPanelView(Context r2, AttributeSet r3) {
        super(r2, r3);
        LayoutInflater.from(r2).inflate(R.layout.layout_ktv_loading_panel_channel, this, true);
        this.b = (YYImageView) findViewById(R.id.iv_loading_icon);
        ImageView r4 = (ImageView) findViewById(R.id.iv_close_panel);
        this.a = r4;
        r4.setOnClickListener(new q(this));
    }

    public static /* synthetic */ void gc(KTVLoadingPanelView r0) {
        r0.lc();
    }

    public static /* synthetic */ void hc(KTVLoadingPanelView r0, View r1) {
        r0.jc(r1);
    }

    private /* synthetic */ void jc(View r2) {
        a r0 = this.d;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    private /* synthetic */ void lc() {
        this.d.n();
    }

    private void pc() {
        if (this.c != null) goto L5;
        ObjectAnimator r0 = com.yy.base.ani.g.b(this.b, "rotation", new float[]{0.0f, 360.0f});
        this.c = r0;
        r0.setInterpolator(new LinearInterpolator());
        this.c.setDuration(800);
        this.c.setRepeatCount(-1);
        this.c.setRepeatMode(1);
    L5:
        this.c.start();
    }

    public Point getAvatarPoint() {
        return null;
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public boolean isShowing() {
        return this.f;
    }

    public void mc(boolean r1, boolean r2) {
        this.f = true;
        pc();
        if (this.d == null) goto L6;
        post(new r(this));
        return;
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public void q4(boolean r1) {
    }

    public void setCloseVisible(boolean r2) {
        ImageView r0 = this.a;
        if (r2 == false) goto L5;
        int r3 = 0;
    L6:
        r0.setVisibility(r3);
        return;
    L5:
        r3 = 8;
        goto L6
    }

    public void setOnLoadinganelListener(a r1) {
        this.d = r1;
    }

    @Override // com.yy.hiyo.ktvtool.panel.view.a
    public void t7() {
        this.f = false;
        ObjectAnimator r0 = this.c;
        if (r0 == null) goto L6;
        r0.end();
        this.c = null;
        return;
    }
}
