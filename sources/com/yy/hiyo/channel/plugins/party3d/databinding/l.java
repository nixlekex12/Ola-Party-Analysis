package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYView c;

    private l(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYView r3) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
    }

    @NonNull
    public static l a(@NonNull View r3) {
        int r0 = R.id.ivIcon;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r3, R.id.ivIcon);
        if (r1 == null) goto L9;
        r0 = R.id.redDot;
        YYView r2 = (YYView) androidx.viewbinding.b.a(r3, R.id.redDot);
        if (r2 == null) goto L9;
        return new l(r3, r1, r2);
    L9:
        throw new NullPointerException("Missing required view with ID: ".concat(r3.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_party3d_publicscreen_switch, r2);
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
