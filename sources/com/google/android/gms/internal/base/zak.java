package com.google.android.gms.internal.base;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import androidx.annotation.Nullable;
import com.google.errorprone.annotations.CanIgnoreReturnValue;

/* JADX INFO: loaded from: classes3.dex */
public final class zak extends Drawable implements Drawable.Callback {
    private int zaa;
    private long zab;
    private int zac;
    private int zad;
    private int zae;
    private int zaf;
    private boolean zag;
    private boolean zah;
    private zaj zai;
    private Drawable zaj;
    private Drawable zak;
    private boolean zal;
    private boolean zam;
    private boolean zan;
    private int zao;

    public zak(@Nullable Drawable r3, @Nullable Drawable r4) {
        this(null);
        if (r3 != null) goto L5;
        r3 = zai.zaa();
    L5:
        this.zaj = r3;
        r3.setCallback(this);
        zaj r0 = this.zai;
        int r1 = r0.zab;
        r0.zab = r3.getChangingConfigurations() | r1;
        if (r4 != null) goto L8;
        r4 = zai.zaa();
    L8:
        this.zak = r4;
        r4.setCallback(this);
        zaj r5 = this.zai;
        int r2 = r5.zab;
        r5.zab = r4.getChangingConfigurations() | r2;
    }

    zak(@Nullable zaj r2) {
        this.zad = 255;
        this.zag = true;
        this.zai = new zaj(r2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas r8) {
        int r0 = this.zaa;
        int r2 = 0;
        boolean r3 = true;
        if (r0 == 1) goto L15;
        if (r0 == 2) goto L7;
    L16:
        int r1 = this.zaf;
        boolean r4 = this.zag;
        Drawable r5 = this.zaj;
        Drawable r6 = this.zak;
        if (r3 == false) goto L27;
        if (r4 == false) goto L21;
        if (r1 == 0) goto L22;
    L23:
        int r7 = this.zad;
        if (r1 != r7) goto L36;
        r6.setAlpha(r7);
        r6.draw(r8);
        return;
    L36:
        return;
    L22:
        r5.draw(r8);
        r1 = r2;
        goto L23
    L21:
        r2 = r1;
        goto L22
    L27:
        if (r4 == false) goto L29;
        r5.setAlpha(this.zad - r1);
    L29:
        r5.draw(r8);
        if (r4 == false) goto L32;
        r5.setAlpha(this.zad);
    L32:
        if (r1 <= 0) goto L34;
        r6.setAlpha(r1);
        r6.draw(r8);
        r6.setAlpha(this.zad);
    L34:
        invalidateSelf();
        return;
    L7:
        if (this.zab < 0) goto L16;
        float r9 = (SystemClock.uptimeMillis() - this.zab) / this.zae;
        if (r9 >= 1.0f) goto L12;
        r3 = false;
    L12:
        if (r3 == false) goto L14;
        this.zaa = 0;
    L14:
        this.zaf = (int) ((this.zac * Math.min(r9, 1.0f)) + 0.0f);
        goto L16
    L15:
        this.zab = SystemClock.uptimeMillis();
        this.zaa = 2;
        r3 = false;
        goto L16
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        int r0 = super.getChangingConfigurations();
        zaj r1 = this.zai;
        return (r0 | r1.zaa) | r1.zab;
    }

    @Override // android.graphics.drawable.Drawable
    @Nullable
    public final Drawable.ConstantState getConstantState() {
        if (zac() == false) goto L6;
        zaj r0 = this.zai;
        r0.zaa = getChangingConfigurations();
        return this.zai;
    L6:
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return Math.max(this.zaj.getIntrinsicHeight(), this.zak.getIntrinsicHeight());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.max(this.zaj.getIntrinsicWidth(), this.zak.getIntrinsicWidth());
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        if (this.zan == true) goto L6;
        this.zao = Drawable.resolveOpacity(this.zaj.getOpacity(), this.zak.getOpacity());
        this.zan = true;
    L6:
        return this.zao;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable r1) {
        Drawable.Callback r2 = getCallback();
        if (r2 == null) goto L6;
        r2.invalidateDrawable(this);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    @CanIgnoreReturnValue
    public final Drawable mutate() {
        if (this.zah == false) goto L5;
    L11:
        return this;
    L5:
        if (super.mutate() != this) goto L11;
        if (zac() == false) goto L10;
        this.zaj.mutate();
        this.zak.mutate();
        this.zah = true;
        goto L11
    L10:
        throw new IllegalStateException("One or more children of this LayerDrawable does not have constant state; this drawable cannot be mutated.");
    }

    @Override // android.graphics.drawable.Drawable
    protected final void onBoundsChange(Rect r2) {
        this.zaj.setBounds(r2);
        this.zak.setBounds(r2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable r1, Runnable r2, long r3) {
        Drawable.Callback r4 = getCallback();
        if (r4 == null) goto L6;
        r4.scheduleDrawable(this, r2, r3);
        return;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int r3) {
        if (this.zaf != this.zad) goto L5;
        this.zaf = r3;
    L5:
        this.zad = r3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(@Nullable ColorFilter r2) {
        this.zaj.setColorFilter(r2);
        this.zak.setColorFilter(r2);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable r1, Runnable r2) {
        Drawable.Callback r3 = getCallback();
        if (r3 == null) goto L6;
        r3.unscheduleDrawable(this, r2);
        return;
    }

    public final Drawable zaa() {
        return this.zak;
    }

    public final void zab(int r1) {
        this.zac = this.zad;
        this.zaf = 0;
        this.zae = 250;
        this.zaa = 1;
        invalidateSelf();
    }

    public final boolean zac() {
        if (this.zal == true) goto L11;
        boolean r2 = false;
        if (this.zaj.getConstantState() != null) goto L7;
    L9:
        this.zam = r2;
        this.zal = true;
        goto L11
    L7:
        if (this.zak.getConstantState() == null) goto L9;
        r2 = true;
    L11:
        return this.zam;
    }
}
