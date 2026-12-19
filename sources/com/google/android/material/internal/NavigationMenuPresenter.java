package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Dimension;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.q;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.accessibility.j;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.w;
import com.live.party.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class NavigationMenuPresenter implements l {
    NavigationMenuAdapter adapter;
    private l.a callback;
    boolean hasCustomItemIconSize;
    LinearLayout headerLayout;
    ColorStateList iconTintList;
    private int id;
    boolean isBehindStatusBar;
    Drawable itemBackground;
    int itemHorizontalPadding;
    int itemIconPadding;
    int itemIconSize;
    private int itemMaxLines;
    LayoutInflater layoutInflater;
    f menu;
    private NavigationMenuView menuView;
    final View.OnClickListener onClickListener;
    private int overScrollMode;
    int paddingSeparator;
    private int paddingTopDefault;
    int textAppearance;
    boolean textAppearanceSet;
    ColorStateList textColor;

    private static class HeaderViewHolder extends ViewHolder {
        public HeaderViewHolder(View r1) {
            super(r1);
        }
    }

    private class NavigationMenuAdapter extends RecyclerView.Adapter<ViewHolder> {
        private h checkedItem;
        private final ArrayList<NavigationMenuItem> items;
        final /* synthetic */ NavigationMenuPresenter this$0;
        private boolean updateSuspended;

        NavigationMenuAdapter(NavigationMenuPresenter r1) {
            this.this$0 = r1;
            this.items = new ArrayList();
            prepareMenuItems();
        }

        private void appendTransparentIconIfMissing(int r3, int r4) {
        L2:
            if (r3 >= r4) goto L4;
            ((NavigationMenuTextItem) this.items.get(r3)).needsEmptyIcon = true;
            r3 = r3 + 1;
            goto L2
        }

        private void prepareMenuItems() {
            if (this.updateSuspended == false) goto L5;
            return;
        L5:
            this.updateSuspended = true;
            this.items.clear();
            this.items.add(new NavigationMenuHeaderItem());
            int r2 = -1;
            int r3 = this.this$0.menu.getVisibleItems().size();
            int r5 = 0;
            boolean r6 = false;
            int r7 = 0;
        L6:
            if (r5 >= r3) goto L51;
            h r8 = this.this$0.menu.getVisibleItems().get(r5);
            if (r8.isChecked() == false) goto L11;
            setCheckedItem(r8);
        L11:
            if (r8.isCheckable() == false) goto L14;
            r8.t(false);
        L14:
            if (r8.hasSubMenu() == false) goto L37;
            SubMenu r9 = r8.getSubMenu();
            if (r9.hasVisibleItems() == false) goto L50;
            if (r5 == 0) goto L19;
            this.items.add(new NavigationMenuSeparatorItem(this.this$0.paddingSeparator, 0));
        L19:
            this.items.add(new NavigationMenuTextItem(r8));
            int r10 = this.items.size();
            int r11 = r9.size();
            int r12 = 0;
            boolean r13 = false;
        L20:
            if (r12 >= r11) goto L35;
            h r14 = (h) r9.getItem(r12);
            if (r14.isVisible() == false) goto L34;
            if (r13 == true) goto L28;
            if (r14.getIcon() == null) goto L28;
            r13 = true;
        L28:
            if (r14.isCheckable() == false) goto L31;
            r14.t(false);
        L31:
            if (r8.isChecked() == false) goto L33;
            setCheckedItem(r8);
        L33:
            this.items.add(new NavigationMenuTextItem(r14));
        L34:
            r12 = r12 + 1;
            goto L20
        L35:
            if (r13 == false) goto L50;
            appendTransparentIconIfMissing(r10, this.items.size());
        L50:
            r5 = r5 + 1;
            goto L6
        L37:
            int r1 = r8.getGroupId();
            if (r1 == r2) goto L45;
            r7 = this.items.size();
            if (r8.getIcon() == null) goto L42;
            r6 = true;
        L43:
            if (r5 == 0) goto L49;
            r7 = r7 + 1;
            ArrayList<NavigationMenuItem> r4 = this.items;
            int r15 = this.this$0.paddingSeparator;
            r4.add(new NavigationMenuSeparatorItem(r15, r15));
        L49:
            NavigationMenuTextItem r16 = new NavigationMenuTextItem(r8);
            r16.needsEmptyIcon = r6;
            this.items.add(r16);
            r2 = r1;
            goto L50
        L42:
            r6 = false;
            goto L43
        L45:
            if (r6 == true) goto L49;
            if (r8.getIcon() == null) goto L49;
            appendTransparentIconIfMissing(r7, this.items.size());
            r6 = true;
            goto L49
        L51:
            this.updateSuspended = false;
        }

        @NonNull
        public Bundle createInstanceState() {
            Bundle r0 = new Bundle();
            h r1 = this.checkedItem;
            if (r1 == null) goto L5;
            r0.putInt("android:menu:checked", r1.getItemId());
        L5:
            SparseArray<? extends Parcelable> r2 = new SparseArray();
            int r3 = 0;
            int r4 = this.items.size();
        L6:
            if (r3 >= r4) goto L16;
            NavigationMenuItem r5 = this.items.get(r3);
            if ((r5 instanceof NavigationMenuTextItem) == false) goto L15;
            h r6 = ((NavigationMenuTextItem) r5).getMenuItem();
            if (r6 == null) goto L12;
            View r7 = r6.getActionView();
        L13:
            if (r7 == null) goto L15;
            ParcelableSparseArray r8 = new ParcelableSparseArray();
            r7.saveHierarchyState(r8);
            r2.put(r6.getItemId(), r8);
            goto L15
        L12:
            r7 = null;
        L15:
            r3 = r3 + 1;
            goto L6
        L16:
            r0.putSparseParcelableArray("android:menu:action_views", r2);
            return r0;
        }

        public h getCheckedItem() {
            return this.checkedItem;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemCount() {
            return this.items.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public long getItemId(int r3) {
            return r3;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public int getItemViewType(int r2) {
            NavigationMenuItem r3 = this.items.get(r2);
            if ((r3 instanceof NavigationMenuSeparatorItem) == false) goto L7;
            return 2;
        L7:
            if ((r3 instanceof NavigationMenuHeaderItem) == false) goto L11;
            return 3;
        L11:
            if ((r3 instanceof NavigationMenuTextItem) == false) goto L19;
            if (((NavigationMenuTextItem) r3).getMenuItem().hasSubMenu() == false) goto L16;
            return 1;
        L16:
            return 0;
        L19:
            throw new RuntimeException("Unknown item type.");
        }

        int getRowCount() {
            int r1 = 0;
            if (this.this$0.headerLayout.getChildCount() != 0) goto L5;
            int r0 = 0;
        L7:
            if (r1 >= this.this$0.adapter.getItemCount()) goto L12;
            if (this.this$0.adapter.getItemViewType(r1) != 0) goto L11;
            r0 = r0 + 1;
        L11:
            r1 = r1 + 1;
            goto L7
        L12:
            return r0;
        L5:
            r0 = 1;
            goto L7
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.a0 r1, int r2) {
            onBindViewHolder((ViewHolder) r1, r2);
        }

        public void onBindViewHolder(@NonNull ViewHolder r4, int r5) {
            int r0 = getItemViewType(r5);
            if (r0 != 0) goto L5;
            NavigationMenuItemView r6 = (NavigationMenuItemView) r4.itemView;
            r6.setIconTintList(this.this$0.iconTintList);
            NavigationMenuPresenter r1 = this.this$0;
            if (r1.textAppearanceSet == false) goto L14;
            r6.setTextAppearance(r1.textAppearance);
        L14:
            ColorStateList r2 = this.this$0.textColor;
            if (r2 == null) goto L17;
            r6.setTextColor(r2);
        L17:
            Drawable r3 = this.this$0.itemBackground;
            if (r3 == null) goto L20;
            Drawable r7 = r3.getConstantState().newDrawable();
        L21:
            ViewCompat.C0(r6, r7);
            NavigationMenuTextItem r8 = (NavigationMenuTextItem) this.items.get(r5);
            r6.setNeedsEmptyIcon(r8.needsEmptyIcon);
            r6.setHorizontalPadding(this.this$0.itemHorizontalPadding);
            r6.setIconPadding(this.this$0.itemIconPadding);
            NavigationMenuPresenter r9 = this.this$0;
            if (r9.hasCustomItemIconSize == false) goto L24;
            r6.setIconSize(r9.itemIconSize);
        L24:
            r6.setMaxLines(NavigationMenuPresenter.access$000(this.this$0));
            r6.initialize(r8.getMenuItem(), 0);
            return;
        L20:
            r7 = null;
            goto L21
        L5:
            if (r0 != 1) goto L7;
            ((TextView) r4.itemView).setText(((NavigationMenuTextItem) this.items.get(r5)).getMenuItem().getTitle());
            return;
        L7:
            if (r0 != 2) goto L28;
            NavigationMenuSeparatorItem r10 = (NavigationMenuSeparatorItem) this.items.get(r5);
            r4.itemView.setPadding(0, r10.getPaddingTop(), 0, r10.getPaddingBottom());
            return;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @Nullable
        public /* bridge */ /* synthetic */ RecyclerView.a0 onCreateViewHolder(ViewGroup r1, int r2) {
            return onCreateViewHolder(r1, r2);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        @Nullable
        public ViewHolder onCreateViewHolder(ViewGroup r3, int r4) {
            if (r4 != 0) goto L4;
            NavigationMenuPresenter r0 = this.this$0;
            return new NormalViewHolder(r0.layoutInflater, r3, r0.onClickListener);
        L4:
            if (r4 == 1) goto L16;
            if (r4 == 2) goto L14;
            if (r4 == 3) goto L12;
            return null;
        L12:
            return new HeaderViewHolder(this.this$0.headerLayout);
        L14:
            return new SeparatorViewHolder(this.this$0.layoutInflater, r3);
        L16:
            return new SubheaderViewHolder(this.this$0.layoutInflater, r3);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public /* bridge */ /* synthetic */ void onViewRecycled(RecyclerView.a0 r1) {
            onViewRecycled((ViewHolder) r1);
        }

        public void onViewRecycled(ViewHolder r2) {
            if ((r2 instanceof NormalViewHolder) == false) goto L6;
            ((NavigationMenuItemView) r2.itemView).recycle();
            return;
        }

        public void restoreInstanceState(@NonNull Bundle r7) {
            int r1 = 0;
            int r0 = r7.getInt("android:menu:checked", 0);
            if (r0 == 0) goto L15;
            this.updateSuspended = true;
            int r2 = this.items.size();
            int r3 = 0;
        L5:
            if (r3 >= r2) goto L14;
            NavigationMenuItem r4 = this.items.get(r3);
            if ((r4 instanceof NavigationMenuTextItem) == false) goto L13;
            h r5 = ((NavigationMenuTextItem) r4).getMenuItem();
            if (r5 == null) goto L13;
            if (r5.getItemId() != r0) goto L13;
            setCheckedItem(r5);
        L13:
            r3 = r3 + 1;
        L14:
            this.updateSuspended = false;
            prepareMenuItems();
        L15:
            SparseArray r8 = r7.getSparseParcelableArray("android:menu:action_views");
            if (r8 == null) goto L33;
            int r6 = this.items.size();
        L18:
            if (r1 >= r6) goto L45;
            NavigationMenuItem r9 = this.items.get(r1);
            if ((r9 instanceof NavigationMenuTextItem) == false) goto L32;
            h r10 = ((NavigationMenuTextItem) r9).getMenuItem();
            if (r10 == null) goto L32;
            View r11 = r10.getActionView();
            if (r11 == null) goto L32;
            ParcelableSparseArray r12 = (ParcelableSparseArray) r8.get(r10.getItemId());
            if (r12 == null) goto L32;
            r11.restoreHierarchyState(r12);
        L32:
            r1 = r1 + 1;
            goto L18
        L45:
            return;
        }

        public void setCheckedItem(@NonNull h r3) {
            if (this.checkedItem != r3) goto L5;
            return;
        L5:
            if (r3.isCheckable() == false) goto L13;
            h r0 = this.checkedItem;
            if (r0 == null) goto L10;
            r0.setChecked(false);
        L10:
            this.checkedItem = r3;
            r3.setChecked(true);
            return;
        }

        public void setUpdateSuspended(boolean r1) {
            this.updateSuspended = r1;
        }

        public void update() {
            prepareMenuItems();
            notifyDataSetChanged();
        }
    }

    private static class NavigationMenuHeaderItem implements NavigationMenuItem {
        NavigationMenuHeaderItem() {
        }
    }

    private interface NavigationMenuItem {
    }

    private static class NavigationMenuSeparatorItem implements NavigationMenuItem {
        private final int paddingBottom;
        private final int paddingTop;

        public NavigationMenuSeparatorItem(int r1, int r2) {
            this.paddingTop = r1;
            this.paddingBottom = r2;
        }

        public int getPaddingBottom() {
            return this.paddingBottom;
        }

        public int getPaddingTop() {
            return this.paddingTop;
        }
    }

    private static class NavigationMenuTextItem implements NavigationMenuItem {
        private final h menuItem;
        boolean needsEmptyIcon;

        NavigationMenuTextItem(h r1) {
            this.menuItem = r1;
        }

        public h getMenuItem() {
            return this.menuItem;
        }
    }

    private class NavigationMenuViewAccessibilityDelegate extends w {
        final /* synthetic */ NavigationMenuPresenter this$0;

        NavigationMenuViewAccessibilityDelegate(@NonNull NavigationMenuPresenter r1, RecyclerView r2) {
            this.this$0 = r1;
            super(r2);
        }

        @Override // androidx.recyclerview.widget.w, androidx.core.view.a
        public void onInitializeAccessibilityNodeInfo(View r2, @NonNull j r3) {
            super.onInitializeAccessibilityNodeInfo(r2, r3);
            r3.f0(j.b.a(this.this$0.adapter.getRowCount(), 0, false));
        }
    }

    private static class NormalViewHolder extends ViewHolder {
        public NormalViewHolder(@NonNull LayoutInflater r3, ViewGroup r4, View.OnClickListener r5) {
            super(r3.inflate(R.layout.design_navigation_item, r4, false));
            this.itemView.setOnClickListener(r5);
        }
    }

    private static class SeparatorViewHolder extends ViewHolder {
        public SeparatorViewHolder(@NonNull LayoutInflater r3, ViewGroup r4) {
            super(r3.inflate(R.layout.design_navigation_item_separator, r4, false));
        }
    }

    private static class SubheaderViewHolder extends ViewHolder {
        public SubheaderViewHolder(@NonNull LayoutInflater r3, ViewGroup r4) {
            super(r3.inflate(R.layout.design_navigation_item_subheader, r4, false));
        }
    }

    private static abstract class ViewHolder extends RecyclerView.a0 {
        public ViewHolder(View r1) {
            super(r1);
        }
    }

    public NavigationMenuPresenter() {
        this.isBehindStatusBar = true;
        this.overScrollMode = -1;
        this.onClickListener = new AnonymousClass1(this);
    }

    static /* synthetic */ int access$000(NavigationMenuPresenter r0) {
        return r0.itemMaxLines;
    }

    private void updateTopPadding() {
        if (this.headerLayout.getChildCount() == 0) goto L5;
    L7:
        int r0 = 0;
    L8:
        NavigationMenuView r2 = this.menuView;
        r2.setPadding(0, r0, 0, r2.getPaddingBottom());
        return;
    L5:
        if (this.isBehindStatusBar == false) goto L7;
        r0 = this.paddingTopDefault;
        goto L8
    }

    public void addHeaderView(@NonNull View r3) {
        this.headerLayout.addView(r3);
        NavigationMenuView r4 = this.menuView;
        r4.setPadding(0, 0, 0, r4.getPaddingBottom());
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean collapseItemActionView(f r1, h r2) {
        return false;
    }

    public void dispatchApplyWindowInsets(@NonNull WindowInsetsCompat r5) {
        int r0 = r5.l();
        if (this.paddingTopDefault == r0) goto L5;
        this.paddingTopDefault = r0;
        updateTopPadding();
    L5:
        NavigationMenuView r1 = this.menuView;
        r1.setPadding(0, r1.getPaddingTop(), 0, r5.i());
        ViewCompat.j(this.headerLayout, r5);
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean expandItemActionView(f r1, h r2) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean flagActionItems() {
        return false;
    }

    @Nullable
    public h getCheckedItem() {
        return this.adapter.getCheckedItem();
    }

    public int getHeaderCount() {
        return this.headerLayout.getChildCount();
    }

    public View getHeaderView(int r2) {
        return this.headerLayout.getChildAt(r2);
    }

    @Override // androidx.appcompat.view.menu.l
    public int getId() {
        return this.id;
    }

    @Nullable
    public Drawable getItemBackground() {
        return this.itemBackground;
    }

    public int getItemHorizontalPadding() {
        return this.itemHorizontalPadding;
    }

    public int getItemIconPadding() {
        return this.itemIconPadding;
    }

    public int getItemMaxLines() {
        return this.itemMaxLines;
    }

    @Nullable
    public ColorStateList getItemTextColor() {
        return this.textColor;
    }

    @Nullable
    public ColorStateList getItemTintList() {
        return this.iconTintList;
    }

    public m getMenuView(ViewGroup r4) {
        if (this.menuView != null) goto L12;
        NavigationMenuView r5 = (NavigationMenuView) this.layoutInflater.inflate(R.layout.design_navigation_menu, r4, false);
        this.menuView = r5;
        r5.setAccessibilityDelegateCompat(new NavigationMenuViewAccessibilityDelegate(this, this.menuView));
        if (this.adapter != null) goto L7;
        this.adapter = new NavigationMenuAdapter(this);
    L7:
        int r6 = this.overScrollMode;
        if (r6 == (-1)) goto L10;
        this.menuView.setOverScrollMode(r6);
    L10:
        this.headerLayout = (LinearLayout) this.layoutInflater.inflate(R.layout.design_navigation_item_header, this.menuView, false);
        this.menuView.setAdapter(this.adapter);
    L12:
        return this.menuView;
    }

    public View inflateHeaderView(@LayoutRes int r4) {
        View r5 = this.layoutInflater.inflate(r4, this.headerLayout, false);
        addHeaderView(r5);
        return r5;
    }

    @Override // androidx.appcompat.view.menu.l
    public void initForMenu(@NonNull Context r2, @NonNull f r3) {
        this.layoutInflater = LayoutInflater.from(r2);
        this.menu = r3;
        this.paddingSeparator = r2.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    public boolean isBehindStatusBar() {
        return this.isBehindStatusBar;
    }

    @Override // androidx.appcompat.view.menu.l
    public void onCloseMenu(f r2, boolean r3) {
        l.a r0 = this.callback;
        if (r0 == null) goto L6;
        r0.onCloseMenu(r2, r3);
        return;
    }

    @Override // androidx.appcompat.view.menu.l
    public void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof Bundle) == false) goto L14;
        Bundle r4 = (Bundle) r3;
        SparseArray<Parcelable> r0 = r4.getSparseParcelableArray("android:menu:list");
        if (r0 == null) goto L7;
        this.menuView.restoreHierarchyState(r0);
    L7:
        Bundle r1 = r4.getBundle("android:menu:adapter");
        if (r1 == null) goto L10;
        this.adapter.restoreInstanceState(r1);
    L10:
        SparseArray<Parcelable> r5 = r4.getSparseParcelableArray("android:menu:header");
        if (r5 == null) goto L15;
        this.headerLayout.restoreHierarchyState(r5);
        return;
    L15:
        return;
    }

    @Override // androidx.appcompat.view.menu.l
    @NonNull
    public Parcelable onSaveInstanceState() {
        Bundle r0 = new Bundle();
        if (this.menuView == null) goto L5;
        SparseArray<Parcelable> r1 = new SparseArray();
        this.menuView.saveHierarchyState(r1);
        r0.putSparseParcelableArray("android:menu:list", r1);
    L5:
        NavigationMenuAdapter r2 = this.adapter;
        if (r2 == null) goto L9;
        r0.putBundle("android:menu:adapter", r2.createInstanceState());
    L9:
        if (this.headerLayout == null) goto L11;
        SparseArray<Parcelable> r3 = new SparseArray();
        this.headerLayout.saveHierarchyState(r3);
        r0.putSparseParcelableArray("android:menu:header", r3);
    L11:
        return r0;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean onSubMenuSelected(q r1) {
        return false;
    }

    public void removeHeaderView(@NonNull View r4) {
        this.headerLayout.removeView(r4);
        if (this.headerLayout.getChildCount() != 0) goto L6;
        NavigationMenuView r5 = this.menuView;
        r5.setPadding(0, this.paddingTopDefault, 0, r5.getPaddingBottom());
        return;
    }

    public void setBehindStatusBar(boolean r2) {
        if (this.isBehindStatusBar == r2) goto L6;
        this.isBehindStatusBar = r2;
        updateTopPadding();
        return;
    }

    @Override // androidx.appcompat.view.menu.l
    public void setCallback(l.a r1) {
        this.callback = r1;
    }

    public void setCheckedItem(@NonNull h r2) {
        this.adapter.setCheckedItem(r2);
    }

    public void setId(int r1) {
        this.id = r1;
    }

    public void setItemBackground(@Nullable Drawable r1) {
        this.itemBackground = r1;
        updateMenuView(false);
    }

    public void setItemHorizontalPadding(int r1) {
        this.itemHorizontalPadding = r1;
        updateMenuView(false);
    }

    public void setItemIconPadding(int r1) {
        this.itemIconPadding = r1;
        updateMenuView(false);
    }

    public void setItemIconSize(@Dimension int r2) {
        if (this.itemIconSize == r2) goto L6;
        this.itemIconSize = r2;
        this.hasCustomItemIconSize = true;
        updateMenuView(false);
        return;
    }

    public void setItemIconTintList(@Nullable ColorStateList r1) {
        this.iconTintList = r1;
        updateMenuView(false);
    }

    public void setItemMaxLines(int r1) {
        this.itemMaxLines = r1;
        updateMenuView(false);
    }

    public void setItemTextAppearance(@StyleRes int r1) {
        this.textAppearance = r1;
        this.textAppearanceSet = true;
        updateMenuView(false);
    }

    public void setItemTextColor(@Nullable ColorStateList r1) {
        this.textColor = r1;
        updateMenuView(false);
    }

    public void setOverScrollMode(int r2) {
        this.overScrollMode = r2;
        NavigationMenuView r0 = this.menuView;
        if (r0 == null) goto L6;
        r0.setOverScrollMode(r2);
        return;
    }

    public void setUpdateSuspended(boolean r2) {
        NavigationMenuAdapter r0 = this.adapter;
        if (r0 == null) goto L6;
        r0.setUpdateSuspended(r2);
        return;
    }

    @Override // androidx.appcompat.view.menu.l
    public void updateMenuView(boolean r1) {
        NavigationMenuAdapter r2 = this.adapter;
        if (r2 == null) goto L6;
        r2.update();
        return;
    }
}
