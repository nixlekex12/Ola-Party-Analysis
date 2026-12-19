package com.yy.hiyo.channel.plugins.general.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.appbase.ui.widget.imagelistview.ImageListView;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYConstraintLayout;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.base.memoryrecycle.views.YYView;
import com.yy.weight.image.RoundImageView;

/* JADX INFO: loaded from: classes7.dex */
public final class l implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final RoundImageView b;

    @NonNull
    public final RecycleImageView c;

    @NonNull
    public final RecycleImageView d;

    @NonNull
    public final YYTextView f;

    @NonNull
    public final YYConstraintLayout g;

    @NonNull
    public final ImageListView h;

    @NonNull
    public final YYView i;

    @NonNull
    public final RoundImageView j;

    @NonNull
    public final RecycleImageView k;

    @NonNull
    public final YYConstraintLayout l;

    @NonNull
    public final RecycleImageView m;

    @NonNull
    public final YYTextView n;

    @NonNull
    public final YYTextView o;

    @NonNull
    public final YYTextView p;

    private l(@NonNull View r1, @NonNull RoundImageView r2, @NonNull RecycleImageView r3, @NonNull RecycleImageView r4, @NonNull YYTextView r5, @NonNull YYConstraintLayout r6, @NonNull ImageListView r7, @NonNull YYView r8, @NonNull RoundImageView r9, @NonNull RecycleImageView r10, @NonNull YYConstraintLayout r11, @NonNull RecycleImageView r12, @NonNull YYTextView r13, @NonNull YYTextView r14, @NonNull YYTextView r15) {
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
        this.l = r11;
        this.m = r12;
        this.n = r13;
        this.o = r14;
        this.p = r15;
    }

    @NonNull
    public static l a(@NonNull View r17) {
        int r0 = R.id.avatarBg;
        RoundImageView r2 = (RoundImageView) androidx.viewbinding.b.a(r17, R.id.avatarBg);
        if (r2 == null) goto L33;
        r0 = R.id.emptySeatBg;
        RecycleImageView r3 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.emptySeatBg);
        if (r3 == null) goto L33;
        r0 = R.id.emptySeatLeft;
        RecycleImageView r4 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.emptySeatLeft);
        if (r4 == null) goto L33;
        r0 = R.id.emptySeatTip;
        YYTextView r5 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.emptySeatTip);
        if (r5 == null) goto L33;
        r0 = R.id.emptyWaitGroup;
        YYConstraintLayout r6 = (YYConstraintLayout) androidx.viewbinding.b.a(r17, R.id.emptyWaitGroup);
        if (r6 == null) goto L33;
        r0 = R.id.imageList;
        ImageListView r7 = (ImageListView) androidx.viewbinding.b.a(r17, R.id.imageList);
        if (r7 == null) goto L33;
        r0 = R.id.imageListEnd;
        YYView r8 = (YYView) androidx.viewbinding.b.a(r17, R.id.imageListEnd);
        if (r8 == null) goto L33;
        r0 = R.id.ivAvatar;
        RoundImageView r9 = (RoundImageView) androidx.viewbinding.b.a(r17, R.id.ivAvatar);
        if (r9 == null) goto L33;
        r0 = R.id.ivSeatIcon;
        RecycleImageView r10 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.ivSeatIcon);
        if (r10 == null) goto L33;
        r0 = R.id.mMiniRoot;
        YYConstraintLayout r11 = (YYConstraintLayout) androidx.viewbinding.b.a(r17, R.id.mMiniRoot);
        if (r11 == null) goto L33;
        r0 = R.id.mini_status_ico;
        RecycleImageView r12 = (RecycleImageView) androidx.viewbinding.b.a(r17, R.id.mini_status_ico);
        if (r12 == null) goto L33;
        r0 = R.id.play_type_tip;
        YYTextView r13 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.play_type_tip);
        if (r13 == null) goto L33;
        r0 = R.id.tvNick;
        YYTextView r14 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvNick);
        if (r14 == null) goto L33;
        r0 = R.id.tvOnWaitNum;
        YYTextView r15 = (YYTextView) androidx.viewbinding.b.a(r17, R.id.tvOnWaitNum);
        if (r15 == null) goto L33;
        return new l(r17, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15);
    L33:
        throw new NullPointerException("Missing required view with ID: ".concat(r17.getResources().getResourceName(r0)));
    }

    @NonNull
    public static l b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_group_play_mini_wait_seat_view, r2);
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
