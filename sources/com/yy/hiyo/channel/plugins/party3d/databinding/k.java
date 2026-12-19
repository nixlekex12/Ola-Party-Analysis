package com.yy.hiyo.channel.plugins.party3d.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Group;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class k implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final Group b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    private k(@NonNull View r1, @NonNull Group r2, @NonNull YYImageView r3, @NonNull YYTextView r4, @NonNull YYTextView r5, @NonNull YYTextView r6) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
    }

    @NonNull
    public static k a(@NonNull View r9) {
        int r0 = R.id.group_upgrading;
        Group r4 = (Group) androidx.viewbinding.b.a(r9, R.id.group_upgrading);
        if (r4 == null) goto L15;
        r0 = R.id.iv_banner;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r9, R.id.iv_banner);
        if (r5 == null) goto L15;
        r0 = R.id.tv_countdown;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_countdown);
        if (r6 == null) goto L15;
        r0 = R.id.tv_title;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_title);
        if (r7 == null) goto L15;
        r0 = R.id.tv_upgraded;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r9, R.id.tv_upgraded);
        if (r8 == null) goto L15;
        return new k(r9, r4, r5, r6, r7, r8);
    L15:
        throw new NullPointerException("Missing required view with ID: ".concat(r9.getResources().getResourceName(r0)));
    }

    @NonNull
    public static k b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_party_3d_furniture_banner, r2);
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
