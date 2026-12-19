package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import com.live.party.R;

/* JADX INFO: loaded from: classes3.dex */
public class MaterialToolbar extends Toolbar {
    private static final int DEF_STYLE_RES = 2131952497;

    @Nullable
    private Integer navigationIconTint;

    static {
    }

    public MaterialToolbar(@NonNull Context r2) {
        this(r2, null);
    }

    public MaterialToolbar(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, R.attr.toolbarStyle);
    }

    public MaterialToolbar(@NonNull Context r8, @Nullable AttributeSet r9, int r10) {
        int r4 = DEF_STYLE_RES;
        super(MaterialThemeOverlay.wrap(r8, r9, r10, r4), r9, r10);
        Context r11 = getContext();
        TypedArray r12 = ThemeEnforcement.obtainStyledAttributes(r11, r9, new int[]{R.attr.navigationIconTint}, r10, r4, new int[0]);
        if (r12.hasValue(0) == false) goto L5;
        setNavigationIconTint(r12.getColor(0, -1));
    L5:
        r12.recycle();
        initBackground(r11);
    }

    private void initBackground(Context r3) {
        Drawable r0 = getBackground();
        if (r0 != null) goto L5;
    L7:
        MaterialShapeDrawable r1 = new MaterialShapeDrawable();
        if (r0 == null) goto L10;
        int r2 = ((ColorDrawable) r0).getColor();
    L11:
        r1.setFillColor(ColorStateList.valueOf(r2));
        r1.initializeElevationOverlay(r3);
        r1.setElevation(ViewCompat.A(this));
        ViewCompat.C0(this, r1);
        return;
    L10:
        r2 = 0;
        goto L11
    L5:
        if ((r0 instanceof ColorDrawable) == true) goto L7;
    }

    @Nullable
    private Drawable maybeTintNavigationIcon(@Nullable Drawable r2) {
        if (r2 != null) goto L4;
        return r2;
    L4:
        if (this.navigationIconTint == null) goto L8;
        Drawable r3 = androidx.core.graphics.drawable.a.r(r2);
        androidx.core.graphics.drawable.a.n(r3, this.navigationIconTint.intValue());
        return r3;
    L8:
        return r2;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.setParentAbsoluteElevation(this);
    }

    @Override // android.view.View
    @RequiresApi
    public void setElevation(float r1) {
        super.setElevation(r1);
        MaterialShapeUtils.setElevation(this, r1);
    }

    @Override // androidx.appcompat.widget.Toolbar
    public void setNavigationIcon(@Nullable Drawable r1) {
        super.setNavigationIcon(maybeTintNavigationIcon(r1));
    }

    public void setNavigationIconTint(@ColorInt int r1) {
        this.navigationIconTint = Integer.valueOf(r1);
        Drawable r2 = getNavigationIcon();
        if (r2 == null) goto L6;
        setNavigationIcon(r2);
        return;
    }
}
