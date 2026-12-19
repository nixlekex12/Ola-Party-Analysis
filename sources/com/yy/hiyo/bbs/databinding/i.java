package com.yy.hiyo.bbs.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYLinearLayout;

/* JADX INFO: loaded from: classes6.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYLinearLayout b;

    private i(@NonNull View r1, @NonNull YYLinearLayout r2) {
        this.a = r1;
        this.b = r2;
    }

    @NonNull
    public static i a(@NonNull View r2) {
        YYLinearLayout r1 = (YYLinearLayout) androidx.viewbinding.b.a(r2, R.id.bannerContainer);
        if (r1 == null) goto L7;
        return new i(r2, r1);
    L7:
        throw new NullPointerException("Missing required view with ID: ".concat(r2.getResources().getResourceName(R.id.bannerContainer)));
    }

    @NonNull
    public static i b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.bbs_square_top_banner, r2);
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
