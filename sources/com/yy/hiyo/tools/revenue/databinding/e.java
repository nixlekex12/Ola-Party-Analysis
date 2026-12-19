package com.yy.hiyo.tools.revenue.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class e implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYView b;

    @NonNull
    public final CircleImageView c;

    @NonNull
    public final YYTextView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final RoundImageView i;

    private e(@NonNull YYConstraintLayout r1, @NonNull YYView r2, @NonNull CircleImageView r3, @NonNull YYTextView r4, @NonNull RecycleImageView r5, @NonNull YYConstraintLayout r6, @NonNull YYTextView r7, @NonNull RoundImageView r8) {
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
    public static e a(@NonNull View r11) {
        int r0 = R.id.channelContainer;
        YYView r4 = (YYView) androidx.viewbinding.b.a(r11, R.id.channelContainer);
        if (r4 == null) goto L17;
        r0 = R.id.channelCoverIv;
        CircleImageView r5 = (CircleImageView) androidx.viewbinding.b.a(r11, R.id.channelCoverIv);
        if (r5 == null) goto L17;
        r0 = R.id.channelNameTv;
        YYTextView r6 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.channelNameTv);
        if (r6 == null) goto L17;
        r0 = R.id.closeIv;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r11, R.id.closeIv);
        if (r7 == null) goto L17;
        YYConstraintLayout r8 = (YYConstraintLayout) r11;
        r0 = R.id.joinTv;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r11, R.id.joinTv);
        if (r9 == null) goto L17;
        r0 = R.id.rootBgView;
        RoundImageView r10 = (RoundImageView) androidx.viewbinding.b.a(r11, R.id.rootBgView);
        if (r10 == null) goto L17;
        return new e(r8, r4, r5, r6, r7, r8, r9, r10);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r11.getResources().getResourceName(r0)));
    }

    @NonNull
    public static e c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.float_msg_fans_club_join_view, r3, false);
        if (r4 == false) goto L6;
        r3.addView(r5);
    L6:
        return a(r5);
    }

    @NonNull
    public YYConstraintLayout b() {
        return this.a;
    }

    @Override // androidx.viewbinding.a
    @NonNull
    public /* bridge */ /* synthetic */ View getRoot() {
        return b();
    }
}
