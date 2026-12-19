package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {
    private final d mBackgroundTintHelper;
    private boolean mHasLevel;
    private final k mImageHelper;

    public AppCompatImageView(@NonNull Context r2) {
        this(r2, null);
    }

    public AppCompatImageView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public AppCompatImageView(@NonNull Context r1, @Nullable AttributeSet r2, int r3) {
        super(e2.b(r1), r2, r3);
        this.mHasLevel = false;
        c2.a(this, getContext());
        d r4 = new d(this);
        this.mBackgroundTintHelper = r4;
        r4.e(r2, r3);
        k r5 = new k(this);
        this.mImageHelper = r5;
        r5.g(r2, r3);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        d r0 = this.mBackgroundTintHelper;
        if (r0 == null) goto L5;
        r0.b();
    L5:
        k r1 = this.mImageHelper;
        if (r1 == null) goto L9;
        r1.c();
        return;
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportBackgroundTintList() {
        d r0 = this.mBackgroundTintHelper;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.c();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        d r0 = this.mBackgroundTintHelper;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.d();
    }

    @Nullable
    @RestrictTo
    public ColorStateList getSupportImageTintList() {
        k r0 = this.mImageHelper;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.d();
    }

    @Nullable
    @RestrictTo
    public PorterDuff.Mode getSupportImageTintMode() {
        k r0 = this.mImageHelper;
        if (r0 != null) goto L7;
        return null;
    L7:
        return r0.e();
    }

    @Override // android.widget.ImageView, android.view.View
    public boolean hasOverlappingRendering() {
        if (this.mImageHelper.f() == true) goto L5;
    L7:
        return false;
    L5:
        if (super.hasOverlappingRendering() == false) goto L7;
        return true;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(@Nullable Drawable r2) {
        super.setBackgroundDrawable(r2);
        d r0 = this.mBackgroundTintHelper;
        if (r0 == null) goto L6;
        r0.f(r2);
        return;
    }

    @Override // android.view.View
    public void setBackgroundResource(@DrawableRes int r2) {
        super.setBackgroundResource(r2);
        d r0 = this.mBackgroundTintHelper;
        if (r0 == null) goto L6;
        r0.g(r2);
        return;
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap r1) {
        super.setImageBitmap(r1);
        k r2 = this.mImageHelper;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(@Nullable Drawable r3) {
        k r0 = this.mImageHelper;
        if (r0 == null) goto L8;
        if (r3 == null) goto L8;
        if (this.mHasLevel == true) goto L8;
        r0.h(r3);
    L8:
        super.setImageDrawable(r3);
        k r4 = this.mImageHelper;
        if (r4 == null) goto L14;
        r4.c();
        if (this.mHasLevel == true) goto L15;
        this.mImageHelper.b();
        return;
    L15:
        return;
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int r1) {
        super.setImageLevel(r1);
        this.mHasLevel = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(@DrawableRes int r2) {
        k r0 = this.mImageHelper;
        if (r0 == null) goto L6;
        r0.i(r2);
        return;
    }

    @Override // android.widget.ImageView
    public void setImageURI(@Nullable Uri r1) {
        super.setImageURI(r1);
        k r2 = this.mImageHelper;
        if (r2 == null) goto L6;
        r2.c();
        return;
    }

    @RestrictTo
    public void setSupportBackgroundTintList(@Nullable ColorStateList r2) {
        d r0 = this.mBackgroundTintHelper;
        if (r0 == null) goto L6;
        r0.i(r2);
        return;
    }

    @RestrictTo
    public void setSupportBackgroundTintMode(@Nullable PorterDuff.Mode r2) {
        d r0 = this.mBackgroundTintHelper;
        if (r0 == null) goto L6;
        r0.j(r2);
        return;
    }

    @RestrictTo
    public void setSupportImageTintList(@Nullable ColorStateList r2) {
        k r0 = this.mImageHelper;
        if (r0 == null) goto L6;
        r0.j(r2);
        return;
    }

    @RestrictTo
    public void setSupportImageTintMode(@Nullable PorterDuff.Mode r2) {
        k r0 = this.mImageHelper;
        if (r0 == null) goto L6;
        r0.k(r2);
        return;
    }
}
