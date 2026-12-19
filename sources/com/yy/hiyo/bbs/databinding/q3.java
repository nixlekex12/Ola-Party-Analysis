package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class q3 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final SimpleTitleBar c;

    private q3(@NonNull YYConstraintLayout r1, @NonNull YYFrameLayout r2, @NonNull SimpleTitleBar r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static q3 a(@NonNull View r3) {
        int r0 = R.id.nearbyPage;
        YYFrameLayout r1 = (YYFrameLayout) androidx.viewbinding.b.a(r3, R.id.nearbyPage);
        if (r1 == null) goto L9;
        r0 = R.id.nearbyTitleBar;
        SimpleTitleBar r2 = (SimpleTitleBar) androidx.viewbinding.b.a(r3, R.id.nearbyTitleBar);
        if (r2 == null) goto L9;
        return new q3((YYConstraintLayout) r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static q3 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.window_nearby_share, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
