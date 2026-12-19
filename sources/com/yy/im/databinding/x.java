package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class x implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final CircleImageView d;

    private x(@NonNull View r1, @NonNull YYImageView r2, @NonNull CircleImageView r3, @NonNull CircleImageView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static x a(@NonNull View r4) {
        int r0 = R.id.ivGameWinMask;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.ivGameWinMask);
        if (r1 == null) goto L11;
        r0 = R.id.ivHeader;
        CircleImageView r2 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.ivHeader);
        if (r2 == null) goto L11;
        r0 = R.id.ivHeaderBg;
        CircleImageView r3 = (CircleImageView) androidx.viewbinding.b.a(r4, R.id.ivHeaderBg);
        if (r3 == null) goto L11;
        return new x(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static x b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_im_game_header, r2);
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
