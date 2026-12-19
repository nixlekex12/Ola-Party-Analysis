package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.framework.core.ui.svga.YYSvgaImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class h implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYSvgaImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final YYTextView d;

    private h(@NonNull View r1, @NonNull YYSvgaImageView r2, @NonNull YYImageView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static h a(@NonNull View r4) {
        int r0 = R.id.mDynamicImage;
        YYSvgaImageView r1 = (YYSvgaImageView) androidx.viewbinding.b.a(r4, R.id.mDynamicImage);
        if (r1 == null) goto L11;
        r0 = R.id.mIvIcon;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.mIvIcon);
        if (r2 == null) goto L11;
        r0 = R.id.mTvCountdown;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.mTvCountdown);
        if (r3 == null) goto L11;
        return new h(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static h b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_family_lucky_bag_countdown_layout, r2);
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
