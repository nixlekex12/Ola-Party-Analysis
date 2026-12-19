package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final YYFrameLayout a;

    private n(@NonNull YYFrameLayout r1) {
        this.a = r1;
    }

    @NonNull
    public static n a(@NonNull View r1) {
        if (r1 == null) goto L6;
        return new n((YYFrameLayout) r1);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static n c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_discover_revenue_blcok, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYFrameLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
