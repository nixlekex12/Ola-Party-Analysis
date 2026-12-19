package com.hago.android.discover.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.weight.image.CircleImageView;

/* JADX INFO: loaded from: classes3.dex */
public final class w implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RecycleImageView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final CircleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final CircleImageView h;

    @NonNull
    public final YYTextView i;

    private w(@NonNull View r1, @NonNull RecycleImageView r2, @NonNull CircleImageView r3, @NonNull RecycleImageView r4, @NonNull CircleImageView r5, @NonNull RecycleImageView r6, @NonNull CircleImageView r7, @NonNull YYTextView r8) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
    }

    @NonNull
    public static w a(@NonNull View r11) {
        int r0 = R.id.firstRankAvatarFrameIv;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.firstRankAvatarFrameIv);
        if (r4 == null) goto L19;
        r0 = R.id.firstRankIv;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.firstRankIv);
        if (r5 == null) goto L19;
        r0 = R.id.secondRankAvatarFrameIv;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.secondRankAvatarFrameIv);
        if (r6 == null) goto L19;
        r0 = R.id.secondRankIv;
        CircleImageView r7 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.secondRankIv);
        if (r7 == null) goto L19;
        r0 = R.id.thirdRankAvatarFrameIv;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.thirdRankAvatarFrameIv);
        if (r8 == null) goto L19;
        r0 = R.id.thirdRankIv;
        CircleImageView r9 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.thirdRankIv);
        if (r9 == null) goto L19;
        r0 = R.id.titleTv;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.titleTv);
        if (r10 == null) goto L19;
        return new w(r11, r4, r5, r6, r7, r8, r9, r10);
    L19:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static w b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.view_discover_rank_list_item_v2, r2);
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
