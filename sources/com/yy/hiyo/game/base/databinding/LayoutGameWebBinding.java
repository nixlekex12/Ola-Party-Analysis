package com.yy.hiyo.game.base.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.viewbinding.a;
import androidx.viewbinding.b;
import com.live.party.R;
import com.yy.appbase.ui.webview.WebViewPage;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;

/* JADX INFO: loaded from: classes8.dex */
public final class LayoutGameWebBinding implements a {

    @NonNull
    private final YYConstraintLayout rootView;

    @NonNull
    public final WebViewPage viewPage;

    private LayoutGameWebBinding(@NonNull YYConstraintLayout r1, @NonNull WebViewPage r2) {
        this.rootView = r1;
        this.viewPage = r2;
    }

    @NonNull
    public static LayoutGameWebBinding bind(@NonNull View r2) {
        WebViewPage r1 = (WebViewPage) b.a(r2, R.id.view_page);
        if (r1 == null) goto L7;
        return new LayoutGameWebBinding((YYConstraintLayout) r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.view_page)));
    }

    @NonNull
    public static LayoutGameWebBinding inflate(@NonNull LayoutInflater r2) {
        return inflate(r2, null, false);
    }

    @NonNull
    public static LayoutGameWebBinding inflate(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_game_web, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return bind(r5);
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return getRoot();
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public YYConstraintLayout getRoot() {
        return this.rootView;
    }
}
