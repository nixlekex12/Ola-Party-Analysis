package com.yy.hiyo.channel.module.recommend.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYLinearLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.CircleImageView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class t implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final CircleImageView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final YYLinearLayout d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYView h;

    private t(@NonNull YYConstraintLayout r1, @NonNull CircleImageView r2, @NonNull RoundImageView r3, @NonNull YYLinearLayout r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static t a(@NonNull View r10) {
        int r0 = R.id.ivFlag;
        CircleImageView r4 = (CircleImageView) androidx.viewbinding.b.a(r10, R.id.ivFlag);
        if (r4 == null) goto L17;
        r0 = R.id.ivLiveCover;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.ivLiveCover);
        if (r5 == null) goto L17;
        r0 = R.id.llOnline;
        YYLinearLayout r6 = (YYLinearLayout) androidx.viewbinding.b.a(r10, R.id.llOnline);
        if (r6 == null) goto L17;
        r0 = R.id.tvName;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvName);
        if (r7 == null) goto L17;
        r0 = R.id.tvOnlineCount;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvOnlineCount);
        if (r8 == null) goto L17;
        r0 = R.id.viewBg;
        YYView r9 = (YYView) androidx.viewbinding.b.a(r10, R.id.viewBg);
        if (r9 == null) goto L17;
        return new t((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static t c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.channel_list_item_radio, r3, false);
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
