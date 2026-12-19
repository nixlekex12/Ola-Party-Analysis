package com.google.android.material.navigation;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.DimenRes;
import androidx.annotation.Dimension;
import androidx.annotation.DrawableRes;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.content.res.a;
import androidx.appcompat.view.g;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.widget.h2;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.NavigationMenu;
import com.google.android.material.internal.NavigationMenuPresenter;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.shape.ShapeAppearanceModel;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

/* JADX INFO: loaded from: classes3.dex */
public class NavigationView extends ScrimInsetsFrameLayout {
    private static final int[] CHECKED_STATE_SET = null;
    private static final int DEF_STYLE_RES = 2131952381;
    private static final int[] DISABLED_STATE_SET = null;
    OnNavigationItemSelectedListener listener;
    private final int maxWidth;

    @NonNull
    private final NavigationMenu menu;
    private MenuInflater menuInflater;
    private ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener;
    private final NavigationMenuPresenter presenter;
    private final int[] tmpLocation;

    public interface OnNavigationItemSelectedListener {
        boolean onNavigationItemSelected(@NonNull MenuItem r1);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = null;

        @Nullable
        public Bundle menuState;

        static {
            CREATOR = new AnonymousClass1();
        }

        public SavedState(@NonNull Parcel r1, @Nullable ClassLoader r2) {
            super(r1, r2);
            this.menuState = r1.readBundle(r2);
        }

        public SavedState(Parcelable r1) {
            super(r1);
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(@NonNull Parcel r1, int r2) {
            super.writeToParcel(r1, r2);
            r1.writeBundle(this.menuState);
        }
    }

    static {
        CHECKED_STATE_SET = new int[]{R.attr.state_checked};
        DISABLED_STATE_SET = new int[]{-16842910};
    }

    public NavigationView(@NonNull Context r2) {
        this(r2, null);
    }

    public NavigationView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, com.live.party.R.attr.navigationViewStyle);
    }

    public NavigationView(@NonNull Context r12, @Nullable AttributeSet r13, int r14) {
        int r6 = DEF_STYLE_RES;
        super(MaterialThemeOverlay.wrap(r12, r13, r14, r6), r13, r14);
        NavigationMenuPresenter r15 = new NavigationMenuPresenter();
        this.presenter = r15;
        this.tmpLocation = new int[2];
        Context r8 = getContext();
        NavigationMenu r9 = new NavigationMenu(r8);
        this.menu = r9;
        h2 r0 = ThemeEnforcement.obtainTintedStyledAttributes(r8, r13, new int[]{R.attr.background, R.attr.fitsSystemWindows, R.attr.maxWidth, com.live.party.R.attr.elevation, com.live.party.R.attr.headerLayout, com.live.party.R.attr.itemBackground, com.live.party.R.attr.itemHorizontalPadding, com.live.party.R.attr.itemIconPadding, com.live.party.R.attr.itemIconSize, com.live.party.R.attr.itemIconTint, com.live.party.R.attr.itemMaxLines, com.live.party.R.attr.itemShapeAppearance, com.live.party.R.attr.itemShapeAppearanceOverlay, com.live.party.R.attr.itemShapeFillColor, com.live.party.R.attr.itemShapeInsetBottom, com.live.party.R.attr.itemShapeInsetEnd, com.live.party.R.attr.itemShapeInsetStart, com.live.party.R.attr.itemShapeInsetTop, com.live.party.R.attr.itemTextAppearance, com.live.party.R.attr.itemTextColor, com.live.party.R.attr.menu, com.live.party.R.attr.shapeAppearance, com.live.party.R.attr.shapeAppearanceOverlay}, r14, r6, new int[0]);
        if (r0.s(0) == false) goto L6;
        ViewCompat.C0(this, r0.g(0));
    L6:
        if (getBackground() != null) goto L8;
    L9:
        ShapeAppearanceModel r16 = ShapeAppearanceModel.builder(r8, r13, r14, r6).build();
        Drawable r17 = getBackground();
        MaterialShapeDrawable r1 = new MaterialShapeDrawable(r16);
        if ((r17 instanceof ColorDrawable) == false) goto L12;
        r1.setFillColor(ColorStateList.valueOf(((ColorDrawable) r17).getColor()));
    L12:
        r1.initializeElevationOverlay(r8);
        ViewCompat.C0(this, r1);
    L14:
        if (r0.s(3) == false) goto L16;
        setElevation(r0.f(3, 0));
    L16:
        setFitsSystemWindows(r0.a(1, false));
        this.maxWidth = r0.f(2, 0);
        if (r0.s(9) == false) goto L19;
        ColorStateList r18 = r0.c(9);
    L21:
        if (r0.s(18) == false) goto L23;
        int r2 = r0.n(18, 0);
        boolean r3 = true;
    L25:
        if (r0.s(8) == false) goto L27;
        setItemIconSize(r0.f(8, 0));
    L27:
        ColorStateList r4 = null;
        if (r0.s(19) == false) goto L30;
        r4 = r0.c(19);
    L30:
        if (r3 == true) goto L33;
        if (r4 != null) goto L33;
        r4 = createDefaultColorStateList(R.attr.textColorPrimary);
    L33:
        Drawable r5 = r0.g(5);
        if (r5 != null) goto L39;
        if (hasShapeAppearance(r0) == false) goto L39;
        r5 = createDefaultItemBackground(r0);
    L39:
        if (r0.s(6) == false) goto L41;
        r15.setItemHorizontalPadding(r0.f(6, 0));
    L41:
        int r7 = r0.f(7, 0);
        setItemMaxLines(r0.k(10, 1));
        r9.setCallback(new AnonymousClass1(this));
        r15.setId(1);
        r15.initForMenu(r8, r9);
        r15.setItemIconTintList(r18);
        r15.setOverScrollMode(getOverScrollMode());
        if (r3 == false) goto L44;
        r15.setItemTextAppearance(r2);
    L44:
        r15.setItemTextColor(r4);
        r15.setItemBackground(r5);
        r15.setItemIconPadding(r7);
        r9.addMenuPresenter(r15);
        addView((View) r15.getMenuView(this));
        if (r0.s(20) == false) goto L48;
        inflateMenu(r0.n(20, 0));
    L48:
        if (r0.s(4) == false) goto L50;
        inflateHeaderView(r0.n(4, 0));
    L50:
        r0.w();
        setupInsetScrimsListener();
        return;
    L23:
        r2 = 0;
        r3 = false;
        goto L25
    L19:
        r18 = createDefaultColorStateList(R.attr.textColorSecondary);
        goto L21
    L8:
        if ((getBackground() instanceof ColorDrawable) == false) goto L14;
        goto L9
    }

    static /* synthetic */ int[] access$000(NavigationView r0) {
        return r0.tmpLocation;
    }

    static /* synthetic */ NavigationMenuPresenter access$100(NavigationView r0) {
        return r0.presenter;
    }

    @Nullable
    private ColorStateList createDefaultColorStateList(int r11) {
        TypedValue r0 = new TypedValue();
        if (getContext().getTheme().resolveAttribute(r11, r0, true) == true) goto L5;
        return null;
    L5:
        ColorStateList r12 = a.a(getContext(), r0.resourceId);
        if (getContext().getTheme().resolveAttribute(com.live.party.R.attr.colorPrimary, r0, true) == true) goto L8;
        return null;
    L8:
        int r1 = r0.data;
        int r2 = r12.getDefaultColor();
        int[] r6 = DISABLED_STATE_SET;
        return new ColorStateList(new int[][]{r6, CHECKED_STATE_SET, FrameLayout.EMPTY_STATE_SET}, new int[]{r12.getColorForState(r6, r2), r1, r2});
    }

    @NonNull
    private final Drawable createDefaultItemBackground(@NonNull h2 r10) {
        int r0 = r10.n(11, 0);
        int r2 = r10.n(12, 0);
        MaterialShapeDrawable r4 = new MaterialShapeDrawable(ShapeAppearanceModel.builder(getContext(), r0, r2).build());
        r4.setFillColor(MaterialResources.getColorStateList(getContext(), r10, 13));
        return new InsetDrawable(r4, r10.f(16, 0), r10.f(17, 0), r10.f(15, 0), r10.f(14, 0));
    }

    private MenuInflater getMenuInflater() {
        if (this.menuInflater != null) goto L6;
        this.menuInflater = new g(getContext());
    L6:
        return this.menuInflater;
    }

    private boolean hasShapeAppearance(@NonNull h2 r2) {
        if (r2.s(11) == false) goto L5;
    L8:
        return true;
    L5:
        if (r2.s(12) == true) goto L8;
        return false;
    }

    private void setupInsetScrimsListener() {
        this.onGlobalLayoutListener = new AnonymousClass2(this);
        getViewTreeObserver().addOnGlobalLayoutListener(this.onGlobalLayoutListener);
    }

    public void addHeaderView(@NonNull View r2) {
        this.presenter.addHeaderView(r2);
    }

    @Nullable
    public MenuItem getCheckedItem() {
        return this.presenter.getCheckedItem();
    }

    public int getHeaderCount() {
        return this.presenter.getHeaderCount();
    }

    public View getHeaderView(int r2) {
        return this.presenter.getHeaderView(r2);
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.presenter.getItemBackground();
    }

    @Dimension
    public int getItemHorizontalPadding() {
        return this.presenter.getItemHorizontalPadding();
    }

    @Dimension
    public int getItemIconPadding() {
        return this.presenter.getItemIconPadding();
    }

    @Nullable
    public ColorStateList getItemIconTintList() {
        return this.presenter.getItemTintList();
    }

    public int getItemMaxLines() {
        return this.presenter.getItemMaxLines();
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.presenter.getItemTextColor();
    }

    @NonNull
    public Menu getMenu() {
        return this.menu;
    }

    public View inflateHeaderView(@LayoutRes int r2) {
        return this.presenter.inflateHeaderView(r2);
    }

    public void inflateMenu(int r3) {
        this.presenter.setUpdateSuspended(true);
        getMenuInflater().inflate(r3, this.menu);
        this.presenter.setUpdateSuspended(false);
        this.presenter.updateMenuView(false);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        MaterialShapeUtils.setParentAbsoluteElevation(this);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout, android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnGlobalLayoutListener(this.onGlobalLayoutListener);
    }

    @Override // com.google.android.material.internal.ScrimInsetsFrameLayout
    @RestrictTo
    protected void onInsetsChanged(@NonNull WindowInsetsCompat r2) {
        this.presenter.dispatchApplyWindowInsets(r2);
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int r4, int r5) {
        int r0 = View.MeasureSpec.getMode(r4);
        if (r0 == Integer.MIN_VALUE) goto L7;
        if (r0 != 0) goto L9;
        int r6 = this.maxWidth;
    L8:
        r4 = View.MeasureSpec.makeMeasureSpec(r6, 1073741824);
    L9:
        super.onMeasure(r4, r5);
        return;
    L7:
        r6 = Math.min(View.MeasureSpec.getSize(r4), this.maxWidth);
        goto L8
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable r2) {
        if ((r2 instanceof SavedState) == true) goto L6;
        super.onRestoreInstanceState(r2);
        return;
    L6:
        SavedState r3 = (SavedState) r2;
        super.onRestoreInstanceState(r3.getSuperState());
        this.menu.restorePresenterStates(r3.menuState);
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        SavedState r1 = new SavedState(super.onSaveInstanceState());
        Bundle r0 = new Bundle();
        r1.menuState = r0;
        this.menu.savePresenterStates(r0);
        return r1;
    }

    public void removeHeaderView(@NonNull View r2) {
        this.presenter.removeHeaderView(r2);
    }

    public void setCheckedItem(@IdRes int r2) {
        MenuItem r3 = this.menu.findItem(r2);
        if (r3 == null) goto L6;
        this.presenter.setCheckedItem((h) r3);
        return;
    }

    public void setCheckedItem(@NonNull MenuItem r2) {
        MenuItem r3 = this.menu.findItem(r2.getItemId());
        if (r3 == null) goto L7;
        this.presenter.setCheckedItem((h) r3);
        return;
    L7:
        throw new IllegalArgumentException("Called setCheckedItem(MenuItem) with an item that is not in the current menu.");
    }

    @Override // android.view.View
    public void setElevation(float r1) {
        super.setElevation(r1);
        MaterialShapeUtils.setElevation(this, r1);
    }

    public void setItemBackground(@Nullable Drawable r2) {
        this.presenter.setItemBackground(r2);
    }

    public void setItemBackgroundResource(@DrawableRes int r2) {
        setItemBackground(ContextCompat.getDrawable(getContext(), r2));
    }

    public void setItemHorizontalPadding(@Dimension int r2) {
        this.presenter.setItemHorizontalPadding(r2);
    }

    public void setItemHorizontalPaddingResource(@DimenRes int r3) {
        this.presenter.setItemHorizontalPadding(getResources().getDimensionPixelSize(r3));
    }

    public void setItemIconPadding(@Dimension int r2) {
        this.presenter.setItemIconPadding(r2);
    }

    public void setItemIconPaddingResource(int r3) {
        this.presenter.setItemIconPadding(getResources().getDimensionPixelSize(r3));
    }

    public void setItemIconSize(@Dimension int r2) {
        this.presenter.setItemIconSize(r2);
    }

    public void setItemIconTintList(@Nullable ColorStateList r2) {
        this.presenter.setItemIconTintList(r2);
    }

    public void setItemMaxLines(int r2) {
        this.presenter.setItemMaxLines(r2);
    }

    public void setItemTextAppearance(@StyleRes int r2) {
        this.presenter.setItemTextAppearance(r2);
    }

    public void setItemTextColor(@Nullable ColorStateList r2) {
        this.presenter.setItemTextColor(r2);
    }

    public void setNavigationItemSelectedListener(@Nullable OnNavigationItemSelectedListener r1) {
        this.listener = r1;
    }

    @Override // android.view.View
    public void setOverScrollMode(int r2) {
        super.setOverScrollMode(r2);
        NavigationMenuPresenter r0 = this.presenter;
        if (r0 == null) goto L6;
        r0.setOverScrollMode(r2);
        return;
    }
}
