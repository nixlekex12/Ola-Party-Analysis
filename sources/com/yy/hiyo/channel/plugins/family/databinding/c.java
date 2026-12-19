package com.yy.hiyo.channel.plugins.family.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.cactivity.base.view.ActStatusView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class c implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final RoundImageView c;

    @NonNull
    public final ActStatusView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYTextView g;

    @NonNull
    public final YYTextView h;

    private c(@NonNull YYConstraintLayout r1, @NonNull YYPlaceHolderView r2, @NonNull RoundImageView r3, @NonNull ActStatusView r4, @NonNull YYTextView r5, @NonNull YYTextView r6, @NonNull YYTextView r7) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
    }

    @NonNull
    public static c a(@NonNull View r10) {
        int r0 = R.id.actAward;
        YYPlaceHolderView r4 = (YYPlaceHolderView) androidx.viewbinding.b.a(r10, R.id.actAward);
        if (r4 == null) goto L17;
        r0 = R.id.ivCover;
        RoundImageView r5 = (RoundImageView) androidx.viewbinding.b.a(r10, R.id.ivCover);
        if (r5 == null) goto L17;
        r0 = R.id.statusView;
        ActStatusView r6 = (ActStatusView) androidx.viewbinding.b.a(r10, R.id.statusView);
        if (r6 == null) goto L17;
        r0 = R.id.tvName;
        YYTextView r7 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvName);
        if (r7 == null) goto L17;
        r0 = R.id.tvNum;
        YYTextView r8 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvNum);
        if (r8 == null) goto L17;
        r0 = R.id.tvTheme;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r10, R.id.tvTheme);
        if (r9 == null) goto L17;
        return new c((YYConstraintLayout) r10, r4, r5, r6, r7, r8, r9);
    L17:
        throw new NullPointerException("Missing required view with ID: ".concat(r10.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_family_act_item, r3, false);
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
