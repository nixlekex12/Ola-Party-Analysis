package com.yy.hiyo.plugintools.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYView;

/* JADX INFO: loaded from: classes9.dex */
public final class n implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final YYView f;

    private n(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYImageView r4, @NonNull YYView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static n a(@NonNull View r8) {
        int r0 = R.id.bgImg;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.bgImg);
        if (r4 == null) goto L13;
        r0 = R.id.bgRotateImg;
        YYImageView r5 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.bgRotateImg);
        if (r5 == null) goto L13;
        r0 = R.id.budRedheadImg;
        YYImageView r6 = (YYImageView) androidx.viewbinding.b.a(r8, R.id.budRedheadImg);
        if (r6 == null) goto L13;
        r0 = R.id.header;
        YYView r7 = (YYView) androidx.viewbinding.b.a(r8, R.id.header);
        if (r7 == null) goto L13;
        return new n(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static n b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_seat_select_anim_view, r2);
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
