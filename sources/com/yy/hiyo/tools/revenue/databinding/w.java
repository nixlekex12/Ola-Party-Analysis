package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.banner.Banner;

/* JADX INFO: loaded from: classes9.dex */
public final class w implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final Banner b;

    private w(@NonNull View r1, @NonNull Banner r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static w a(@NonNull View r2) {
        Banner r1 = (Banner) androidx.viewbinding.b.a(r2, R.id.banner);
        if (r1 == null) goto L7;
        return new w(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.banner)));
    }

    @NonNull
    public static w b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_mic_effect_preview_view_page, r2);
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
