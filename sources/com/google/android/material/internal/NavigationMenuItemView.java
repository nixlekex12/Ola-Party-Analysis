package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.Dimension;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.appcompat.widget.l2;
import androidx.core.content.res.g;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class NavigationMenuItemView extends ForegroundLinearLayout implements m.a {
    private static final int[] CHECKED_STATE_SET = null;
    private final androidx.core.view.a accessibilityDelegate;
    private FrameLayout actionArea;
    boolean checkable;
    private Drawable emptyDrawable;
    private boolean hasIconTintList;
    private int iconSize;
    private ColorStateList iconTintList;
    private h itemData;
    private boolean needsEmptyIcon;
    private final CheckedTextView textView;

    static {
        CHECKED_STATE_SET = new int[]{R.attr.state_checked};
    }

    public NavigationMenuItemView(@NonNull Context r2) {
        this(r2, null);
    }

    public NavigationMenuItemView(@NonNull Context r2, @Nullable AttributeSet r3) {
        this(r2, r3, 0);
    }

    public NavigationMenuItemView(@NonNull Context r3, @Nullable AttributeSet r4, int r5) {
        super(r3, r4, r5);
        androidx.core.view.a r6 = new AnonymousClass1(this);
        this.accessibilityDelegate = r6;
        setOrientation(0);
        LayoutInflater.from(r3).inflate(com.live.party.R.layout.design_navigation_menu_item, this, true);
        setIconSize(r3.getResources().getDimensionPixelSize(com.live.party.R.dimen.design_navigation_icon_size));
        CheckedTextView r7 = (CheckedTextView) findViewById(com.live.party.R.id.design_menu_item_text);
        this.textView = r7;
        r7.setDuplicateParentStateEnabled(true);
        ViewCompat.x0(r7, r6);
    }

    private void adjustAppearance() {
        if (shouldExpandActionArea() == false) goto L7;
        this.textView.setVisibility(8);
        FrameLayout r0 = this.actionArea;
        if (r0 == null) goto L12;
        LinearLayoutCompat.LayoutParams r1 = (LinearLayoutCompat.LayoutParams) r0.getLayoutParams();
        int r2 = -1;
    L10:
        ((LinearLayout.LayoutParams) r1).width = r2;
        this.actionArea.setLayoutParams(r1);
        return;
    L12:
        return;
    L7:
        this.textView.setVisibility(0);
        FrameLayout r3 = this.actionArea;
        if (r3 == null) goto L13;
        r1 = (LinearLayoutCompat.LayoutParams) r3.getLayoutParams();
        r2 = -2;
        goto L10
    }

    @Nullable
    private StateListDrawable createDefaultBackground() {
        TypedValue r0 = new TypedValue();
        if (getContext().getTheme().resolveAttribute(com.live.party.R.attr.colorControlHighlight, r0, true) == false) goto L6;
        StateListDrawable r1 = new StateListDrawable();
        r1.addState(CHECKED_STATE_SET, new ColorDrawable(r0.data));
        r1.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
        return r1;
    L6:
        return null;
    }

    private void setActionView(@Nullable View r2) {
        if (r2 != null) goto L4;
        return;
    L4:
        if (this.actionArea != null) goto L6;
        this.actionArea = (FrameLayout) ((ViewStub) findViewById(com.live.party.R.id.design_menu_item_action_area_stub)).inflate();
    L6:
        this.actionArea.removeAllViews();
        this.actionArea.addView(r2);
    }

    private boolean shouldExpandActionArea() {
        if (this.itemData.getTitle() == null) goto L5;
    L9:
        return false;
    L5:
        if (this.itemData.getIcon() != null) goto L9;
        if (this.itemData.getActionView() == null) goto L9;
        return true;
    }

    @Override // androidx.appcompat.view.menu.m.a
    public h getItemData() {
        return this.itemData;
    }

    @Override // androidx.appcompat.view.menu.m.a
    public void initialize(@NonNull h r1, int r2) {
        this.itemData = r1;
        if (r1.getItemId() <= 0) goto L6;
        setId(r1.getItemId());
    L6:
        if (r1.isVisible() == false) goto L8;
        int r3 = 0;
    L9:
        setVisibility(r3);
        if (getBackground() != null) goto L12;
        ViewCompat.C0(this, createDefaultBackground());
    L12:
        setCheckable(r1.isCheckable());
        setChecked(r1.isChecked());
        setEnabled(r1.isEnabled());
        setTitle(r1.getTitle());
        setIcon(r1.getIcon());
        setActionView(r1.getActionView());
        setContentDescription(r1.getContentDescription());
        l2.a(this, r1.getTooltipText());
        adjustAppearance();
        return;
    L8:
        r3 = 8;
        goto L9
    }

    @Override // android.view.ViewGroup, android.view.View
    protected int[] onCreateDrawableState(int r2) {
        int[] r3 = super.onCreateDrawableState(r2 + 1);
        h r0 = this.itemData;
        if (r0 != null) goto L5;
    L9:
        return r3;
    L5:
        if (r0.isCheckable() == false) goto L9;
        if (this.itemData.isChecked() == false) goto L9;
        View.mergeDrawableStates(r3, CHECKED_STATE_SET);
        goto L9
    }

    @Override // androidx.appcompat.view.menu.m.a
    public boolean prefersCondensedTitle() {
        return false;
    }

    public void recycle() {
        FrameLayout r0 = this.actionArea;
        if (r0 == null) goto L5;
        r0.removeAllViews();
    L5:
        this.textView.setCompoundDrawables(null, null, null, null);
    }

    public void setCheckable(boolean r3) {
        refreshDrawableState();
        if (this.checkable == r3) goto L6;
        this.checkable = r3;
        this.accessibilityDelegate.sendAccessibilityEvent(this.textView, 2048);
        return;
    }

    public void setChecked(boolean r2) {
        refreshDrawableState();
        this.textView.setChecked(r2);
    }

    public void setHorizontalPadding(int r2) {
        setPadding(r2, 0, r2, 0);
    }

    public void setIcon(@Nullable Drawable r4) {
        if (r4 == null) goto L13;
        if (this.hasIconTintList == false) goto L11;
        Drawable.ConstantState r1 = r4.getConstantState();
        if (r1 == null) goto L10;
        r4 = r1.newDrawable();
    L10:
        r4 = androidx.core.graphics.drawable.a.r(r4).mutate();
        androidx.core.graphics.drawable.a.o(r4, this.iconTintList);
    L11:
        int r2 = this.iconSize;
        r4.setBounds(0, 0, r2, r2);
    L20:
        TextViewCompat.k(this.textView, r4, null, null, null);
        return;
    L13:
        if (this.needsEmptyIcon == false) goto L20;
        if (this.emptyDrawable != null) goto L19;
        Drawable r5 = g.e(getResources(), com.live.party.R.drawable.navigation_empty_icon, getContext().getTheme());
        this.emptyDrawable = r5;
        if (r5 == null) goto L19;
        int r3 = this.iconSize;
        r5.setBounds(0, 0, r3, r3);
    L19:
        r4 = this.emptyDrawable;
        goto L20
    }

    public void setIconPadding(int r2) {
        this.textView.setCompoundDrawablePadding(r2);
    }

    public void setIconSize(@Dimension int r1) {
        this.iconSize = r1;
    }

    void setIconTintList(ColorStateList r1) {
        this.iconTintList = r1;
        if (r1 == null) goto L5;
        boolean r2 = true;
    L6:
        this.hasIconTintList = r2;
        h r3 = this.itemData;
        if (r3 == null) goto L10;
        setIcon(r3.getIcon());
        return;
    L10:
        return;
    L5:
        r2 = false;
        goto L6
    }

    public void setMaxLines(int r2) {
        this.textView.setMaxLines(r2);
    }

    public void setNeedsEmptyIcon(boolean r1) {
        this.needsEmptyIcon = r1;
    }

    public void setShortcut(boolean r1, char r2) {
    }

    public void setTextAppearance(int r2) {
        TextViewCompat.q(this.textView, r2);
    }

    public void setTextColor(ColorStateList r2) {
        this.textView.setTextColor(r2);
    }

    public void setTitle(CharSequence r2) {
        this.textView.setText(r2);
    }

    public boolean showsIcon() {
        return true;
    }
}
