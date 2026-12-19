package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes3.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final YYView a;

    private g(@NonNull YYView r1) {
        this.a = r1;
    }

    @NonNull
    public static g a(@NonNull View r1) {
        if (r1 == null) goto L6;
        return new g((YYView) r1);
    L6:
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static g c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.item_discover_divider, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYView b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
