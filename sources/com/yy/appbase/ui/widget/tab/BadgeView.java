package com.yy.appbase.ui.widget.tab;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.yy.base.g;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.e;
import com.yy.base.utils.w0;

/* JADX INFO: loaded from: classes5.dex */
public class BadgeView extends YYTextView {
    private boolean a;
    private boolean b;

    public BadgeView(Context r2) {
        this(r2, null);
    }

    public BadgeView(Context r2, AttributeSet r3) {
        this(r2, r3, R.attr.textViewStyle);
    }

    public BadgeView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        this.a = true;
        this.b = true;
        init();
    }

    private int b(float r2) {
        return (int) (w0.b(r2, g.b) + 0.5f);
    }

    private void init() {
        if ((getLayoutParams() instanceof FrameLayout.LayoutParams) == true) goto L5;
        setLayoutParams(new FrameLayout.LayoutParams(w0.d(6.0f), w0.d(6.0f), 53));
    L5:
        setId(com.live.party.R.id.red_dot);
        setTextColor(-1);
        setTypeface(Typeface.DEFAULT_BOLD);
        setTextSize(2, 11.0f);
        setPadding(b(5.0f), b(1.0f), b(5.0f), b(1.0f));
        setClickable(false);
        setFocusable(false);
        e(3.0f, Color.parseColor("#ff4a6d"));
        setGravity(17);
        setHideOnNull(true);
        setBadgeCount(0);
    }

    public boolean d() {
        return this.a;
    }

    public void e(float r3, int r4) {
        float r5 = b(r3);
        ShapeDrawable r0 = new ShapeDrawable(new RoundRectShape(new float[]{r5, r5, r5, r5, r5, r5, r5, r5}, null, null));
        r0.getPaint().setColor(r4);
        setBackground(r0);
    }

    public void f(int r2, int r3, int r4, int r5) {
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) getLayoutParams();
        r0.leftMargin = b(r2);
        r0.topMargin = b(r3);
        r0.rightMargin = b(r4);
        r0.bottomMargin = b(r5);
        setLayoutParams(r0);
    }

    public void g(int r2, int r3, int r4, int r5) {
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) getLayoutParams();
        r0.leftMargin = r2;
        r0.topMargin = r3;
        r0.rightMargin = r4;
        r0.bottomMargin = r5;
        setLayoutParams(r0);
    }

    public Integer getBadgeCount() {
        if (getText() != null) goto L9;
        return null;
    L9:
        return Integer.valueOf(Integer.parseInt(getText().toString()));
    L8:
        return null;
    }

    public int getBadgeGravity() {
        return ((FrameLayout.LayoutParams) getLayoutParams()).gravity;
    }

    public int[] getBadgeMargin() {
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) getLayoutParams();
        return new int[]{r0.leftMargin, r0.topMargin, r0.rightMargin, r0.bottomMargin};
    }

    @Override // com.yy.base.memoryrecycle.views.YYTextView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    public void setBadgeCount(int r2) {
        setIsShow(true);
        setText(String.valueOf(r2));
    }

    public void setBadgeGravity(int r2) {
        FrameLayout.LayoutParams r0 = (FrameLayout.LayoutParams) getLayoutParams();
        r0.gravity = r2;
        setLayoutParams(r0);
    }

    public void setBadgeMargin(int r1) {
        f(r1, r1, r1, r1);
    }

    public void setHideOnNull(boolean r1) {
        this.a = r1;
        setText(getText());
    }

    public void setIsShow(boolean r2) {
        if (this.b == r2) goto L6;
        this.b = r2;
        setText(getText());
        return;
    }

    public void setTargetView(View r7) {
        if (getParent() == null) goto L5;
        ((ViewGroup) getParent()).removeView(this);
    L5:
        if (r7 != null) goto L8;
        return;
    L8:
        if ((r7.getParent() instanceof FrameLayout) == false) goto L11;
        ((FrameLayout) r7.getParent()).addView(this);
        return;
    L11:
        if ((r7.getParent() instanceof ViewGroup) == false) goto L14;
        ViewGroup r0 = (ViewGroup) r7.getParent();
        int r1 = r0.indexOfChild(r7);
        r0.removeView(r7);
        YYFrameLayout r2 = new YYFrameLayout(getContext());
        ViewGroup.LayoutParams r3 = r7.getLayoutParams();
        r2.setLayoutParams(r3);
        r7.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        r0.addView(r2, r1, r3);
        r2.addView(r7);
        r2.addView(this);
        return;
    L14:
        if (r7.getParent() != null) goto L19;
        Log.e(getClass().getSimpleName(), "ParentView is needed");
        return;
    }

    @Override // android.widget.TextView
    public void setText(CharSequence r4, TextView.BufferType r5) {
        if (this.b == true) goto L6;
    L4:
        setVisibility(8);
    L12:
        super.setText(r4, r5);
        return;
    L6:
        if (d() == false) goto L11;
        if (r4 == null) goto L4;
        if (r4.toString().equalsIgnoreCase("0") == true) goto L4;
    L11:
        setVisibility(0);
        goto L12
    }
}
