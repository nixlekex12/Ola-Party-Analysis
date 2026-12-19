package com.yy.weight.drawable;

import android.content.res.ColorStateList;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes10.dex */
public class b extends Drawable implements Drawable.Callback {
    private Drawable a;

    public b(Drawable r1) {
        a(r1);
    }

    public void a(Drawable r3) {
        Drawable r0 = this.a;
        if (r0 == null) goto L5;
        r0.setCallback(null);
    L5:
        this.a = r3;
        if (r3 == null) goto L9;
        r3.setCallback(this);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return this.a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        return this.a.getCurrent();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        return this.a.getMinimumHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        return this.a.getMinimumWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return this.a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect r2) {
        return this.a.getPadding(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        return this.a.getState();
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        return this.a.getTransparentRegion();
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable r1) {
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return androidx.core.graphics.drawable.a.h(this.a);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return this.a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        androidx.core.graphics.drawable.a.i(this.a);
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r2) {
        this.a.setBounds(r2);
    }

    @Override // android.graphics.drawable.Drawable
    protected boolean onLevelChange(int r2) {
        return this.a.setLevel(r2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable r1, Runnable r2, long r3) {
        scheduleSelf(r2, r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int r2) {
        this.a.setAlpha(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean r2) {
        androidx.core.graphics.drawable.a.j(this.a, r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int r2) {
        this.a.setChangingConfigurations(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter r2) {
        this.a.setColorFilter(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean r2) {
        this.a.setDither(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean r2) {
        this.a.setFilterBitmap(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float r2, float r3) {
        androidx.core.graphics.drawable.a.k(this.a, r2, r3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int r2, int r3, int r4, int r5) {
        androidx.core.graphics.drawable.a.l(this.a, r2, r3, r4, r5);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] r2) {
        return this.a.setState(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(int r2) {
        androidx.core.graphics.drawable.a.n(this.a, r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList r2) {
        androidx.core.graphics.drawable.a.o(this.a, r2);
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode r2) {
        androidx.core.graphics.drawable.a.p(this.a, r2);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean r2, boolean r3) {
        if (super.setVisible(r2, r3) == false) goto L5;
    L8:
        return true;
    L5:
        if (this.a.setVisible(r2, r3) == true) goto L8;
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable r1, Runnable r2) {
        unscheduleSelf(r2);
    }
}
