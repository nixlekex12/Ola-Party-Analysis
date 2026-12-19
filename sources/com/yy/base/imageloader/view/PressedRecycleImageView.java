package com.yy.base.imageloader.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.live.party.R;
import com.yy.base.logger.m;
import com.yy.base.memoryrecycle.views.e;

/* JADX INFO: loaded from: classes5.dex */
public class PressedRecycleImageView extends RecycleImageView {
    public Drawable m;

    public PressedRecycleImageView(Context r1, AttributeSet r2) {
        super(r1, r2);
        n();
    }

    public PressedRecycleImageView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        n();
    }

    private void n() {
        Drawable r0 = getContext().getResources().getDrawable(R.drawable.pressedpecycle_pressed_selector);
        this.m = r0;
        r0.setCallback(this);
        if (this.m.isStateful() == false) goto L6;
        this.m.setState(getDrawableState());
        return;
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public boolean closeAutoRecycleDrawables() {
        return true;
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.view.View
    public void draw(Canvas r2) {
        super.draw(r2);     // Catch: Throwable -> L4
        this.m.draw(r2);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        m.e(this, th);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable r0 = this.m;
        if (r0 != null) goto L5;
    L7:
        invalidate();
        return;
    L5:
        if (r0.isStateful() == false) goto L7;
        this.m.setState(getDrawableState());
        goto L7
    }

    @Override // com.yy.base.imageloader.view.RecycleImageView, com.yy.base.memoryrecycle.views.YYImageView, com.yy.base.memoryrecycle.views.g
    public /* bridge */ /* synthetic */ String getWindowName() {
        return e.b(this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int r1, int r2, int r3, int r4) {
        super.onSizeChanged(r1, r2, r3, r4);
        this.m.setBounds(0, 0, r1, r2);
    }

    @Override // com.yy.base.memoryrecycle.views.YYImageView, android.widget.ImageView, android.view.View
    public void setVisibility(int r3) {
        super.setVisibility(r3);
        Drawable r0 = this.m;
        if (r0 != null) goto L5;
        return;
    L5:
        if (r3 != 0) goto L7;
        boolean r4 = true;
    L8:
        r0.setVisible(r4, false);
        return;
    L7:
        r4 = false;
        goto L8
    }
}
