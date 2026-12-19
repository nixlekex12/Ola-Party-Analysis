package com.yy.hiyo.channel.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;

/* JADX INFO: loaded from: classes7.dex */
public final class g implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final YYTextView c;

    @NonNull
    public final YYTextView d;

    private g(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull YYTextView r3, @NonNull YYTextView r4) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
    }

    @NonNull
    public static g a(@NonNull View r4) {
        int r0 = R.id.mIvRewardIcon;
        RecycleImageView r1 = (RecycleImageView) androidx.viewbinding.b.a(r4, R.id.mIvRewardIcon);
        if (r1 == null) goto L11;
        r0 = R.id.mTvRewardCount;
        YYTextView r2 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.mTvRewardCount);
        if (r2 == null) goto L11;
        r0 = R.id.mTvRewardName;
        YYTextView r3 = (YYTextView) androidx.viewbinding.b.a(r4, R.id.mTvRewardName);
        if (r3 == null) goto L11;
        return new g(r4, r1, r2, r3);
    L11:
        throw new NullPointerException("Missing required view with ID: ".concat(r4.getResources().getResourceName(r0)));
    }

    @NonNull
    public static g b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.channel_endpage_star_level_upgrade_reward_layout, r2);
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
