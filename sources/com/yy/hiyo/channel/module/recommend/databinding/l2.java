package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class l2 implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    private l2(@NonNull View r1, @NonNull CircleImageView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
    }

    @NonNull
    public static l2 a(@NonNull View r8) {
        int r0 = R.id.ivAnchorAvatar;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r8, R.id.ivAnchorAvatar);
        if (r4 == null) goto L13;
        r0 = R.id.ivCover;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.ivCover);
        if (r5 == null) goto L13;
        r0 = R.id.ivRing;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r8, R.id.ivRing);
        if (r6 == null) goto L13;
        r0 = R.id.tvTitle;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r8, R.id.tvTitle);
        if (r7 == null) goto L13;
        return new l2(r8, r4, r5, r6, r7);
    L13:
        throw new NullPointerException("Missing required view with ID: ".concat(r8.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l2 b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_official_recommend_small_card, r2);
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
