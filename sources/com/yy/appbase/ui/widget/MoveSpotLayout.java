package com.yy.appbase.ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYRelativeLayout;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes5.dex */
public class MoveSpotLayout extends YYRelativeLayout {
    private YYLinearLayout a;
    private YYImageView b;
    private float c;
    private int d;
    private int f;
    private int g;

    class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ MoveSpotLayout b;

        a(MoveSpotLayout r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.b.S(this.a, 0.0f);
        }
    }

    public MoveSpotLayout(Context r2, AttributeSet r3) {
        super(r2, r3);
        this.f = 5;
        this.g = R.drawable.photo_wall_spot;
        View.inflate(r2, R.layout.layout_vp_move_spot, this);
        this.a = (YYLinearLayout) findViewById(R.id.llyt_spots);
        this.b = (YYImageView) findViewById(R.id.iv_smooth_spot);
        int r4 = w0.d(5.0f);
        this.d = r4;
        this.a.setPadding(r4, 0, r4, 0);
    }

    private YYImageView getSingleSpotImageView() {
        YYImageView r0 = new YYImageView(getContext());
        r0.setImageResource(this.g);
        int r1 = this.f;
        r0.setPadding(r1, 0, r1, 0);
        return r0;
    }

    public void S(int r3, float r4) {
        if (this.a.getChildCount() != 0) goto L5;
        return;
    L5:
        View r0 = this.a.getChildAt(0);
        if (r0.getWidth() <= 0) goto L8;
        this.c = r0.getWidth();
    L8:
        float r1 = (this.d + (this.c * (r3 + r4))) - ((this.b.getWidth() - this.c) / 2.0f);
        RelativeLayout.LayoutParams r5 = (RelativeLayout.LayoutParams) this.b.getLayoutParams();
        r5.leftMargin = Math.round(r1);
        this.b.setLayoutParams(r5);
    }

    public void T(int r4, int r5) {
        if (r4 != 1) goto L6;
        this.b.setVisibility(8);
        this.a.removeAllViews();
        return;
    L6:
        int r1 = 0;
        this.b.setVisibility(0);
        this.a.removeAllViews();
    L7:
        if (r1 >= r4) goto L9;
        YYImageView r0 = getSingleSpotImageView();
        this.a.addView(r0);
        r1 = r1 + 1;
        goto L7
    L9:
        this.a.post(new a(this, r5));
    }

    @Override // com.yy.base.memoryrecycle.views.YYRelativeLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return com.yy.base.memoryrecycle.views.e.b(this);
    }

    public void setSmoothSpotNormalRes(int r1) {
        this.g = r1;
    }

    public void setSmoothSpotSelectRes(int r2) {
        this.b.setImageResource(r2);
    }

    public void setSpotHorizontalPadding(int r1) {
        this.f = r1;
    }
}
