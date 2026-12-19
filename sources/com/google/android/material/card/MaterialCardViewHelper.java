package com.google.android.material.card;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.util.AttributeSet;
import androidx.annotation.ColorInt;
import androidx.annotation.Dimension;
import androidx.annotation.FloatRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.core.view.ViewCompat;
import com.google.android.material.color.MaterialColors;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.ripple.RippleUtils;
import com.google.android.material.shape.CornerTreatment;
import com.google.android.material.shape.CutCornerTreatment;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.RoundedCornerTreatment;
import com.google.android.material.shape.ShapeAppearanceModel;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
class MaterialCardViewHelper {
    private static final int[] CHECKED_STATE_SET = null;
    private static final double COS_45 = 0.0d;

    @NonNull
    private final MaterialShapeDrawable bgDrawable;
    private boolean checkable;

    @Nullable
    private Drawable checkedIcon;

    @Dimension
    private int checkedIconMargin;

    @Dimension
    private int checkedIconSize;

    @Nullable
    private ColorStateList checkedIconTint;

    @Nullable
    private LayerDrawable clickableForegroundDrawable;

    @Nullable
    private MaterialShapeDrawable compatRippleDrawable;

    @Nullable
    private Drawable fgDrawable;

    @NonNull
    private final MaterialShapeDrawable foregroundContentDrawable;

    @Nullable
    private MaterialShapeDrawable foregroundShapeDrawable;
    private boolean isBackgroundOverwritten;

    @NonNull
    private final MaterialCardView materialCardView;

    @Nullable
    private ColorStateList rippleColor;

    @Nullable
    private Drawable rippleDrawable;

    @Nullable
    private ShapeAppearanceModel shapeAppearanceModel;

    @Nullable
    private ColorStateList strokeColor;

    @Dimension
    private int strokeWidth;

    @NonNull
    private final Rect userContentPadding;

    static {
        CHECKED_STATE_SET = new int[]{R.attr.state_checked};
        COS_45 = Math.cos(Math.toRadians(45.0d));
    }

    public MaterialCardViewHelper(@NonNull MaterialCardView r3, AttributeSet r4, int r5, @StyleRes int r6) {
        this.userContentPadding = new Rect();
        this.isBackgroundOverwritten = false;
        this.materialCardView = r3;
        MaterialShapeDrawable r0 = new MaterialShapeDrawable(r3.getContext(), r4, r5, r6);
        this.bgDrawable = r0;
        r0.initializeElevationOverlay(r3.getContext());
        r0.setShadowColor(-12303292);
        ShapeAppearanceModel.Builder r7 = r0.getShapeAppearanceModel().toBuilder();
        TypedArray r8 = r3.getContext().obtainStyledAttributes(r4, new int[]{R.attr.minWidth, R.attr.minHeight, com.live.party.R.attr.cardBackgroundColor, com.live.party.R.attr.cardCornerRadius, com.live.party.R.attr.cardElevation, com.live.party.R.attr.cardMaxElevation, com.live.party.R.attr.cardPreventCornerOverlap, com.live.party.R.attr.cardUseCompatPadding, com.live.party.R.attr.contentPadding, com.live.party.R.attr.contentPaddingBottom, com.live.party.R.attr.contentPaddingLeft, com.live.party.R.attr.contentPaddingRight, com.live.party.R.attr.contentPaddingTop}, r5, com.live.party.R.style.CardView);
        if (r8.hasValue(3) == false) goto L5;
        r7.setAllCornerSizes(r8.getDimension(3, 0.0f));
    L5:
        this.foregroundContentDrawable = new MaterialShapeDrawable();
        setShapeAppearanceModel(r7.build());
        r8.recycle();
    }

    private float calculateActualCornerPadding() {
        return Math.max(Math.max(calculateCornerPaddingForCornerTreatment(this.shapeAppearanceModel.getTopLeftCorner(), this.bgDrawable.getTopLeftCornerResolvedSize()), calculateCornerPaddingForCornerTreatment(this.shapeAppearanceModel.getTopRightCorner(), this.bgDrawable.getTopRightCornerResolvedSize())), Math.max(calculateCornerPaddingForCornerTreatment(this.shapeAppearanceModel.getBottomRightCorner(), this.bgDrawable.getBottomRightCornerResolvedSize()), calculateCornerPaddingForCornerTreatment(this.shapeAppearanceModel.getBottomLeftCorner(), this.bgDrawable.getBottomLeftCornerResolvedSize())));
    }

    private float calculateCornerPaddingForCornerTreatment(CornerTreatment r5, float r6) {
        if ((r5 instanceof RoundedCornerTreatment) == false) goto L7;
        return (float) ((1.0d - COS_45) * ((double) r6));
    L7:
        if ((r5 instanceof CutCornerTreatment) == true) goto L9;
        return 0.0f;
    L9:
        return r6 / 2.0f;
    }

    private float calculateHorizontalBackgroundPadding() {
        float r0 = this.materialCardView.getMaxCardElevation();
        if (shouldAddCornerPaddingOutsideCardBackground() == false) goto L5;
        float r1 = calculateActualCornerPadding();
    L7:
        return r0 + r1;
    L5:
        r1 = 0.0f;
        goto L7
    }

    private float calculateVerticalBackgroundPadding() {
        float r0 = this.materialCardView.getMaxCardElevation() * 1.5f;
        if (shouldAddCornerPaddingOutsideCardBackground() == false) goto L5;
        float r1 = calculateActualCornerPadding();
    L7:
        return r0 + r1;
    L5:
        r1 = 0.0f;
        goto L7
    }

    private boolean canClipToOutline() {
        if (this.bgDrawable.isRoundRect() == false) goto L5;
        return true;
    L5:
        return false;
    }

    @NonNull
    private Drawable createCheckedIconLayer() {
        StateListDrawable r0 = new StateListDrawable();
        Drawable r1 = this.checkedIcon;
        if (r1 == null) goto L5;
        r0.addState(CHECKED_STATE_SET, r1);
    L5:
        return r0;
    }

    @NonNull
    private Drawable createCompatRippleDrawable() {
        StateListDrawable r0 = new StateListDrawable();
        MaterialShapeDrawable r1 = createForegroundShapeDrawable();
        this.compatRippleDrawable = r1;
        r1.setFillColor(this.rippleColor);
        r0.addState(new int[]{R.attr.state_pressed}, this.compatRippleDrawable);
        return r0;
    }

    @NonNull
    private Drawable createForegroundRippleDrawable() {
        if (RippleUtils.USE_FRAMEWORK_RIPPLE == false) goto L7;
        this.foregroundShapeDrawable = createForegroundShapeDrawable();
        return new RippleDrawable(this.rippleColor, null, this.foregroundShapeDrawable);
    L7:
        return createCompatRippleDrawable();
    }

    @NonNull
    private MaterialShapeDrawable createForegroundShapeDrawable() {
        return new MaterialShapeDrawable(this.shapeAppearanceModel);
    }

    @NonNull
    private Drawable getClickableForeground() {
        if (this.rippleDrawable != null) goto L6;
        this.rippleDrawable = createForegroundRippleDrawable();
    L6:
        if (this.clickableForegroundDrawable != null) goto L9;
        LayerDrawable r1 = new LayerDrawable(new Drawable[]{this.rippleDrawable, this.foregroundContentDrawable, createCheckedIconLayer()});
        this.clickableForegroundDrawable = r1;
        r1.setId(2, com.live.party.R.id.mtrl_card_checked_layer_id);
    L9:
        return this.clickableForegroundDrawable;
    }

    private float getParentCardViewCalculatedCornerPadding() {
        if (this.materialCardView.getPreventCornerOverlap() == true) goto L5;
        return 0.0f;
    L5:
        if (this.materialCardView.getUseCompatPadding() == true) goto L7;
        return 0.0f;
    L7:
        return (float) ((1.0d - COS_45) * ((double) this.materialCardView.getCardViewRadius()));
    }

    @NonNull
    private Drawable insetDrawable(final Drawable r10) {
        if (this.materialCardView.getUseCompatPadding() == false) goto L5;
        int r1 = (int) Math.ceil(calculateVerticalBackgroundPadding());
        final int r7 = (int) Math.ceil(calculateHorizontalBackgroundPadding());
        final int r8 = r1;
    L6:
        final int r5 = r7;
        final int r6 = r8;
        return new AnonymousClass1(this, r10, r5, r6, r7, r8);
    L5:
        r7 = 0;
        r8 = 0;
        goto L6
    }

    private boolean shouldAddCornerPaddingInsideCardBackground() {
        if (this.materialCardView.getPreventCornerOverlap() == true) goto L5;
    L7:
        return false;
    L5:
        if (canClipToOutline() == true) goto L7;
        return true;
    }

    private boolean shouldAddCornerPaddingOutsideCardBackground() {
        if (this.materialCardView.getPreventCornerOverlap() == true) goto L5;
    L9:
        return false;
    L5:
        if (canClipToOutline() == false) goto L9;
        if (this.materialCardView.getUseCompatPadding() == false) goto L9;
        return true;
    }

    private void updateInsetForeground(Drawable r3) {
        if (Build.VERSION.SDK_INT >= 23) goto L5;
    L7:
        this.materialCardView.setForeground(insetDrawable(r3));
        return;
    L5:
        if ((this.materialCardView.getForeground() instanceof InsetDrawable) == false) goto L7;
        a.a((InsetDrawable) this.materialCardView.getForeground(), r3);
    }

    private void updateRippleColor() {
        if (RippleUtils.USE_FRAMEWORK_RIPPLE == false) goto L7;
        Drawable r0 = this.rippleDrawable;
        if (r0 == null) goto L7;
        ((RippleDrawable) r0).setColor(this.rippleColor);
        return;
    L7:
        MaterialShapeDrawable r1 = this.compatRippleDrawable;
        if (r1 == null) goto L12;
        r1.setFillColor(this.rippleColor);
        return;
    }

    @RequiresApi
    void forceRippleRedraw() {
        Drawable r0 = this.rippleDrawable;
        if (r0 == null) goto L6;
        Rect r1 = r0.getBounds();
        int r2 = r1.bottom;
        this.rippleDrawable.setBounds(r1.left, r1.top, r1.right, r2 - 1);
        this.rippleDrawable.setBounds(r1.left, r1.top, r1.right, r2);
        return;
    }

    @NonNull
    MaterialShapeDrawable getBackground() {
        return this.bgDrawable;
    }

    ColorStateList getCardBackgroundColor() {
        return this.bgDrawable.getFillColor();
    }

    ColorStateList getCardForegroundColor() {
        return this.foregroundContentDrawable.getFillColor();
    }

    @Nullable
    Drawable getCheckedIcon() {
        return this.checkedIcon;
    }

    @Dimension
    int getCheckedIconMargin() {
        return this.checkedIconMargin;
    }

    @Dimension
    int getCheckedIconSize() {
        return this.checkedIconSize;
    }

    @Nullable
    ColorStateList getCheckedIconTint() {
        return this.checkedIconTint;
    }

    float getCornerRadius() {
        return this.bgDrawable.getTopLeftCornerResolvedSize();
    }

    @FloatRange
    float getProgress() {
        return this.bgDrawable.getInterpolation();
    }

    @Nullable
    ColorStateList getRippleColor() {
        return this.rippleColor;
    }

    ShapeAppearanceModel getShapeAppearanceModel() {
        return this.shapeAppearanceModel;
    }

    @ColorInt
    int getStrokeColor() {
        ColorStateList r0 = this.strokeColor;
        if (r0 != null) goto L6;
        return -1;
    L6:
        return r0.getDefaultColor();
    }

    @Nullable
    ColorStateList getStrokeColorStateList() {
        return this.strokeColor;
    }

    @Dimension
    int getStrokeWidth() {
        return this.strokeWidth;
    }

    @NonNull
    Rect getUserContentPadding() {
        return this.userContentPadding;
    }

    boolean isBackgroundOverwritten() {
        return this.isBackgroundOverwritten;
    }

    boolean isCheckable() {
        return this.checkable;
    }

    void loadFromAttributes(@NonNull TypedArray r4) {
        ColorStateList r0 = MaterialResources.getColorStateList(this.materialCardView.getContext(), r4, 10);
        this.strokeColor = r0;
        if (r0 != null) goto L5;
        this.strokeColor = ColorStateList.valueOf(-1);
    L5:
        this.strokeWidth = r4.getDimensionPixelSize(11, 0);
        boolean r1 = r4.getBoolean(0, false);
        this.checkable = r1;
        this.materialCardView.setLongClickable(r1);
        this.checkedIconTint = MaterialResources.getColorStateList(this.materialCardView.getContext(), r4, 5);
        setCheckedIcon(MaterialResources.getDrawable(this.materialCardView.getContext(), r4, 2));
        setCheckedIconSize(r4.getDimensionPixelSize(4, 0));
        setCheckedIconMargin(r4.getDimensionPixelSize(3, 0));
        ColorStateList r2 = MaterialResources.getColorStateList(this.materialCardView.getContext(), r4, 6);
        this.rippleColor = r2;
        if (r2 != null) goto L8;
        this.rippleColor = ColorStateList.valueOf(MaterialColors.getColor(this.materialCardView, com.live.party.R.attr.colorControlHighlight));
    L8:
        setCardForegroundColor(MaterialResources.getColorStateList(this.materialCardView.getContext(), r4, 1));
        updateRippleColor();
        updateElevation();
        updateStroke();
        this.materialCardView.setBackgroundInternal(insetDrawable(this.bgDrawable));
        if (this.materialCardView.isClickable() == false) goto L11;
        Drawable r5 = getClickableForeground();
    L12:
        this.fgDrawable = r5;
        this.materialCardView.setForeground(insetDrawable(r5));
        return;
    L11:
        r5 = this.foregroundContentDrawable;
        goto L12
    }

    void onMeasure(int r7, int r8) {
        if (this.clickableForegroundDrawable == null) goto L13;
        int r0 = this.checkedIconMargin;
        int r1 = this.checkedIconSize;
        int r9 = (r7 - r0) - r1;
        int r10 = (r8 - r0) - r1;
        if (this.materialCardView.getUseCompatPadding() == false) goto L7;
        r10 = r10 - ((int) Math.ceil(calculateVerticalBackgroundPadding() * 2.0f));
        r9 = r9 - ((int) Math.ceil(calculateHorizontalBackgroundPadding() * 2.0f));
    L7:
        int r5 = r10;
        int r11 = this.checkedIconMargin;
        if (ViewCompat.G(this.materialCardView) != 1) goto L10;
        int r4 = r9;
        int r2 = r11;
    L11:
        this.clickableForegroundDrawable.setLayerInset(2, r2, this.checkedIconMargin, r4, r5);
        return;
    L10:
        r2 = r9;
        r4 = r11;
        goto L11
    }

    void setBackgroundOverwritten(boolean r1) {
        this.isBackgroundOverwritten = r1;
    }

    void setCardBackgroundColor(ColorStateList r2) {
        this.bgDrawable.setFillColor(r2);
    }

    void setCardForegroundColor(@Nullable ColorStateList r2) {
        MaterialShapeDrawable r0 = this.foregroundContentDrawable;
        if (r2 != null) goto L5;
        r2 = ColorStateList.valueOf(0);
    L5:
        r0.setFillColor(r2);
    }

    void setCheckable(boolean r1) {
        this.checkable = r1;
    }

    void setCheckedIcon(@Nullable Drawable r3) {
        this.checkedIcon = r3;
        if (r3 == null) goto L6;
        Drawable r4 = androidx.core.graphics.drawable.a.r(r3.mutate());
        this.checkedIcon = r4;
        androidx.core.graphics.drawable.a.o(r4, this.checkedIconTint);
    L6:
        if (this.clickableForegroundDrawable == null) goto L9;
        Drawable r5 = createCheckedIconLayer();
        this.clickableForegroundDrawable.setDrawableByLayerId(com.live.party.R.id.mtrl_card_checked_layer_id, r5);
        return;
    }

    void setCheckedIconMargin(@Dimension int r1) {
        this.checkedIconMargin = r1;
    }

    void setCheckedIconSize(@Dimension int r1) {
        this.checkedIconSize = r1;
    }

    void setCheckedIconTint(@Nullable ColorStateList r2) {
        this.checkedIconTint = r2;
        Drawable r0 = this.checkedIcon;
        if (r0 == null) goto L6;
        androidx.core.graphics.drawable.a.o(r0, r2);
        return;
    }

    void setCornerRadius(float r2) {
        setShapeAppearanceModel(this.shapeAppearanceModel.withCornerSize(r2));
        this.fgDrawable.invalidateSelf();
        if (shouldAddCornerPaddingOutsideCardBackground() == false) goto L5;
    L6:
        updateContentPadding();
    L8:
        if (shouldAddCornerPaddingOutsideCardBackground() == false) goto L11;
        updateInsets();
        return;
    L11:
        return;
    L5:
        if (shouldAddCornerPaddingInsideCardBackground() == false) goto L8;
        goto L6
    }

    void setProgress(@FloatRange float r2) {
        this.bgDrawable.setInterpolation(r2);
        MaterialShapeDrawable r0 = this.foregroundContentDrawable;
        if (r0 == null) goto L5;
        r0.setInterpolation(r2);
    L5:
        MaterialShapeDrawable r1 = this.foregroundShapeDrawable;
        if (r1 == null) goto L9;
        r1.setInterpolation(r2);
        return;
    }

    void setRippleColor(@Nullable ColorStateList r1) {
        this.rippleColor = r1;
        updateRippleColor();
    }

    void setShapeAppearanceModel(@NonNull ShapeAppearanceModel r3) {
        this.shapeAppearanceModel = r3;
        this.bgDrawable.setShapeAppearanceModel(r3);
        MaterialShapeDrawable r0 = this.bgDrawable;
        r0.setShadowBitmapDrawingEnable(!r0.isRoundRect());
        MaterialShapeDrawable r1 = this.foregroundContentDrawable;
        if (r1 == null) goto L5;
        r1.setShapeAppearanceModel(r3);
    L5:
        MaterialShapeDrawable r2 = this.foregroundShapeDrawable;
        if (r2 == null) goto L8;
        r2.setShapeAppearanceModel(r3);
    L8:
        MaterialShapeDrawable r4 = this.compatRippleDrawable;
        if (r4 == null) goto L12;
        r4.setShapeAppearanceModel(r3);
        return;
    }

    void setStrokeColor(ColorStateList r2) {
        if (this.strokeColor != r2) goto L5;
        return;
    L5:
        this.strokeColor = r2;
        updateStroke();
    }

    void setStrokeWidth(@Dimension int r2) {
        if (r2 != this.strokeWidth) goto L5;
        return;
    L5:
        this.strokeWidth = r2;
        updateStroke();
    }

    void setUserContentPadding(int r2, int r3, int r4, int r5) {
        this.userContentPadding.set(r2, r3, r4, r5);
        updateContentPadding();
    }

    void updateClickable() {
        Drawable r0 = this.fgDrawable;
        if (this.materialCardView.isClickable() == false) goto L5;
        Drawable r1 = getClickableForeground();
    L6:
        this.fgDrawable = r1;
        if (r0 == r1) goto L10;
        updateInsetForeground(r1);
        return;
    L10:
        return;
    L5:
        r1 = this.foregroundContentDrawable;
        goto L6
    }

    void updateContentPadding() {
        if (shouldAddCornerPaddingInsideCardBackground() == false) goto L5;
    L8:
        boolean r0 = true;
    L9:
        if (r0 == false) goto L11;
        float r1 = calculateActualCornerPadding();
    L12:
        int r2 = (int) (r1 - getParentCardViewCalculatedCornerPadding());
        MaterialCardView r3 = this.materialCardView;
        Rect r4 = this.userContentPadding;
        r3.setAncestorContentPadding(r4.left + r2, r4.top + r2, r4.right + r2, r4.bottom + r2);
        return;
    L11:
        r1 = 0.0f;
        goto L12
    L5:
        if (shouldAddCornerPaddingOutsideCardBackground() == true) goto L8;
        r0 = false;
        goto L9
    }

    void updateElevation() {
        this.bgDrawable.setElevation(this.materialCardView.getCardElevation());
    }

    void updateInsets() {
        if (isBackgroundOverwritten() == true) goto L5;
        this.materialCardView.setBackgroundInternal(insetDrawable(this.bgDrawable));
    L5:
        this.materialCardView.setForeground(insetDrawable(this.fgDrawable));
    }

    void updateStroke() {
        this.foregroundContentDrawable.setStroke(this.strokeWidth, this.strokeColor);
    }
}
