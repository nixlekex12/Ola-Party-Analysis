package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.hiyo.channel.component.base.ui.banner.ExtendedBanner;

/* JADX INFO: loaded from: classes7.dex */
public final class j4 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final ExtendedBanner b;

    private j4(@NonNull View r1, @NonNull ExtendedBanner r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static j4 a(@NonNull View r2) {
        ExtendedBanner r1 = (ExtendedBanner) androidx.viewbinding.b.a(r2, R.id.voice_banner);
        if (r1 == null) goto L7;
        return new j4(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.voice_banner)));
    }

    @NonNull
    public static j4 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_scroll_view_pager, r2);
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
