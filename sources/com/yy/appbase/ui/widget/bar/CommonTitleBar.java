package com.yy.appbase.ui.widget.bar;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.p1;
import com.yy.base.utils.x0;

/* JADX INFO: loaded from: classes5.dex */
public class CommonTitleBar extends YYFrameLayout {
    private YYImageView a;
    private YYTextView b;
    private YYTextView c;

    class a implements Runnable {
        final /* synthetic */ int a;
        final /* synthetic */ CommonTitleBar b;

        a(CommonTitleBar r1, int r2) {
            this.b = r1;
            this.a = r2;
        }

        @Override // java.lang.Runnable
        public void run() {
            FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) CommonTitleBar.gc(this.b).getLayoutParams();
            int r1 = this.a;
            int r4 = 0;
            if ((r1 & 17) != 17) goto L6;
            r0.gravity = r1;
            r0.leftMargin = 0;
            r0.rightMargin = 0;
        L24:
            CommonTitleBar.gc(this.b).setLayoutParams(r0);
            return;
        L6:
            if ((r1 & 8388611) != 8388611) goto L8;
        L18:
            r0.gravity = r1;
            if (CommonTitleBar.hc(this.b).getVisibility() != 8) goto L21;
            int r2 = 0;
        L22:
            r0.leftMargin = r2;
            r0.setMarginStart(r2);
        L23:
            r0.rightMargin = r4;
            r0.setMarginEnd(r4);
            goto L24
        L21:
            r2 = CommonTitleBar.hc(this.b).getWidth();
            goto L22
        L8:
            if ((r1 & 3) == 3) goto L18;
            if ((r1 & 8388613) != 8388613) goto L13;
        L14:
            r0.gravity = r1;
            r0.leftMargin = 0;
            r0.setMarginStart(0);
            if (CommonTitleBar.jc(this.b).getVisibility() == 8) goto L23;
            r4 = CommonTitleBar.jc(this.b).getWidth();
            goto L23
        L13:
            if ((r1 & 5) != 5) goto L24;
            goto L14
        }
    }

    public CommonTitleBar(Context r1, AttributeSet r2) {
        super(r1, r2);
        init();
    }

    public CommonTitleBar(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        init();
    }

    static /* synthetic */ YYTextView gc(CommonTitleBar r0) {
        return r0.b;
    }

    static /* synthetic */ YYImageView hc(CommonTitleBar r0) {
        return r0.a;
    }

    private void init() {
        int r0 = x0.d(R.dimen.commom_titlebar_textsize);
        int r6 = x0.d(R.dimen.commom_titlebar_iconpadding);
        int r11 = x0.d(R.dimen.commom_titlebar_righttextpadding);
        int r1 = x0.d(R.dimen.commom_titlebar_righttextsize);
        this.a = new YYImageView(getContext());
        this.b = new YYTextView(getContext());
        this.c = new YYTextView(getContext());
        FrameLayout.LayoutParams r2 = new FrameLayout.LayoutParams(-2, -1);
        r2.gravity = 8388627;
        this.a.setLayoutParams(r2);
        FrameLayout.LayoutParams r3 = new FrameLayout.LayoutParams(-2, -1);
        r3.gravity = 17;
        this.b.setLayoutParams(r3);
        FrameLayout.LayoutParams r4 = new FrameLayout.LayoutParams(-2, -1);
        r4.gravity = 8388629;
        this.c.setLayoutParams(r4);
        this.b.setGravity(16);
        this.a.setScaleType(ImageView.ScaleType.CENTER);
        this.c.setGravity(16);
        this.b.setTextSize(0, r0);
        this.b.setTextColor(x0.b(R.color.common_title));
        this.c.setTextSize(0, r1);
        this.c.setTextColor(x0.b(R.color.common_title_right));
        mc(this.a, r6, 0, r6, 0);
        mc(this.c, r11, 0, r11, 0);
        addView(this.a);
        addView(this.b);
        addView(this.c);
    }

    static /* synthetic */ YYTextView jc(CommonTitleBar r0) {
        return r0.c;
    }

    private void mc(View r1, int r2, int r3, int r4, int r5) {
        r1.setPaddingRelative(r2, r3, r4, r5);
    }

    @Override // com.yy.base.memoryrecycle.views.YYFrameLayout, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void lc(View.OnClickListener r2, View.OnClickListener r3, View.OnClickListener r4) {
        this.a.setOnClickListener(r2);
        this.b.setOnClickListener(r3);
        this.c.setOnClickListener(r4);
    }

    public void pc(int r7, String r8, int r9, String r10) {
        qc(r7, r8, r9, r10, 17);
    }

    public void qc(int r5, String r6, int r7, String r8, int r9) {
        int r0 = 0;
        if (r5 <= 0) goto L5;
        this.a.setImageDrawable(x0.e(r5));
        this.a.setVisibility(0);
    L6:
        this.b.setText(r6);
        YYTextView r10 = this.c;
        if (r7 <= 0) goto L9;
        r10.setCompoundDrawablesRelativeWithIntrinsicBounds(x0.e(r7), null, null, null);
    L10:
        this.c.setText(r8);
        YYTextView r11 = this.c;
        if (r7 <= 0) goto L13;
    L16:
        r11.setVisibility(r0);
        post(new a(this, r9));
        return;
    L13:
        if (p1.G(r8) == true) goto L16;
        r0 = 8;
        goto L16
    L9:
        r10.setCompoundDrawables(null, null, null, null);
        goto L10
    L5:
        this.a.setImageDrawable(null);
        this.a.setVisibility(8);
        goto L6
    }

    public void setRightTextColor(int r2) {
        this.c.setTextColor(r2);
    }

    public void setRightTextSize(float r2) {
        this.c.setTextSize(r2);
    }

    public void setRightTextTypeface(Typeface r2) {
        this.c.setTypeface(r2);
    }
}
