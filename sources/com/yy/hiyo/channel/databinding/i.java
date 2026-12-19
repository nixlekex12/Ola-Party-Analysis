package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class i implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    private i(@NonNull View r1, @NonNull YYImageView r2, @NonNull YYImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static i a(@NonNull View r4) {
        int r0 = R.id.mIvBg;
        YYImageView r1 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.mIvBg);
        if (r1 == null) goto L11;
        r0 = R.id.mIvIcon;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.mIvIcon);
        if (r2 == null) goto L11;
        r0 = R.id.mTvCurrentLuckyBagNum;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.mTvCurrentLuckyBagNum);
        if (r3 == null) goto L11;
        return new i(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static i b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_family_lucky_bag_float_layout, r2);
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
