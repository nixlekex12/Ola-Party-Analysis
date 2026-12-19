package com.yy.hiyo.channel.plugins.radio.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import com.live.party.R;
import com.yy.base.imageloader.view.RecycleImageView;
import com.yy.base.memoryrecycle.views.YYFrameLayout;
import com.yy.base.memoryrecycle.views.YYImageView;
import com.yy.base.memoryrecycle.views.YYTextView;
import com.yy.hiyo.channel.plugins.radio.video.top.bar.CharmRecyclerView;
import com.yy.weight.YYPlaceHolderView;

/* JADX INFO: loaded from: classes7.dex */
public final class f implements androidx.viewbinding.a {

    @NonNull
    private final View a;

    @NonNull
    public final YYFrameLayout b;

    @NonNull
    public final YYFrameLayout c;

    @NonNull
    public final YYImageView d;

    @NonNull
    public final RecycleImageView f;

    @NonNull
    public final RecycleImageView g;

    @NonNull
    public final RecycleImageView h;

    @NonNull
    public final RecycleImageView i;

    @NonNull
    public final RecycleImageView j;

    @NonNull
    public final YYFrameLayout k;

    @NonNull
    public final RecycleImageView l;

    @NonNull
    public final YYFrameLayout m;

    @NonNull
    public final Space n;

    @NonNull
    public final CharmRecyclerView o;

    @NonNull
    public final YYPlaceHolderView p;

    @NonNull
    public final YYTextView q;

    private f(@NonNull View r3, @NonNull YYFrameLayout r4, @NonNull YYFrameLayout r5, @NonNull YYImageView r6, @NonNull RecycleImageView r7, @NonNull RecycleImageView r8, @NonNull RecycleImageView r9, @NonNull RecycleImageView r10, @NonNull RecycleImageView r11, @NonNull YYFrameLayout r12, @NonNull RecycleImageView r13, @NonNull YYFrameLayout r14, @NonNull Space r15, @NonNull CharmRecyclerView r16, @NonNull YYPlaceHolderView r17, @NonNull YYTextView r18) {
        this.a = r3;
        this.b = r4;
        this.c = r5;
        this.d = r6;
        this.f = r7;
        this.g = r8;
        this.h = r9;
        this.i = r10;
        this.j = r11;
        this.k = r12;
        this.l = r13;
        this.m = r14;
        this.n = r15;
        this.o = r16;
        this.p = r17;
        this.q = r18;
    }

    @NonNull
    public static f a(@NonNull View r18) {
        int r0 = R.id.catonTopTipHolder;
        YYFrameLayout r2 = (YYFrameLayout) androidx.viewbinding.b.a(r18, R.id.catonTopTipHolder);
        if (r2 == null) goto L35;
        r0 = R.id.hdTopTipHolder;
        YYFrameLayout r3 = (YYFrameLayout) androidx.viewbinding.b.a(r18, R.id.hdTopTipHolder);
        if (r3 == null) goto L35;
        r0 = R.id.ivBack;
        YYImageView r4 = (YYImageView) androidx.viewbinding.b.a(r18, R.id.ivBack);
        if (r4 == null) goto L35;
        r0 = R.id.iv_lock;
        RecycleImageView r5 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.iv_lock);
        if (r5 == null) goto L35;
        r0 = R.id.ivNewBgPoint;
        RecycleImageView r6 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.ivNewBgPoint);
        if (r6 == null) goto L35;
        r0 = R.id.iv_private;
        RecycleImageView r7 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.iv_private);
        if (r7 == null) goto L35;
        r0 = R.id.iv_setting;
        RecycleImageView r8 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.iv_setting);
        if (r8 == null) goto L35;
        r0 = R.id.iv_speed_up_view;
        RecycleImageView r9 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.iv_speed_up_view);
        if (r9 == null) goto L35;
        r0 = R.id.lySetting;
        YYFrameLayout r10 = (YYFrameLayout) androidx.viewbinding.b.a(r18, R.id.lySetting);
        if (r10 == null) goto L35;
        r0 = R.id.onlineRedDot;
        RecycleImageView r11 = (RecycleImageView) androidx.viewbinding.b.a(r18, R.id.onlineRedDot);
        if (r11 == null) goto L35;
        r0 = R.id.onlineView;
        YYFrameLayout r12 = (YYFrameLayout) androidx.viewbinding.b.a(r18, R.id.onlineView);
        if (r12 == null) goto L35;
        r0 = R.id.ranking_ry_barrier;
        Space r13 = (Space) androidx.viewbinding.b.a(r18, R.id.ranking_ry_barrier);
        if (r13 == null) goto L35;
        r0 = R.id.ryUserRanking;
        CharmRecyclerView r14 = (CharmRecyclerView) androidx.viewbinding.b.a(r18, R.id.ryUserRanking);
        if (r14 == null) goto L35;
        r0 = R.id.seatViewHolder;
        YYPlaceHolderView r15 = (YYPlaceHolderView) androidx.viewbinding.b.a(r18, R.id.seatViewHolder);
        if (r15 == null) goto L35;
        r0 = R.id.tvOnline;
        YYTextView r16 = (YYTextView) androidx.viewbinding.b.a(r18, R.id.tvOnline);
        if (r16 == null) goto L35;
        return new f(r18, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16);
    L35:
        throw new NullPointerException("Missing required view with ID: ".concat(r18.getResources().getResourceName(r0)));
    }

    @NonNull
    public static f b(@NonNull LayoutInflater r1, @NonNull ViewGroup r2) {
        if (r2 == null) goto L6;
        r1.inflate(R.layout.layout_channel_top_radio_video, r2);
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
