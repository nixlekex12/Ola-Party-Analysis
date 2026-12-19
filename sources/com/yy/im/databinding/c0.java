package com.yy.im.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.live.party.R;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.hiyo.cactivity.base.view.ActStatusView;
import com.yy.im.ui.widget.ImTimeTextView;
import com.yy.weight.YYPlaceHolderView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes9.dex */
public final class c0 implements androidx.viewbinding.a {

    @NonNull
    private final YYConstraintLayout a;

    @NonNull
    public final YYPlaceHolderView b;

    @NonNull
    public final YYView c;

    @NonNull
    public final YYView d;

    @NonNull
    public final RoundImageView f;

    @NonNull
    public final ActStatusView g;

    @NonNull
    public final YYTextView h;

    @NonNull
    public final YYTextView i;

    @NonNull
    public final ImTimeTextView j;

    @NonNull
    public final YYTextView k;

    private c0(@NonNull YYConstraintLayout r1, @NonNull YYPlaceHolderView r2, @NonNull YYView r3, @NonNull YYView r4, @NonNull RoundImageView r5, @NonNull ActStatusView r6, @NonNull YYTextView r7, @NonNull YYTextView r8, @NonNull ImTimeTextView r9, @NonNull YYTextView r10) {
        this.a = r1;
        this.b = r2;
        this.c = r3;
        this.d = r4;
        this.f = r5;
        this.g = r6;
        this.h = r7;
        this.i = r8;
        this.j = r9;
        this.k = r10;
    }

    @NonNull
    public static c0 a(@NonNull View r13) {
        int r0 = R.id.actAward;
        YYPlaceHolderView r4 = (YYPlaceHolderView) androidx.viewbinding.b.a(r13, R.id.actAward);
        if (r4 == null) goto L23;
        r0 = R.id.bottomMask;
        YYView r5 = (YYView) androidx.viewbinding.b.a(r13, R.id.bottomMask);
        if (r5 == null) goto L23;
        r0 = R.id.divider;
        YYView r6 = (YYView) androidx.viewbinding.b.a(r13, R.id.divider);
        if (r6 == null) goto L23;
        r0 = R.id.ivCover;
        RoundImageView r7 = (RoundImageView) androidx.viewbinding.b.a(r13, R.id.ivCover);
        if (r7 == null) goto L23;
        r0 = R.id.statusView;
        ActStatusView r8 = (ActStatusView) androidx.viewbinding.b.a(r13, R.id.statusView);
        if (r8 == null) goto L23;
        r0 = R.id.tv_content;
        YYTextView r9 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_content);
        if (r9 == null) goto L23;
        r0 = R.id.tvTheme;
        YYTextView r10 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tvTheme);
        if (r10 == null) goto L23;
        r0 = R.id.tv_time;
        ImTimeTextView r11 = (ImTimeTextView) androidx.viewbinding.b.a(r13, R.id.tv_time);
        if (r11 == null) goto L23;
        r0 = R.id.tv_tips;
        YYTextView r12 = (YYTextView) androidx.viewbinding.b.a(r13, R.id.tv_tips);
        if (r12 == null) goto L23;
        return new c0((YYConstraintLayout) r13, r4, r5, r6, r7, r8, r9, r10, r11, r12);
    L23:
        throw new NullPointerException("Missing required view with ID: ".concat(r13.getResources().getResourceName(r0)));
    }

    @NonNull
    public static c0 c(@NonNull LayoutInflater r2, @Nullable ViewGroup r3, boolean r4) {
        View r5 = r2.inflate(R.layout.layout_item_im_channel_act_notice, r3, false);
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
