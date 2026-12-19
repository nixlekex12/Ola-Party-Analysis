package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.banner.Banner;

/* JADX INFO: loaded from: classes3.dex */
public final class u implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final Banner b;

    private u(@NonNull View r1, @NonNull Banner r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static u a(@NonNull View r2) {
        Banner r1 = (Banner) androidx.viewbinding.b.a(r2, R.id.discoverBanner);
        if (r1 == null) goto L7;
        return new u(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.discoverBanner)));
    }

    @NonNull
    public static u b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_discover_banner, r2);
        return a(r2);
    L6:
        throw new NullPointerException("parent");
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public View getRoot() {
        return this.a;
    }
}
