package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.l;
import androidx.appcompat.view.menu.m;
import androidx.appcompat.view.menu.q;
import com.google.android.material.badge.BadgeDrawable;
import com.google.android.material.badge.BadgeUtils;
import com.google.android.material.internal.ParcelableSparseArray;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class BottomNavigationPresenter implements l {
    private int id;
    private f menu;
    private BottomNavigationMenuView menuView;
    private boolean updateSuspended;

    static class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = null;

        @Nullable
        ParcelableSparseArray badgeSavedStates;
        int selectedItemId;

        static {
            CREATOR = new AnonymousClass1();
        }

        SavedState() {
        }

        SavedState(@NonNull Parcel r2) {
            this.selectedItemId = r2.readInt();
            this.badgeSavedStates = (ParcelableSparseArray) r2.readParcelable(getClass().getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NonNull Parcel r2, int r3) {
            r2.writeInt(this.selectedItemId);
            r2.writeParcelable(this.badgeSavedStates, 0);
        }
    }

    public BottomNavigationPresenter() {
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean collapseItemActionView(f r1, h r2) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean expandItemActionView(f r1, h r2) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean flagActionItems() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.l
    public int getId() {
        return this.id;
    }

    public m getMenuView(ViewGroup r1) {
        return this.menuView;
    }

    @Override // androidx.appcompat.view.menu.l
    public void initForMenu(Context r1, f r2) {
        this.menu = r2;
        this.menuView.initialize(r2);
    }

    @Override // androidx.appcompat.view.menu.l
    public void onCloseMenu(f r1, boolean r2) {
    }

    @Override // androidx.appcompat.view.menu.l
    public void onRestoreInstanceState(Parcelable r3) {
        if ((r3 instanceof SavedState) == false) goto L6;
        SavedState r4 = (SavedState) r3;
        this.menuView.tryRestoreSelectedItemId(r4.selectedItemId);
        SparseArray<BadgeDrawable> r5 = BadgeUtils.createBadgeDrawablesFromSavedStates(this.menuView.getContext(), r4.badgeSavedStates);
        this.menuView.setBadgeDrawables(r5);
        return;
    }

    @Override // androidx.appcompat.view.menu.l
    @NonNull
    public Parcelable onSaveInstanceState() {
        SavedState r0 = new SavedState();
        r0.selectedItemId = this.menuView.getSelectedItemId();
        r0.badgeSavedStates = BadgeUtils.createParcelableBadgeStates(this.menuView.getBadgeDrawables());
        return r0;
    }

    @Override // androidx.appcompat.view.menu.l
    public boolean onSubMenuSelected(q r1) {
        return false;
    }

    public void setBottomNavigationMenuView(BottomNavigationMenuView r1) {
        this.menuView = r1;
    }

    @Override // androidx.appcompat.view.menu.l
    public void setCallback(l.a r1) {
    }

    public void setId(int r1) {
        this.id = r1;
    }

    public void setUpdateSuspended(boolean r1) {
        this.updateSuspended = r1;
    }

    @Override // androidx.appcompat.view.menu.l
    public void updateMenuView(boolean r2) {
        if (this.updateSuspended == false) goto L5;
        return;
    L5:
        if (r2 == false) goto L7;
        this.menuView.buildMenuView();
        return;
    L7:
        this.menuView.updateMenuView();
    }
}
