package com.google.android.material.tooltip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.AttrRes;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.core.graphics.c;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.internal.TextDrawableHelper;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.resources.TextAppearance;
import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.MarkerEdgeTreatment;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.OffsetEdgeTreatment;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class TooltipDrawable extends MaterialShapeDrawable implements TextDrawableHelper.TextDrawableDelegate {

    @StyleRes
    private static final int DEFAULT_STYLE = 2131952501;

    @AttrRes
    private static final int DEFAULT_THEME_ATTR = 2130970215;
    private int arrowSize;

    @NonNull
    private final View.OnLayoutChangeListener attachedViewLayoutChangeListener;

    @NonNull
    private final Context context;

    @NonNull
    private final Rect displayFrame;

    @Nullable
    private final Paint.FontMetrics fontMetrics;
    private float labelOpacity;
    private int layoutMargin;
    private int locationOnScreenX;
    private int minHeight;
    private int minWidth;
    private int padding;

    @Nullable
    private CharSequence text;

    @NonNull
    private final TextDrawableHelper textDrawableHelper;
    private final float tooltipPivotX;
    private float tooltipPivotY;
    private float tooltipScaleX;
    private float tooltipScaleY;

    static {
    }

    private TooltipDrawable(@NonNull Context r1, AttributeSet r2, @AttrRes int r3, @StyleRes int r4) {
        super(r1, r2, r3, r4);
        this.fontMetrics = new Paint.FontMetrics();
        TextDrawableHelper r5 = new TextDrawableHelper(this);
        this.textDrawableHelper = r5;
        this.attachedViewLayoutChangeListener = new AnonymousClass1(this);
        this.displayFrame = new Rect();
        this.tooltipScaleX = 1.0f;
        this.tooltipScaleY = 1.0f;
        this.tooltipPivotX = 0.5f;
        this.tooltipPivotY = 0.5f;
        this.labelOpacity = 1.0f;
        this.context = r1;
        TextPaint r6 = r5.getTextPaint();
        r6.density = r1.getResources().getDisplayMetrics().density;
        r5.getTextPaint().setTextAlign(Paint.Align.CENTER);
    }

    static /* synthetic */ void access$000(TooltipDrawable r0, View r1) {
        r0.updateLocationOnScreen(r1);
    }

    private float calculatePointerOffset() {
        if ((((this.displayFrame.right - getBounds().right) - this.locationOnScreenX) - this.layoutMargin) >= 0) goto L7;
        int r0 = ((this.displayFrame.right - getBounds().right) - this.locationOnScreenX) - this.layoutMargin;
    L11:
        return r0;
    L7:
        if ((((this.displayFrame.left - getBounds().left) - this.locationOnScreenX) + this.layoutMargin) <= 0) goto L9;
        r0 = ((this.displayFrame.left - getBounds().left) - this.locationOnScreenX) + this.layoutMargin;
        goto L11
    L9:
        return 0.0f;
    }

    private float calculateTextCenterFromBaseline() {
        this.textDrawableHelper.getTextPaint().getFontMetrics(this.fontMetrics);
        Paint.FontMetrics r0 = this.fontMetrics;
        return (r0.descent + r0.ascent) / 2.0f;
    }

    private float calculateTextOriginAndAlignment(@NonNull Rect r2) {
        return r2.centerY() - calculateTextCenterFromBaseline();
    }

    @NonNull
    public static TooltipDrawable create(@NonNull Context r3) {
        return createFromAttributes(r3, null, DEFAULT_THEME_ATTR, DEFAULT_STYLE);
    }

    @NonNull
    public static TooltipDrawable createFromAttributes(@NonNull Context r2, @Nullable AttributeSet r3) {
        return createFromAttributes(r2, r3, DEFAULT_THEME_ATTR, DEFAULT_STYLE);
    }

    @NonNull
    public static TooltipDrawable createFromAttributes(@NonNull Context r1, @Nullable AttributeSet r2, @AttrRes int r3, @StyleRes int r4) {
        TooltipDrawable r0 = new TooltipDrawable(r1, r2, r3, r4);
        r0.loadFromAttributes(r2, r3, r4);
        return r0;
    }

    private EdgeTreatment createMarkerEdge() {
        float r0 = -calculatePointerOffset();
        float r1 = ((float) (((double) getBounds().width()) - (((double) this.arrowSize) * Math.sqrt(2.0d)))) / 2.0f;
        return new OffsetEdgeTreatment(new MarkerEdgeTreatment(this.arrowSize), Math.min(Math.max(r0, -r1), r1));
    }

    private void drawText(@NonNull Canvas r12) {
        if (this.text != null) goto L5;
        return;
    L5:
        Rect r0 = getBounds();
        int r1 = (int) calculateTextOriginAndAlignment(r0);
        if (this.textDrawableHelper.getTextAppearance() == null) goto L8;
        this.textDrawableHelper.getTextPaint().drawableState = getState();
        this.textDrawableHelper.updateTextPaintDrawState(this.context);
        this.textDrawableHelper.getTextPaint().setAlpha((int) (this.labelOpacity * 255.0f));
    L8:
        CharSequence r5 = this.text;
        r12.drawText(r5, 0, r5.length(), r0.centerX(), r1, this.textDrawableHelper.getTextPaint());
    }

    private float getTextWidth() {
        CharSequence r0 = this.text;
        if (r0 != null) goto L7;
        return 0.0f;
    L7:
        return this.textDrawableHelper.getTextWidth(r0.toString());
    }

    private void loadFromAttributes(@Nullable AttributeSet r8, @AttrRes int r9, @StyleRes int r10) {
        TypedArray r11 = ThemeEnforcement.obtainStyledAttributes(this.context, r8, new int[]{R.attr.textAppearance, R.attr.padding, R.attr.layout_margin, R.attr.minWidth, R.attr.minHeight, R.attr.text, com.live.party.R.attr.backgroundTint}, r9, r10, new int[0]);
        this.arrowSize = this.context.getResources().getDimensionPixelSize(com.live.party.R.dimen.mtrl_tooltip_arrowSize);
        setShapeAppearanceModel(getShapeAppearanceModel().toBuilder().setBottomEdge(createMarkerEdge()).build());
        setText(r11.getText(5));
        setTextAppearance(MaterialResources.getTextAppearance(this.context, r11, 0));
        int r12 = MaterialColors.getColor(this.context, com.live.party.R.attr.colorOnBackground, TooltipDrawable.class.getCanonicalName());
        setFillColor(ColorStateList.valueOf(r11.getColor(6, MaterialColors.layer(c.f(MaterialColors.getColor(this.context, R.attr.colorBackground, TooltipDrawable.class.getCanonicalName()), 229), c.f(r12, 153)))));
        setStrokeColor(ColorStateList.valueOf(MaterialColors.getColor(this.context, com.live.party.R.attr.colorSurface, TooltipDrawable.class.getCanonicalName())));
        this.padding = r11.getDimensionPixelSize(1, 0);
        this.minWidth = r11.getDimensionPixelSize(3, 0);
        this.minHeight = r11.getDimensionPixelSize(4, 0);
        this.layoutMargin = r11.getDimensionPixelSize(2, 0);
        r11.recycle();
    }

    private void updateLocationOnScreen(@NonNull View r3) {
        int[] r0 = new int[2];
        r3.getLocationOnScreen(r0);
        this.locationOnScreenX = r0[0];
        r3.getWindowVisibleDisplayFrame(this.displayFrame);
    }

    public void detachView(@Nullable View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        r2.removeOnLayoutChangeListener(this.attachedViewLayoutChangeListener);
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    public void draw(@NonNull Canvas r9) {
        r9.save();
        float r0 = calculatePointerOffset();
        float r1 = (float) (-((((double) this.arrowSize) * Math.sqrt(2.0d)) - ((double) this.arrowSize)));
        r9.scale(this.tooltipScaleX, this.tooltipScaleY, getBounds().left + (getBounds().width() * 0.5f), getBounds().top + (getBounds().height() * this.tooltipPivotY));
        r9.translate(r0, r1);
        super.draw(r9);
        drawText(r9);
        r9.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return (int) Math.max(this.textDrawableHelper.getTextPaint().getTextSize(), this.minHeight);
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return (int) Math.max((this.padding * 2) + getTextWidth(), this.minWidth);
    }

    public int getLayoutMargin() {
        return this.layoutMargin;
    }

    public int getMinHeight() {
        return this.minHeight;
    }

    public int getMinWidth() {
        return this.minWidth;
    }

    @Nullable
    public CharSequence getText() {
        return this.text;
    }

    @Nullable
    public TextAppearance getTextAppearance() {
        return this.textDrawableHelper.getTextAppearance();
    }

    public int getTextPadding() {
        return this.padding;
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect r2) {
        super.onBoundsChange(r2);
        setShapeAppearanceModel(getShapeAppearanceModel().toBuilder().setBottomEdge(createMarkerEdge()).build());
    }

    @Override // com.google.android.material.shape.MaterialShapeDrawable, android.graphics.drawable.Drawable, com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public boolean onStateChange(int[] r1) {
        return super.onStateChange(r1);
    }

    @Override // com.google.android.material.internal.TextDrawableHelper.TextDrawableDelegate
    public void onTextSizeChange() {
        invalidateSelf();
    }

    public void setLayoutMargin(@Px int r1) {
        this.layoutMargin = r1;
        invalidateSelf();
    }

    public void setMinHeight(@Px int r1) {
        this.minHeight = r1;
        invalidateSelf();
    }

    public void setMinWidth(@Px int r1) {
        this.minWidth = r1;
        invalidateSelf();
    }

    public void setRelativeToView(@Nullable View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        updateLocationOnScreen(r2);
        r2.addOnLayoutChangeListener(this.attachedViewLayoutChangeListener);
    }

    public void setRevealFraction(@FloatRange float r4) {
        this.tooltipPivotY = 1.2f;
        this.tooltipScaleX = r4;
        this.tooltipScaleY = r4;
        this.labelOpacity = AnimationUtils.lerp(0.0f, 1.0f, 0.19f, 1.0f, r4);
        invalidateSelf();
    }

    public void setText(@Nullable CharSequence r2) {
        if (TextUtils.equals(this.text, r2) == true) goto L6;
        this.text = r2;
        this.textDrawableHelper.setTextWidthDirty(true);
        invalidateSelf();
        return;
    }

    public void setTextAppearance(@Nullable TextAppearance r3) {
        this.textDrawableHelper.setTextAppearance(r3, this.context);
    }

    public void setTextAppearanceResource(@StyleRes int r3) {
        setTextAppearance(new TextAppearance(this.context, r3));
    }

    public void setTextPadding(@Px int r1) {
        this.padding = r1;
        invalidateSelf();
    }

    public void setTextResource(@StringRes int r2) {
        setText(this.context.getResources().getString(r2));
    }
}
