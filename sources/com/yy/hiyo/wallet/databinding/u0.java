package com.yy.hiyo.wallet.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.weight.textview.MarqueeTextView;

/* JADX INFO: loaded from: classes9.dex */
public final class u0 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYImageView c;

    @NonNull
    public final MarqueeTextView d;

    private u0(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull YYImageView r3, @NonNull MarqueeTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static u0 a(@NonNull View r4) {
        int r0 = R.id.mIvIcon;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.mIvIcon);
        if (r1 == null) goto L11;
        r0 = R.id.mIvRightArrow;
        YYImageView r2 = (YYImageView) androidx.viewbinding.b.a(r4, R.id.mIvRightArrow);
        if (r2 == null) goto L11;
        r0 = R.id.mTvContent;
        MarqueeTextView r3 = (MarqueeTextView) androidx.viewbinding.b.a(r4, R.id.mTvContent);
        if (r3 == null) goto L11;
        return new u0(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static u0 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.wallet_layout_wallet_braodcast, r2);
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
