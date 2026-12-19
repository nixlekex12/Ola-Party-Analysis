package pl.droidsonroids.gif;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes12.dex */
public class GifTextView extends TextView {
    private h.b a;

    public GifTextView(Context r1, AttributeSet r2) {
        super(r1, r2);
        c(r2, 0, 0);
    }

    public GifTextView(Context r1, AttributeSet r2, int r3) {
        super(r1, r2, r3);
        c(r2, r3, 0);
    }

    private void a() {
        if (this.a.b >= 0) goto L5;
        return;
    L5:
        Drawable[] r0 = getCompoundDrawables();
        int r1 = r0.length;
        int r2 = 0;
        int r3 = 0;
    L6:
        if (r3 >= r1) goto L8;
        Drawable r4 = r0[r3];
        h.a(this.a.b, r4);
        r3 = r3 + 1;
        goto L6
    L8:
        Drawable[] r5 = getCompoundDrawablesRelative();
        int r6 = r5.length;
    L9:
        if (r2 >= r6) goto L11;
        Drawable r7 = r5[r2];
        h.a(this.a.b, r7);
        r2 = r2 + 1;
        goto L9
    L11:
        h.a(this.a.b, getBackground());
    }

    private Drawable b(int r4) {
        if (r4 != 0) goto L5;
        return null;
    L5:
        Resources r0 = getResources();
        String r1 = r0.getResourceTypeName(r4);
        if (isInEditMode() == true) goto L12;
        if (h.a.contains(r1) == false) goto L12;
        return new c(r0, r4);
    L12:
        return r0.getDrawable(r4, getContext().getTheme());
    }

    private void c(AttributeSet r10, int r11, int r12) {
        if (r10 == null) goto L17;
        Drawable r1 = b(r10.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "drawableLeft", 0));
        Drawable r3 = b(r10.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "drawableTop", 0));
        Drawable r4 = b(r10.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "drawableRight", 0));
        Drawable r5 = b(r10.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "drawableBottom", 0));
        Drawable r6 = b(r10.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "drawableStart", 0));
        Drawable r7 = b(r10.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "drawableEnd", 0));
        if (getLayoutDirection() != 0) goto L10;
        if (r6 == null) goto L8;
        r1 = r6;
    L8:
        if (r7 != null) goto L16;
        r7 = r4;
    L16:
        setCompoundDrawablesRelativeWithIntrinsicBounds(r1, r3, r7, r5);
        setBackground(b(r10.getAttributeResourceValue("http://schemas.android.com/apk/res/android", "background", 0)));
        this.a = new h.b(this, r10, r11, r12);
        a();
        goto L17
    L10:
        if (r6 == null) goto L13;
        r4 = r6;
    L13:
        if (r7 != null) goto L15;
        r7 = r1;
    L15:
        r1 = r4;
    L17:
        this.a = new h.b();
    }

    private static void d(Drawable[] r4, boolean r5) {
        int r0 = r4.length;
        int r2 = 0;
    L3:
        if (r2 >= r0) goto L8;
        Drawable r3 = r4[r2];
        if (r3 == null) goto L7;
        r3.setVisible(r5, false);
    L7:
        r2 = r2 + 1;
        goto L3
    }

    private void setCompoundDrawablesVisible(boolean r2) {
        d(getCompoundDrawables(), r2);
        d(getCompoundDrawablesRelative(), r2);
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        setCompoundDrawablesVisible(true);
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setCompoundDrawablesVisible(false);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable r5) {
        if ((r5 instanceof GifViewSavedState) == true) goto L6;
        super.onRestoreInstanceState(r5);
        return;
    L6:
        GifViewSavedState r6 = (GifViewSavedState) r5;
        super.onRestoreInstanceState(r6.getSuperState());
        Drawable[] r0 = getCompoundDrawables();
        r6.restoreState(r0[0], 0);
        r6.restoreState(r0[1], 1);
        r6.restoreState(r0[2], 2);
        r6.restoreState(r0[3], 3);
        Drawable[] r1 = getCompoundDrawablesRelative();
        r6.restoreState(r1[0], 4);
        r6.restoreState(r1[2], 5);
        r6.restoreState(getBackground(), 6);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        Drawable[] r0 = new Drawable[7];
        if (this.a.a == false) goto L6;
        Drawable[] r1 = getCompoundDrawables();
        System.arraycopy(r1, 0, r0, 0, r1.length);
        Drawable[] r2 = getCompoundDrawablesRelative();
        r0[4] = r2[0];
        r0[5] = r2[2];
        r0[6] = getBackground();
    L6:
        return new GifViewSavedState(super.onSaveInstanceState(), r0);
    }

    @Override // android.view.View
    public void setBackgroundResource(int r1) {
        setBackground(b(r1));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int r1, int r2, int r3, int r4) {
        setCompoundDrawablesRelativeWithIntrinsicBounds(b(r1), b(r2), b(r3), b(r4));
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int r1, int r2, int r3, int r4) {
        setCompoundDrawablesWithIntrinsicBounds(b(r1), b(r2), b(r3), b(r4));
    }

    public void setFreezesAnimation(boolean r2) {
        this.a.a = r2;
    }
}
