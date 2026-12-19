package com.google.android.material.internal;

import android.content.Context;
import android.view.SubMenu;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class NavigationMenu extends f {
    public NavigationMenu(Context r1) {
        super(r1);
    }

    @Override // androidx.appcompat.view.menu.f, android.view.Menu
    @NonNull
    public SubMenu addSubMenu(int r1, int r2, int r3, CharSequence r4) {
        h r5 = (h) addInternal(r1, r2, r3, r4);
        NavigationSubMenu r6 = new NavigationSubMenu(getContext(), this, r5);
        r5.x(r6);
        return r6;
    }
}
