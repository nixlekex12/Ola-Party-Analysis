package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYToolBar;
import com.yy.hiyo.channel.component.youtubeshare.search.SearchWebViewPage;

/* JADX INFO: loaded from: classes7.dex */
public final class n4 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final YYToolBar c;

    @NonNull
    public final SearchWebViewPage d;

    private n4(@NonNull YYConstraintLayout r1, @NonNull YYFrameLayout r2, @NonNull YYToolBar r3, @NonNull SearchWebViewPage r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static n4 a(@NonNull View r4) {
        int r0 = R.id.fl_container;
        YYFrameLayout r1 = (YYFrameLayout) androidx.viewbinding.b.a(r4, R.id.fl_container);
        if (r1 == null) goto L11;
        r0 = R.id.toolBar;
        YYToolBar r2 = (YYToolBar) androidx.viewbinding.b.a(r4, R.id.toolBar);
        if (r2 == null) goto L11;
        r0 = R.id.wv_share_player;
        SearchWebViewPage r3 = (SearchWebViewPage) androidx.viewbinding.b.a(r4, R.id.wv_share_player);
        if (r3 == null) goto L11;
        return new n4((YYConstraintLayout) r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n4 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_share_link_player_page, r3, false);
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
