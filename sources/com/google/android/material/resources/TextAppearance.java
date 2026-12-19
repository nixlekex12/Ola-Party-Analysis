package com.google.android.material.resources;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextPaint;
import androidx.annotation.FontRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.core.content.res.g;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class TextAppearance {
    private Typeface font;

    @Nullable
    public final String fontFamily;

    @FontRes
    private final int fontFamilyResourceId;
    private boolean fontResolved;
    public final boolean hasLetterSpacing;
    public final float letterSpacing;

    @Nullable
    public final ColorStateList shadowColor;
    public final float shadowDx;
    public final float shadowDy;
    public final float shadowRadius;
    public final boolean textAllCaps;

    @Nullable
    public final ColorStateList textColor;

    @Nullable
    public final ColorStateList textColorHint;

    @Nullable
    public final ColorStateList textColorLink;
    public float textSize;
    public final int textStyle;
    public final int typeface;

    public TextAppearance(@NonNull Context r7, @StyleRes int r8) {
        TypedArray r0 = r7.obtainStyledAttributes(r8, new int[]{R.attr.textSize, R.attr.typeface, R.attr.textStyle, R.attr.textColor, R.attr.textColorHint, R.attr.textColorLink, R.attr.shadowColor, R.attr.shadowDx, R.attr.shadowDy, R.attr.shadowRadius, R.attr.fontFamily, R.attr.textFontWeight, com.live.party.R.attr.fontFamily, com.live.party.R.attr.fontVariationSettings, com.live.party.R.attr.textAllCaps, com.live.party.R.attr.textLocale});
        this.textSize = r0.getDimension(0, 0.0f);
        this.textColor = MaterialResources.getColorStateList(r7, r0, 3);
        this.textColorHint = MaterialResources.getColorStateList(r7, r0, 4);
        this.textColorLink = MaterialResources.getColorStateList(r7, r0, 5);
        this.textStyle = r0.getInt(2, 0);
        this.typeface = r0.getInt(1, 1);
        int r4 = MaterialResources.getIndexWithValue(r0, 12, 10);
        this.fontFamilyResourceId = r0.getResourceId(r4, 0);
        this.fontFamily = r0.getString(r4);
        this.textAllCaps = r0.getBoolean(14, false);
        this.shadowColor = MaterialResources.getColorStateList(r7, r0, 6);
        this.shadowDx = r0.getFloat(7, 0.0f);
        this.shadowDy = r0.getFloat(8, 0.0f);
        this.shadowRadius = r0.getFloat(9, 0.0f);
        r0.recycle();
        TypedArray r9 = r7.obtainStyledAttributes(r8, new int[]{R.attr.letterSpacing, R.attr.lineHeight, com.live.party.R.attr.lineHeight});
        this.hasLetterSpacing = r9.hasValue(0);
        this.letterSpacing = r9.getFloat(0, 0.0f);
        r9.recycle();
    }

    static /* synthetic */ Typeface access$000(TextAppearance r0) {
        return r0.font;
    }

    static /* synthetic */ Typeface access$002(TextAppearance r0, Typeface r1) {
        r0.font = r1;
        return r1;
    }

    static /* synthetic */ boolean access$102(TextAppearance r0, boolean r1) {
        r0.fontResolved = r1;
        return r1;
    }

    private void createFallbackFont() {
        if (this.font != null) goto L8;
        String r0 = this.fontFamily;
        if (r0 == null) goto L8;
        this.font = Typeface.create(r0, this.textStyle);
    L8:
        if (this.font != null) goto L21;
        int r1 = this.typeface;
        if (r1 != 1) goto L12;
        Typeface r2 = Typeface.SANS_SERIF;
    L19:
        this.font = r2;
        this.font = Typeface.create(this.font, this.textStyle);
        return;
    L12:
        if (r1 != 2) goto L14;
        r2 = Typeface.SERIF;
        goto L19
    L14:
        if (r1 == 3) goto L16;
        r2 = Typeface.DEFAULT;
        goto L19
    L16:
        r2 = Typeface.MONOSPACE;
        goto L19
    }

    private boolean shouldLoadFontSynchronously(Context r1) {
        return TextAppearanceConfig.shouldLoadFontSynchronously();
    }

    public Typeface getFallbackFont() {
        createFallbackFont();
        return this.font;
    }

    @NonNull
    @VisibleForTesting
    public Typeface getFont(@NonNull Context r2) {
        if (this.fontResolved == false) goto L7;
        return this.font;
    L7:
        if (r2.isRestricted() == false) goto L14;
    L11:
        createFallbackFont();
        this.fontResolved = true;
        return this.font;
    L14:
        Typeface r3 = g.g(r2, this.fontFamilyResourceId);     // Catch: Throwable -> L13
        this.font = r3;     // Catch: Throwable -> L13
        if (r3 == null) goto L11;
        this.font = Typeface.create(r3, this.textStyle);     // Catch: Throwable -> L13
        goto L11
    }

    public void getFontAsync(@NonNull Context r2, @NonNull final TextPaint r3, @NonNull final TextAppearanceFontCallback r4) {
        updateTextPaintMeasureState(r3, getFallbackFont());
        getFontAsync(r2, new AnonymousClass2(this, r3, r4));
    }

    public void getFontAsync(@NonNull Context r5, @NonNull final TextAppearanceFontCallback r6) {
        if (shouldLoadFontSynchronously(r5) == false) goto L5;
        getFont(r5);
    L6:
        int r0 = this.fontFamilyResourceId;
        if (r0 != 0) goto L10;
        this.fontResolved = true;
    L10:
        if (this.fontResolved == false) goto L18;
        r6.onFontRetrieved(this.font, true);
        return;
    L18:
        g.i(r5, r0, new AnonymousClass1(this, r6), null);     // Catch: Exception -> L15 Resources.NotFoundException -> L16
    L21:
        return;
    L16:
        this.fontResolved = true;
        r6.onFontRetrievalFailed(1);
        return;
    L15:
        this.fontResolved = true;
        r6.onFontRetrievalFailed(-3);
        return;
    L5:
        createFallbackFont();
        goto L6
    }

    public void updateDrawState(@NonNull Context r5, @NonNull TextPaint r6, @NonNull TextAppearanceFontCallback r7) {
        updateMeasureState(r5, r6, r7);
        ColorStateList r8 = this.textColor;
        if (r8 == null) goto L5;
        int r9 = r8.getColorForState(r6.drawableState, r8.getDefaultColor());
    L6:
        r6.setColor(r9);
        float r10 = this.shadowRadius;
        float r11 = this.shadowDx;
        float r0 = this.shadowDy;
        ColorStateList r1 = this.shadowColor;
        if (r1 == null) goto L9;
        int r2 = r1.getColorForState(r6.drawableState, r1.getDefaultColor());
    L10:
        r6.setShadowLayer(r10, r11, r0, r2);
        return;
    L9:
        r2 = 0;
        goto L10
    L5:
        r9 = -16777216;
        goto L6
    }

    public void updateMeasureState(@NonNull Context r2, @NonNull TextPaint r3, @NonNull TextAppearanceFontCallback r4) {
        if (shouldLoadFontSynchronously(r2) == false) goto L5;
        updateTextPaintMeasureState(r3, getFont(r2));
        return;
    L5:
        getFontAsync(r2, r3, r4);
    }

    public void updateTextPaintMeasureState(@NonNull TextPaint r2, @NonNull Typeface r3) {
        r2.setTypeface(r3);
        int r0 = this.textStyle;
        int r4 = (~r3.getStyle()) & r0;
        if ((r4 & 1) == 0) goto L5;
        boolean r1 = true;
    L6:
        r2.setFakeBoldText(r1);
        if ((r4 & 2) == 0) goto L9;
        float r5 = -0.25f;
    L10:
        r2.setTextSkewX(r5);
        r2.setTextSize(this.textSize);
        if (this.hasLetterSpacing == false) goto L14;
        r2.setLetterSpacing(this.letterSpacing);
        return;
    L14:
        return;
    L9:
        r5 = 0.0f;
        goto L10
    L5:
        r1 = false;
        goto L6
    }
}
