package com.google.android.material.internal;

import android.content.Context;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.f;
import androidx.appcompat.view.menu.h;
import androidx.appcompat.view.menu.q;

/* JADX INFO: loaded from: classes3.dex */
@RestrictTo
public class NavigationSubMenu extends q {
    public NavigationSubMenu(Context r1, NavigationMenu r2, h r3) {
        super(r1, r2, r3);
    }

    @Override // androidx.appcompat.view.menu.f
    public void onItemsChanged(boolean r2) {
        super.onItemsChanged(r2);
        ((f) getParentMenu()).onItemsChanged(r2);
    }
}
