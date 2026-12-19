package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.hago.android.discover.DiscoverTabPage;
import com.live.party.R;
import com.yy.appbase.ui.widget.bar.SimpleTitleBar;
import com.yy.base.imageloader.view.RecycleImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class r implements androidx.viewbinding.a {

    @NonNull
    private final ConstraintLayout a;

    @NonNull
    public final DiscoverTabPage b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final SimpleTitleBar d;

    private r(@NonNull ConstraintLayout r1, @NonNull DiscoverTabPage r2, @NonNull RecycleImageView r3, @NonNull SimpleTitleBar r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static r a(@NonNull View r4) {
        int r0 = R.id.discover_tab_page;
        DiscoverTabPage r1 = (DiscoverTabPage) androidx.viewbinding.b.a(r4, R.id.discover_tab_page);
        if (r1 == null) goto L11;
        r0 = R.id.myInfluenceIv;
        RecycleImageView r2 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.myInfluenceIv);
        if (r2 == null) goto L11;
        r0 = R.id.title_bar;
        SimpleTitleBar r3 = (SimpleTitleBar) androidx.viewbinding.b.a(r4, R.id.title_bar);
        if (r3 == null) goto L11;
        return new r((ConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static r c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_old_discover_window, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public ConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
